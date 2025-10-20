public class Main {
    public static void main(String[] args) {
        int contador = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) //verifica si el número actual i es par
                //i % 2 significa "el residuo de dividir i entre 2"
                //Si el residuo es 0, entonces el número es par.
                 {
                System.out.println(i);
                contador++;
            }
        }

        System.out.println("Números pares entre 1 y 100: " + contador);
    }
}
