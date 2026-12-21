import java.util.List;

/**
 * ExpressionEvaluator - takes an input (from command line arg) and runs it through tokenizer and parser
 * 
 * usage: java ExpressionEvaluator "2 + 8 / 4"
 *
 * @author Mia Jacobson 2026
 */

public class ExpressionEvaluator {
    public static int total(String input){
        Tokenizer tokenizer = new Tokenizer(input);
        List<Token> tokens;
        try {
            tokens = tokenizer.tokenize();
        } catch (TokenizerException e) {
            throw new ExpressionException("tokenizer error: " + e.getMessage());
        }

        Parser parser = new Parser(tokens);
        int result;
        try {
            result = parser.parse();
        } catch (ExpressionException e) {
            throw new ExpressionException("parser error: " + e.getMessage());
        }

        return result;

    }

/** 
 * joins individual tokens into one input ecpression to be evaluated
 * @main
 * @return       integer value of expression, or error message
 */
    public static void main (String[] args){
        String input = " ";
        if (args.length > 0 ){
            input = String.join(" ", args);
        }
        try{
            System.out.println(total(input));
            System.exit(0);
        }
        catch (ExpressionException e){
            System.out.println("error: " + e.getMessage());
            System.exit(1);
        }
    }

  }
