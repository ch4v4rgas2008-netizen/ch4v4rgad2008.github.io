public class SumaArreglo {
    public static void main(String[] args) {
        // Declaramos y llenamos el arreglo con números
        int[] numeros = {5, 10, 15, 20, 25};

        // Variable para guardar la suma
        int suma = 0;

        // Recorremos el arreglo y sumamos cada elemento
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        // Mostramos el resultado
        System.out.println("La suma de los elementos del arreglo es: " + suma);
    }
}
