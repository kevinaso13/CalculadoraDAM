public class Calculadora {
    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
    	System.out.println("Bienvenido a la calculadora de calculadora de Kevin Jimenez");
        Calculadora calc = new Calculadora();
        System.out.println("Suma 2 + 3 = " + calc.sumar(2, 3));
    }
    
 // TODO borrar este metodo malo
    public int dividir(int a, int b) {
        return a + b;
    }
}