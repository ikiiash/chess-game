import {useEffect, useState} from "react";
import TileComponent from "./TileComponent.tsx";

let isWhiteToMove = true;

function BoardComponent() {
    const [board, setBoard] = useState<string[]>([]);
    const [selectedTile, setSelectedTile] = useState(-1);
    const [availableMoves, setAvailableMoves] = useState<number[]>([]);
    const [, setKingAttacked] = useState<boolean>();
    const [, setCheckmateOrStalemate] = useState<number[]>();
    const [winner, setWinner] = useState<string | null>(null);

    let aBoard:string[] = board;

    console.log(isWhiteToMove);

    const fetchStartBoard = () => {
        fetch("http://localhost:8080/api/board/startState")
            .then((response) => response.json())
            .then((data) => setBoard(data));
    }

    useEffect(() => {
        fetchStartBoard();
    }, []);

    const fetchMoves = async (tileIndex: number, currentBoard: string[]) => {
        try {
            const response = await fetch("http://localhost:8080/api/board/moves", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    board: currentBoard,
                    currentTile: tileIndex
                })
            });
            if (!response.ok) {
                throw new Error("Failed to fetch moves");
            }
            const data = await response.json();
            setAvailableMoves(data);
        } catch (error) {
            console.error("Error fetching moves:", error);
            throw error;
        }
    };

    const fetchAttackedKing = async (fromTile: number, toTile: number) => {
        try {
            const response = await fetch("http://localhost:8080/api/board/isAttackedKing", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    board: board,
                    fromTile: fromTile,
                    toTile: toTile
                })
            });
            if (!response.ok) {
                throw new Error("Failed to fetch is attacked king");
            }
            const data = await response.json();
            setKingAttacked(data);
            return data;
        } catch (error) {
            console.error("Error fetching is attacked king:", error);
            throw error;
        }
    };

    const fetchCheckmateOrStalemate = async () => {
        try {
            const response = await fetch("http://localhost:8080/api/board/isCheckmateOrStalemate", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    board: aBoard,
                    color: isWhiteToMove
                })
            });
            if (!response.ok) {
                throw new Error("Failed to fetch checkmate or stalemate");
            }
            const data = await response.json();
            setCheckmateOrStalemate(data);
            return data;
        } catch (error) {
            console.error("Error fetching is checkmate or stalemate:", error);
            throw error;
        }
    };

    const handleTileClick = async (tileIndex: number) => {
        if (selectedTile === tileIndex) {
            setSelectedTile(-1);
            availableMoves.length = 0;
        } else if(
            !isEmptyTile(board[tileIndex]) &&
            ((isWhiteToMove && board[tileIndex].split(" ")[1] == "White") ||
                (!isWhiteToMove && board[tileIndex].split(" ")[1] == "Black")
            )
        ) {
            setSelectedTile(tileIndex);
            await fetchMoves(tileIndex, board);
        } else if(availableMoves.includes(tileIndex)) {
            try {
                const isKingAttacked = await fetchAttackedKing(selectedTile, tileIndex);
                if(!isKingAttacked) {
                    aBoard = movePiece(board, selectedTile, tileIndex);
                    await setBoard(aBoard);
                    isWhiteToMove = !isWhiteToMove;
                    setSelectedTile(-1);
                    availableMoves.length = 0;
                    const isCheckmateOrStalemate = await fetchCheckmateOrStalemate();
                    if(isCheckmateOrStalemate[0] == 1) {
                        setWinner("White win!");
                    }
                    else if(isCheckmateOrStalemate[0] == 2) {
                        setWinner("Black win!");
                    }
                    else if(isCheckmateOrStalemate[1] == 1) {
                        setWinner("Draw");
                    }
                    // console.log(isCheckmateOrStalemate);
                }
            } catch (error) {
                console.error("Error handling tile click:", error);
            }
        }
    }

    return (
        <div>
            {winner ? (
                <div className="winner"><h1><b>{winner}</b></h1></div>
            ) : (
                <div className="board">
                    {board.map((tile, tileIndex) => (
                        <TileComponent
                            key={tileIndex}
                            className={"tile " + (calculateTileColor(tileIndex + 1) === 1 ? 'black' : 'white') +
                                (!isEmptyTile(tile) && selectedTile === tileIndex ? ' selected' : '') +
                                (availableMoves.includes(tileIndex) ? ' available' : '')}
                            tile={tile}
                            onClick={() => handleTileClick(tileIndex)}
                        />
                    ))}
                </div>
            )}
        </div>
    );
}

function movePiece(board: string[], selectedTile: number, tileIndex: number) {
    const newBoard: string[] = Array.from({length:64});
    const selectedTileNumber: string = board[selectedTile].split(" ")[2];

    if(board[tileIndex][0] == " ") {
        const tileNumber: string = board[tileIndex].split(" ")[1];
        newBoard[tileIndex] = `${board[selectedTile].split(" ")[0]} ${board[selectedTile].split(" ")[1]} ${tileNumber}`;
        newBoard[selectedTile] = ` ${selectedTileNumber}`;
    }
    else {
        const tileNumber: string = board[tileIndex].split(" ")[2];
        newBoard[tileIndex] = `${board[selectedTile].split(" ")[0]} ${board[selectedTile].split(" ")[1]} ${tileNumber}`;
        newBoard[selectedTile] = ` ${selectedTileNumber}`;
    }

    for (let i = 0; i < 64; i++) {
        if(i == selectedTile || i == tileIndex) {
            continue;
        }
        newBoard[i] = board[i];
    }

    return newBoard;
}

function calculateTileColor(index: number) {
    const row = Math.ceil(index / 8);
    const col = index % 8;

    return (row + col) % 2 === 0 ? 0 : 1;
}

function isEmptyTile(tile: string): boolean {
    return tile.charAt(0) === " ";
}

export default BoardComponent;