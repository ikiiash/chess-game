package sk.tuke.gamestudio.server.webservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.service.BoardService;

import java.util.Arrays;

@CrossOrigin
@RestController
@RequestMapping("/api/board")
public class BoardController {
    @Autowired
    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping("/startState")
    public String[] getBoardState() {
        return boardService.getStartBoardState();
    }

    @RequestMapping(value = "/moves", method = RequestMethod.POST)
    @CrossOrigin(origins = "https://localhost:5173")
    public int[] getAvailableMoves(@RequestBody MoveRequest moveRequest) {
        String[] board = moveRequest.getBoard();
        int currentTile = moveRequest.getCurrentTile();
//        System.out.println("currentTile = " + currentTile);
        return boardService.getAvailableCoordinates(board, currentTile);
    }

    public static class MoveRequest {
        private String[] board;
        private int currentTile;

        public MoveRequest() {

        }

        public String[] getBoard() {
            return board;
        }

        public int getCurrentTile() {
            return currentTile;
        }
    }

    @RequestMapping(value = "/isAttackedKing", method = RequestMethod.POST)
    @CrossOrigin(origins = "https://localhost:5173")
    public boolean isKingAttackedAfterMove(@RequestBody AttackedKingRequest attackedKingRequest) {
        String[] board = attackedKingRequest.getBoard();
        int fromTile = attackedKingRequest.getFromTile();
        int toTile = attackedKingRequest.getToTile();
//        System.out.println(Arrays.toString(board) + "\n" + "fromTile = " + fromTile + " toTile = " + toTile);
        return boardService.isKingAttackedAfterMove(board, fromTile, toTile);
    }

    public static class AttackedKingRequest {
        private String[] board;
        private int fromTile;
        private int toTile;

        public AttackedKingRequest() {

        }

        public String[] getBoard() {
            return board;
        }

        public int getFromTile() {
            return fromTile;
        }

        public int getToTile() {
            return toTile;
        }
    }

    @RequestMapping(value = "/isCheckmateOrStalemate", method = RequestMethod.POST)
    @CrossOrigin(origins = "https://localhost:5173")
    public int[] isCheckmateOrStalemate(@RequestBody MateRequest mateRequest) {
        String[] board = mateRequest.getBoard();
        boolean color = mateRequest.getColor();
        System.out.println("board = " + Arrays.toString(board) + "color = " + color);
        return boardService.isCheckmateOrStalemate(board, color);
    }

    public static class MateRequest {
        private String[] board;
        private boolean color;

        public MateRequest() {}

        public String[] getBoard() {
            return board;
        }

        public boolean getColor() {
            return color;
        }
    }
}
