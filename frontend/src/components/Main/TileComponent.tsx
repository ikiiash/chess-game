interface TileComponentProps {
    className: string;
    tile: string | null;
    onClick: () => void;
}

function TileComponent({ className, tile, onClick }: TileComponentProps) {
    return (
        <div className={className} onClick={onClick}>
            {(tile?.charAt(0) != " ") && (
                <img
                    className="image"
                    src={`src/assets/pieces/${tile?.split(" ")[1]}${tile?.split(" ")[0]}.svg`}
                    alt={tile?.split(" ")[0]}
                />
            )}
        </div>
    );
}

export default TileComponent;