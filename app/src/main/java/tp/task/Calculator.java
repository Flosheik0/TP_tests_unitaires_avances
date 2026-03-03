package tp.task;

public class Calculator {
    /**
     * Addition de deux nombres entiers
     * @param a
     * @param b
     * @return résultat de l'addition
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Soustraction de deux nombres entiers
     * @param a
     * @param b
     * @return résultat de la soustraction
     */
    public int sub(int a, int b) {
        return a - b;
    }

    /**
     * Multiplication de deux nombres entiers
     * @param a
     * @param b
     * @return résultat de la multiplication
     */
    public int mult(int a, int b) {
        return a * b;
    }

    /**
     * Division de deux nombres entiers
     * @param a
     * @param b
     * @return résultat de la division
     */
    public int div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par 0 impossible");
        }
        return a / b;
    }

    public int slowMultply(int a, int b) {
        try{
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        return a * b;

    }
}
