public class Strings {
    public static void main(String[] args) {
        // Strings
        String myString = "Juan";
        var myAnotherString = "This is another text";
        // var surname = new String("Brais"); // Constructor de String, pero es redundante.

        // Concatenar
        System.out.println(myString + " and " + myAnotherString);

        // Hayar la longitud de un String 
        System.out.println(myString.length());

        // Obtener Caracter
        System.out.println(myString.charAt(myString.length() - 1));

        // Obtener un rango de caracteres
        System.out.println(myString.substring(0, 2));

        // Cambiar a Mayusculas/Minusculas
        System.out.println(myString.toUpperCase()); // Mayusculas resultado
        System.out.println(myString.toLowerCase()); // Minusculas resultado

        // Comprobar si contiene algo
        System.out.println("Hola, Java".contains("Ja"));

        // Comprar Strings
        System.out.println(myString.equals("Juan")); // Comprar igualdad absoluta
        System.out.println(myString.equalsIgnoreCase("juan")); // Comparar igualdad ignorando Case

        // Limpieza o remplazo
        System.out.println("Hola me llamo juan ".trim()); // Elimina espacios, al principios y al final.
        System.out.println("Hola me llamo juan".replace("me llamo", "mi nombre es")); // reemplazar partes del string

        //Format
        var age = 16;
        System.out.println(String.format("Tengo %d años", age)); // %s Strings, %f numeros decimales, %d Int.

        var name = "Juan";

        System.out.println("Hola " +  name);
        System.out.println(name.length());
        System.out.println(name.charAt(0) + " y " + name.charAt(name.length() - 1));
        System.out.println(name.toUpperCase());
        System.out.println(name.contains("Juan"));
        System.out.println(String.format(name + "tiene %d años", 16));
        System.out.println(" Juan ".trim());
        System.out.println(" Hola me llamo juan".replace(" ", "-"));
        System.out.println("Juan".equals(name));
        System.out.println("Juan".length() == "Sant".length());

        

    }
}
