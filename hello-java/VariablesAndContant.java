public class VariablesAndContant {
    public static void main(String[] args) {
        // Variables

        // Crear variable
        String name = "Juan Diego"; // Cadena de texto
        Boolean old18 = true; // Buleano
        Integer age = 16; // Numero entero
        double d = 10.20; // Decimal doble
        char mychar = 'a'; // Tipo caracter unico
        float myFloat = 10.32f; // Decimalz
        
        // Actualizar variable
        name = "Juan";
        

        // Constantes
        final String EMAIL = "juan@email.com";

        // Variables variables
        // Inferencia de tipos

        // Obtener tipo de dato.
        var tipo = "automatico";
        System.out.println(name.getClass().getSimpleName());

        System.out.println(suma(2));

    }

    public static int suma(int a) {
        return a * 2;
    }

}
