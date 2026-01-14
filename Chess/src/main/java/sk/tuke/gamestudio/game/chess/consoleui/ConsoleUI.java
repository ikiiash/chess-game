package sk.tuke.gamestudio.game.chess.consoleui;

import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;
import sk.tuke.gamestudio.game.chess.core.Player;
import sk.tuke.gamestudio.game.chess.pieces.Piece;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConsoleUI {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK_TEXT = "\u001B[30m";
    public static final String ANSI_WHITE_TEXT = "\u001B[97m";
    public static final String ANSI_BLACK_BACKGROUND = "\u001B[0;100m";
    public static final String ANSI_WHITE_BACKGROUND = "\u001B[47m";
    public static final String ANSI_YELLOW_BACKGROUND = "\u001B[43m";
    public static final String VERTICAL_COORDINATES = "87654321";
    public static final String HORIZONTAL_COORDINATES = "ABCDEFGH";
    public static final String ANSI_RED_ERROR = "\u001B[31m";

    public void renderBoard(Board board, Piece curentPiece) {
        Set<Coordinates> helpTiles = new HashSet<>();
        if (curentPiece != null) {
            helpTiles = curentPiece.calculateAllAvailableCoordinates(board);
        }

        for (int y = 0; y < 8; y++) {
            System.out.print(VERTICAL_COORDINATES.charAt(y) + " ");
            for (int x = 0; x < 8; x++) {
                String tileAndPieceColors = "";

                boolean isHighLight = false;
                for (Coordinates temp : helpTiles) {
                    if (temp.getY() == y && temp.getX() == x) {
                        isHighLight = true;
                        break;
                    }
                }
                if (isHighLight) {
                    tileAndPieceColors += ANSI_YELLOW_BACKGROUND;
                } else if (calculateSquareColor(y, x) == Color.WHITE) {
                    tileAndPieceColors += ANSI_WHITE_BACKGROUND;
                } else {
                    tileAndPieceColors += ANSI_BLACK_BACKGROUND;
                }

                if (board.getBoard()[y][x].getPiece() != null) {
                    if (board.getBoard()[y][x].getPiece().getPieceColor() == Color.WHITE) {
                        tileAndPieceColors += ANSI_WHITE_TEXT;
                    } else {
                        tileAndPieceColors += ANSI_BLACK_TEXT;
                    }
                    tileAndPieceColors += " " + board.getBoard()[y][x].getPiece().getName() + " ";
                } else {
                    tileAndPieceColors += "          ";
                }

                tileAndPieceColors += ANSI_RESET;

                System.out.print(tileAndPieceColors);
            }
            System.out.print("\n");
        }
        System.out.println("    A    B    C   D    E    F   G   H");
    }

    public Color calculateSquareColor(int y, int x) {
        if (((y + 1) + (x + 1)) % 2 == 1) {
            return Color.BLACK;
        } else {
            return Color.WHITE;
        }
    }

    public Coordinates inputMove(String fromTo) {
        System.out.print(fromTo);
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        while (input.length() != 2 || input.charAt(0) < 65 || input.charAt(1) < 49 || input.charAt(0) > 72 || input.charAt(1) > 56) {
            System.out.println(ANSI_RED_ERROR + "Enter the correct coordinates!" + ANSI_RESET);
            System.out.print(fromTo);
            input = scanner.nextLine();
        }
        int y = VERTICAL_COORDINATES.charAt(input.charAt(1) - 49) - 49;
        int x = HORIZONTAL_COORDINATES.charAt(input.charAt(0) - 65) - 65;
        return (new Coordinates(y, x));
    }

    public String enterPlayerName(Player previousPlayer) {
        String playerName;
        Scanner scanner = new Scanner(System.in);

        String playerNumber;
        playerNumber = previousPlayer == null ? "first" : "second";

        System.out.print("Enter " + playerNumber + " player name: ");
        playerName = scanner.nextLine();
        // until there are spaces in the name, the user enters a new name //
        while (playerName.contains(" ")) {
            System.out.print(ANSI_RED_ERROR + "Please enter name without spaces: " + ANSI_RESET);
            playerName = scanner.nextLine();
        }

        // until previous player exists and new player have the same name, the user enters a new name //
        while (previousPlayer != null && previousPlayer.getName().equals(playerName)) {
            System.out.print(ANSI_RED_ERROR + "Please enter another name: " + ANSI_RESET);
            playerName = scanner.nextLine();

            while (playerName.contains(" ")) {
                System.out.print(ANSI_RED_ERROR + "Please enter name without spaces: " + ANSI_RESET);
                playerName = scanner.nextLine();
            }
        }

        return playerName;
    }

    public Color enterPlayerColor(Player previousPlayer) {
        if (previousPlayer != null) {
            return previousPlayer.getColor().opposite();
        }

        Color playerColor;
        Scanner scanner = new Scanner(System.in);

        Pattern pattern = Pattern.compile("W|w|B|b|(([Ww])([Hh])([Ii])([Tt])([Ee]))|(([Bb])([Ll])([Aa])([Cc])([Kk]))");
        System.out.print("Enter first player color (W|B|White|Black): ");
        String color = scanner.nextLine();
        Matcher matcher = pattern.matcher(color);

        while (!matcher.matches()) {
            System.out.print(ANSI_RED_ERROR + "Please enter the correct color (W|B|White|Black): " + ANSI_RESET);
            color = scanner.nextLine();
            matcher = pattern.matcher(color);
        }

        color = color.toUpperCase();

        playerColor = switch (color) {
            case "W", "WHITE" -> Color.WHITE;
            case "B", "BLACK" -> Color.BLACK;
            default -> throw new RuntimeException();
        };

        return playerColor;
    }

    public void whoseMove(Color colorMove) {
        if (colorMove == Color.WHITE) {
            System.out.println(ANSI_WHITE_TEXT + "White to move" + ANSI_RESET);
        } else {
            System.out.println(ANSI_BLACK_TEXT + "Black to move" + ANSI_RESET);
        }
    }

    public void wrongMoveFrom() {
        System.out.println(ANSI_RED_ERROR + "The tile is empty or piece is wrong color or piece has no moves!" + ANSI_RESET);
    }

    public void wrongMoveTo() {
        System.out.println(ANSI_RED_ERROR + "The piece cannot move this tile or your King is attacked!" + ANSI_RESET);
    }

    public void kingIsAttacked() {
        System.out.println(ANSI_RED_ERROR + "Your king is attacked!" + ANSI_RESET);
    }

    public int gameRating(String name) {
        System.out.println(name + " please rate our game from 1 to 10: ");
        Scanner scanner = new Scanner(System.in);
        return scanner.nextInt();
    }

    public String gameComment(String name) {
        System.out.println(name + " please leave a comment for our game: ");
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}
