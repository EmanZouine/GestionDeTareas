import java.util.ArrayList;

/**
 * Eman Zouine Es-Sakhi
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenido al gestor de tareas");
        ArrayList<Task> tareas = new ArrayList<Task>();
    }

    public void eliminar(ArrayList<Task> tareas){
        tareas.removeFirst();
    }
}
