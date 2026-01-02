import exception.DivisionByZeroException;

public class Calculator {

    static int divide (int a, int b) throws DivisionByZeroException{

        if(b == 0){
            throw new DivisionByZeroException("0 -a bolmek olmaz !!!!");
        }

        return a/b;

    }
}
