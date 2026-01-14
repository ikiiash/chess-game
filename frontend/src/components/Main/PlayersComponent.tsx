function PlayersComponent() {
    return (
        <div className="players">
            <div className="player1">
                <h1>Player 1</h1>
                <h2>Color Black</h2>
                <h3>Name: </h3>
                <input type="text"/>
            </div>
            <div className="player2">
                <h1>Player 2</h1>
                <h2>Color White</h2>
                <h3>Name: </h3>
                <input type="text"/>
            </div>
        </div>
    );
}

export default PlayersComponent;