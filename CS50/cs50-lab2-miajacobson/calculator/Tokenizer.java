import java.util.ArrayList;
import java.util.List;

/**
 * Tokenizer - converts input into a list of tokens by type
 *
 * @author Mia Jacobson 2026
 */

public class Tokenizer {
    private final String input;
    private int position;


public Tokenizer(String input) {
    this.input = input;
    this.position = 0;
}

public List<Token> tokenize() throws TokenizerException {
    List<Token> tokens = new ArrayList<>();
    while (position < input.length()) { //skips whitespaces
        char currentChar = input.charAt(position);
        if (Character.isWhitespace(currentChar)){
            position++;
        }
        else if (Character.isDigit(currentChar)){ //initializes a new NUMBER token if digit is recognized
            StringBuilder numberToken= new StringBuilder();
            while (position < input.length() && Character.isDigit(input.charAt(position))){
                numberToken.append(input.charAt(position));
                position++;
            }
            String digits = numberToken.toString();
            tokens.add(new Token(TokenType.NUMBER, digits, Integer.parseInt(digits)));        
            }

        else if (currentChar == '+'){ //initializes a new PLUS token if "+" is recognized
            tokens.add(new Token(TokenType.PLUS, "+"));
            position++;
        }
        else if (currentChar == '-'){ //initializes a new MINUS token if "-" is recognized
            tokens.add(new Token(TokenType.MINUS, "-"));
            position++;
        }
        else if (currentChar == 'x'){
            tokens.add(new Token(TokenType.TIMES, "x"));
            position++;
        }
        else if (currentChar == '/'){
            tokens.add(new Token(TokenType.DIVIDE, "/"));
            position++;
        }
        else if (currentChar == '('){
            tokens.add(new Token(TokenType.LPAREN, "("));
            position++;
        }
        else if (currentChar == ')'){
            tokens.add(new Token(TokenType.RPAREN, ")"));
            position++;
        }
        else{ // all other symbols
            throw new TokenizerException("Do not recognize: " + currentChar);
        }
    }
    tokens.add(new Token(TokenType.EOF, " ")); //marks end of expression by adding an EOF token to the end of the list
    return tokens;
}

}

