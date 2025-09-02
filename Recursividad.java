public class Recursividad {
    public static int contarPares(int[] arreglo, int indice) {
        if (indice == arreglo.length) {
            return 0;
        }
        int esPar = (arreglo[indice] % 2 == 0) ? 1 : 0;
        return esPar + contarPares(arreglo, indice + 1);
    }
    public static void main(String[] args) {
        int[] numeros1 = {2, 5, 8, 11, 14, 7};
        System.out.println("Cantidad de pares (ejemplo 1): " + contarPares(numeros1, 0));

        int[] numeros2 = {1, 3, 5, 7};
        System.out.println("Cantidad de pares (ejemplo 2 - sin pares): " + contarPares(numeros2, 0));

        int[] numeros3 = {2, 4, 6, 8};
        System.out.println("Cantidad de pares (ejemplo 3 - todos pares): " + contarPares(numeros3, 0));

        int[] numeros4 = {};
        System.out.println("Cantidad de pares (ejemplo 4 - vacío): " + contarPares(numeros4, 0));
    }
}
