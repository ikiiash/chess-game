package sk.tuke.gamestudio.game.chess.core;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.chess.consoleui.ConsoleUI;
import sk.tuke.gamestudio.game.chess.pieces.Piece;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJDBC;

import java.util.Date;
import java.util.List;

public class Game {
    public static void main(String[] args) {
        Game game = new Game();
        game.gameLoop();
    }

    private Board board;
    private ConsoleUI consoleUI;
    private GameState gameState;
    private Color colorMove;
    @Autowired
    private ScoreService scoreService;
    @Autowired
    private RatingService ratingService;
    @Autowired
    private CommentService commentService;

    public Game() {
        this.consoleUI = new ConsoleUI();
        String startPosition = "7k/5R2/5K2/8/8/8/8/8 w - - 0 1";
        this.board = new Board(startPosition);
        this.colorMove = startPosition.split(" ")[1].equals("w") ? Color.WHITE : Color.BLACK;
    }

    public void gameLoop() {
        System.out.println();
        System.out.print("AVG Rating of game is: ");
        int averageRating = ratingService.getAverageRating("chess");
        System.out.println(averageRating);
        System.out.println();

        System.out.println("<---------- Top 10 scores  ---------->");
        List<String> topScores = scoreService.getTopScores("chess");
        int i = 1;
        for(String temp: topScores) {
            System.out.println(i + ". " + temp);
            i++;
        }
        System.out.println();

        System.out.println("<---------- Game comments ---------->");
        List<Comment> comments = commentService.getComments("chess");
        for(Comment temp: comments) {
            System.out.println(temp.getPlayer() + ": " + temp.getComment());
        }
        System.out.println();

        Player player1 = new Player(consoleUI.enterPlayerName(null), consoleUI.enterPlayerColor(null));
        Player player2 = new Player(consoleUI.enterPlayerName(player1), consoleUI.enterPlayerColor(player1));
        this.gameState = GameState.PLAYING;

        CheckmateChecker checkmateChecker = new CheckmateChecker();
        StalemateChecker stalemateChecker = new StalemateChecker();
        this.gameState = checkmateChecker.checkGameState(this.board, this.colorMove);
        this.gameState = stalemateChecker.checkGameState(this.board, this.colorMove);

        while (this.gameState == GameState.PLAYING) {
            consoleUI.renderBoard(board, null);
            this.consoleUI.whoseMove(this.colorMove);

            Coordinates from = consoleUI.inputMove("Enter from: ");
            while (!this.board.isCorrectMoveFrom(this.colorMove, from)) {
                consoleUI.wrongMoveFrom();
                from = consoleUI.inputMove("Enter from: ");
            }

            Piece currentPiece = this.board.getBoard()[from.getY()][from.getX()].getPiece();
            consoleUI.renderBoard(board, currentPiece);

            Coordinates to = consoleUI.inputMove("Enter to: ");
            while (!this.board.isCorrectMoveTo(from, to)) {
                consoleUI.wrongMoveTo();
                to = consoleUI.inputMove("Enter to: ");
            }
            if (this.board.isKingAttackedAfterMove(this.colorMove, from, to)) {
                consoleUI.kingIsAttacked();
                continue;
            }

            this.board.movePiece(from, to);

            this.colorMove = this.colorMove.opposite();

            this.gameState = checkmateChecker.checkGameState(board, this.colorMove);
            if (gameState == GameState.WIN_WHITE || gameState == GameState.WIN_BLACK) break;
            this.gameState = stalemateChecker.checkGameState(this.board, this.colorMove);
            if (gameState == GameState.STALEMATE) break;
        }
        this.consoleUI.renderBoard(this.board, null);

        Score player1Score = null;
        Score player2Score = null;
        switch (gameState) {
            case STALEMATE:
                System.out.println("Stalemate");
                player1Score = new Score("chess", player1.getName(), 5, new Date());
                player2Score = new Score("chess", player2.getName(), 5, new Date());
                break;
            case WIN_WHITE:
                System.out.println(player1.getColor() == Color.WHITE ? player1.getName() + " WIN!" : player2.getName() + " WIN!");
                if(player1.getColor() == Color.WHITE) {
                    player1Score = new Score("chess", player1.getName(), 12, new Date());
                    player2Score = new Score("chess", player2.getName(), -5, new Date());
                }
                else {
                    player1Score = new Score("chess", player1.getName(), -5, new Date());
                    player2Score = new Score("chess", player2.getName(), 12, new Date());
                }
                break;
            case WIN_BLACK:
                System.out.println(player1.getColor() == Color.BLACK ? player1.getName() + " WIN!" : player2.getName() + " WIN!");
                if(player1.getColor() == Color.BLACK) {
                    player1Score = new Score("chess", player1.getName(), 12, new Date());
                    player2Score = new Score("chess", player2.getName(), -5, new Date());
                }
                else {
                    player1Score = new Score("chess", player1.getName(), -5, new Date());
                    player2Score = new Score("chess", player2.getName(), 12, new Date());
                }
                break;
        }
        scoreService.addScore(player1Score);
        scoreService.addScore(player2Score);

        Rating player1Rating = new Rating("chess", player1.getName(), consoleUI.gameRating(player1.getName()), new Date());
        Rating player2Rating = new Rating("chess", player2.getName(), consoleUI.gameRating(player2.getName()), new Date());
        ratingService.setRating(player1Rating);
        ratingService.setRating(player2Rating);

        Comment player1Comment = new Comment("chess", player1.getName(), consoleUI.gameComment(player1.getName()), new Date());
        Comment player2Comment = new Comment("chess", player2.getName(), consoleUI.gameComment(player2.getName()), new Date());
        commentService.addComment(player1Comment);
        commentService.addComment(player2Comment);
    }
}