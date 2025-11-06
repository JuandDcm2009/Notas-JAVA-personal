import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Estructuras {
    public static void main(String[] args) {
        // Arrays
        int[] numbers = new int[3];
        String[] name = {"Juan", "Santiago", "Ramon"};

        // Acceso al Array.
        System.out.println(name[0]);

        // Modificacion de esos datos.
        numbers[0] = 4;
        
        // ELiminar arrays.
        name[2] = null;
        



        // ARRAY LIST
        ArrayList<String> names = new ArrayList<>();
        var numeros = new ArrayList<Integer>();

        // Obtener tamaño del array list
        System.out.println(numeros.size()); 

        // Añadir elementos
        numeros.add( 1);
        numeros.add( 2);

        // Remover elementos
        numeros.remove(0); // Elimina segun el indice

        // Acceder al elemento
        System.out.println(numeros.get(0)); // Obtener segun indice
        System.out.println(numeros.getFirst()); // Obtener el primer elemento
        System.out.println(numeros.getLast()); // Obtener el ultimo elemento

        // Modificar
        System.out.println(numeros.set(0, 1)); // Indice : valor
        System.out.println(numeros.getFirst());

        // Buscar elementos
        numeros.contains(1); // Buscar segun valor



        // SETS - No permite duplicado, no tiene un orden y es super rapido.
        var set = new HashSet<Integer>();

        // añadir elementos
        set.add(1);

        // Buscar elementos
        set.contains(1);

        // Añadir otra lista de SETS
        set.addAll(set);

        // Remover la lista de SETS añadida
        set.removeAll(set);


        // MAPS - Desoradenados
        
        // Declaracion y Creacion
        var usuarios = new HashMap<String, String>();

        // Tamaño
        System.out.println(usuarios.size());

        // Añadir elementos
        usuarios.put("name", "Juan");
        usuarios.putIfAbsent("name", "Juan"); // Solo si no existe lo añade
        
        // Acceder al elemento
        usuarios.get("name");

        // Verificar elementos
        usuarios.containsKey("name"); // Veriricar KEY
        usuarios.containsValue("Juan"); // Verificar VALUE

        // ELiminar elementos
        usuarios.remove("name");

        // Modificar elementos
        usuarios.put("name", "Nuevo VALOR");

        // Remplezar elementos
        usuarios.replace("name", "nuevo VALOR");

        int[] ejemplo = {1, 2, 3, 4, 5};
        System.out.println(ejemplo);

        var arayListVacio = new ArrayList<Integer>();
        arayListVacio.add(1);
        arayListVacio.add(2);
        arayListVacio.add(3);
        
        arayListVacio.remove(0);

        var hasshSet = new HashSet<Integer>();
        hasshSet.add(1);
        hasshSet.add(1);
        
    }
}
