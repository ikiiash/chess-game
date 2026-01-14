package sk.tuke.gamestudio.service;

import org.springframework.stereotype.Service;
import sk.tuke.gamestudio.game.chess.core.*;
import sk.tuke.gamestudio.game.chess.pieces.Piece;

import java.util.HashSet;
import java.util.Set;



@Service
public class BoardService {
    private String boardString;
    private Board board;

    public BoardService() {
        this.boardString = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";
        this.board = new Board(boardString);
    }

    public String[] getStartBoardState() {
        String[] startPlacement = this.boardString.split(" ")[0].split("/");
        String[] startPlacementJSON = new String[64];

        int length = startPlacement.length;
        int k = 0;

        for (int i = 0; i < length; i++) {
            for(int j = 0; j < startPlacement[i].length(); j++) {
                char currentChar = startPlacement[i].charAt(j);
                switch (currentChar) {
                    case 'R': startPlacementJSON[k] = "Rook White " + k; k++; break;
                    case 'B': startPlacementJSON[k] = "Bishop White " + k; k++; break;
                    case 'Q': startPlacementJSON[k] = "Queen White " + k; k++; break;
                    case 'P': startPlacementJSON[k] = "Pawn White " + k; k++; break;
                    case 'K': startPlacementJSON[k] = "King White " + k; k++; break;
                    case 'N': startPlacementJSON[k] = "Knight White " + k; k++; break;

                    case 'r': startPlacementJSON[k] = "Rook Black " + k; k++; break;
                    case 'b': startPlacementJSON[k] = "Bishop Black " + k; k++; break;
                    case 'q': startPlacementJSON[k] = "Queen Black " + k; k++; break;
                    case 'p': startPlacementJSON[k] = "Pawn Black " + k; k++; break;
                    case 'k': startPlacementJSON[k] = "King Black " + k; k++; break;
                    case 'n': startPlacementJSON[k] = "Knight Black " + k; k++; break;

                    default: for(int l = 0; l < (startPlacement[i].charAt(j) - 48); l++, k++) {
                        startPlacementJSON[k] = " " + k;
                    }
                }
            }
        }

        return startPlacementJSON;
    }

    public int[] getAvailableCoordinates(String[] boardStringJSON, int currentTile) {
        Board currentBoard = convertFromJSONtoBoard(boardStringJSON);

        Coordinates currentCoordinates = new Coordinates(currentTile/8, currentTile%8);
//        System.out.println("curTy = " + currentTile/8 + " curX = " + currentTile%8);
        Piece currentPiece = currentBoard.getBoard()[currentCoordinates.getY()][currentCoordinates.getX()].getPiece();
        Set<Coordinates> currentAvailableMoves = new HashSet<>();
        currentAvailableMoves = currentPiece.calculateAllAvailableCoordinates(currentBoard);

        if(currentAvailableMoves.isEmpty()) {
            return new int[0];
        }

        int k = 0;
        int[] currentAvailableMovesJSON = new int[currentAvailableMoves.size()];

        for(Coordinates move : currentAvailableMoves) {
            currentAvailableMovesJSON[k] = move.getY()*8 + move.getX() % 8;
            k++;
        }

//        System.out.println("End coordinates = " + Arrays.toString(currentAvailableMovesJSON));

        return currentAvailableMovesJSON;
    }

    public boolean isKingAttackedAfterMove(String[] boardStringJSON, int fromTile, int toTile) {
        Board currentBoard = convertFromJSONtoBoard(boardStringJSON);

        Color kingColor = currentBoard.getBoard()[fromTile/8][fromTile%8].getPiece().getPieceColor();
        Coordinates fromCoordinates = new Coordinates(fromTile/8, fromTile%8);
        Coordinates toCoordinates = new Coordinates(toTile/8, toTile%8);

        boolean res = currentBoard.isKingAttackedAfterMove(kingColor, fromCoordinates, toCoordinates);
        System.out.println(res);

        return res;
    }

    public int[] isCheckmateOrStalemate(String[] boardStringJSON, boolean color) {
        Board currentBoard = convertFromJSONtoBoard(boardStringJSON);

        Color currentColor;
        if(color) {
            currentColor = Color.WHITE;
        } else {
            currentColor = Color.BLACK;
        }

        CheckmateChecker checkmateChecker = new CheckmateChecker();
        StalemateChecker stalemateChecker = new StalemateChecker();

        int[] result = new int[2];
        result[0] = -1;
        result[1] = -1;

        GameState gameState;

        gameState = checkmateChecker.checkGameState(currentBoard, currentColor);
        if(gameState == GameState.WIN_WHITE) result[0] = 1;
        else if(gameState == GameState.WIN_BLACK) result[0] = 2;

        gameState = stalemateChecker.checkGameState(currentBoard, currentColor);
        if(gameState == GameState.STALEMATE) result[1] = 1;

        System.out.println("result is " + result[0] + " " + result[1]);

        return result;
    }

    public Board convertFromJSONtoBoard(String[] boardStringJSON) {
        StringBuilder currentPiecesPlacement = new StringBuilder();

        for (int i = 0; i < 64; i++) {
            if(boardStringJSON[i].charAt(0) == ' ') {
                int emptyTiles = 0;

                while(boardStringJSON[i].charAt(0) == ' ') {
                    emptyTiles++;
                    if((i+1) % 8 == 0) {
                        break;
                    }
                    i++;
                }
//                System.out.println(i);
                currentPiecesPlacement.append(emptyTiles);
            }
            String tmpPiece = boardStringJSON[i].split(" ")[0];
            String tmpPieceColor = boardStringJSON[i].split(" ")[1];

            char tmpPieceChar = 0;
            switch (tmpPiece) {
                case "Rook": tmpPieceChar = 'r'; break;
                case "Bishop": tmpPieceChar = 'b'; break;
                case "Queen": tmpPieceChar = 'q'; break;
                case "Pawn": tmpPieceChar = 'p'; break;
                case "King": tmpPieceChar = 'k'; break;
                case "Knight": tmpPieceChar = 'n'; break;
            }

            if(tmpPieceColor.equals("White")) {
                tmpPieceChar = Character.toUpperCase(tmpPieceChar);
            }

            if(tmpPieceChar != 0) currentPiecesPlacement.append(tmpPieceChar);

            if((i+1) % 8 == 0 && i != 63 && i != 0) currentPiecesPlacement.append('/');
        }

//        System.out.println(currentPiecesPlacement);

        return new Board(currentPiecesPlacement.toString());
    }
}