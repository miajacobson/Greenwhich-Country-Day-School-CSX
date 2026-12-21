import java.util.List;

/**
 * Parser - takes list of tokens and parses in PEMDAS-esc order (EBNF)
 *
 * @author Mia Jacobson 2026
 */

public class Parser {
    private final List<Token> tokens;
    private int position = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

/**
 * 
 * @param 
 * @return       
 */

    public int parse() {
        int result = expression();
        if (peek().getType() != TokenType.EOF) {
            throw new ExpressionException("unexpected token: " + peek().getText());
        }
        return result;
    }

/**
 * performs first and broadest form of parsing to retrieve term
 *
 * @return       term()
 */

    public int expression() {
        int result = term();
        while (peek().getType() == TokenType.PLUS || peek().getType() == TokenType.MINUS) {
            Token token = next();
            int step = term();
            if (token.getType() == TokenType.PLUS) {
                result = result + step;
            }
            else{
                result = result-step;
            }

        }
        return result;
    }

/**
 * performs second layer of parsing to retrieve individual factor
 *
 * @return       factor()
 */

    public int term(){
        int result = factor();
        while(peek().getType() == TokenType.TIMES || peek().getType() == TokenType.DIVIDE){
            Token token = next();
            int step = factor();
            if (token.getType() == TokenType.TIMES){
                result = result * step;
            }
            else{
                if(step == 0){
                    throw new ExpressionException("division by zero");
                }
                result = result / step;
            }
            

        }
       return result;
    }

/**
 * performs final layer of parsing to retrieve the final integer
 *
 * @return       term()
 */
    public int factor(){
        Token token = next();
        if (token.getType() == TokenType.NUMBER){
            return token.getValue();
        }
        else if (token.getType() == TokenType.LPAREN){
            int result = expression();
            if (next().getType() != TokenType.RPAREN){
                throw new ParserException("expected: ')'");
            }
            return result;
        }
        else if (token.getType() == TokenType.EOF){ // e.g. "2 + "
            throw new ExpressionException("missing operand!");
        }
        else{
            throw new ExpressionException("unexpected token: " + token.getText()); // e.g. "2 $ 3"
        }
    }


/**
 * retrieves position of token
 *
 * @return      position
 */
    private Token peek(){
        return tokens.get(position);
    }


/**
 * performs a step to the next position in the input string
 *
 * @return     current token
 */
    private Token next(){
        Token token = tokens.get(position);
        if (token.getType() != TokenType.EOF){
            position++;
        }
        return token;
}	
}		

