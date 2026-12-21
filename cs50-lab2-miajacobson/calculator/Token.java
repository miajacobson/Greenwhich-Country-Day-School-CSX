//Pairs a TokenType with the literal value when relevant (an integer for NUMBER).

public class Token {
    private final TokenType type;
    private final String text;
    private final int value; // only relevant for number tokens

    //operator token constuctor 
    public Token(TokenType type, String text) {
        this(type, text, 0);
    }

    //numeric token constructor
    public Token(TokenType type, String text, int value) {
        this.type = type;
        this.text = text;
        this.value = value;
}
    public TokenType getType() {
        return type;
    }   

    public String getText() {
        return text;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString(){
        if(type == TokenType.NUMBER){
            return "Token (NUMBER," + value + " )" ;
        }
        return "(" + type + ")";
    }

}