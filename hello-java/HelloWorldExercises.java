public class HelloWorldExercises {
    public static void main(String[] args) {
        //1 
        System.out.println("Hola Mundo");

        //2
        var nombre = "Juan"; // Guarda el nombre en una variable
        System.out.println("Hola, " + nombre); // Concatena el nombre con el mensaje en el output

        //3
        Integer age = 16;
        String color = "Azul";
        String ciudad = "Bogotá";

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + age);
        System.out.println("Color: " + color);
        System.out.println("Ciudad: " + ciudad);

        //
        System.out.println("""
                    Esto es un texto
                    de varias lineas
                """);
    }



}
