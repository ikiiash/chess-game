function Message() {
    const name = 'Sasha';
    if (name)
        return <h1>Hello {name}!</h1>;
    return <h1>Hello Word!</h1>
}

export default Message;