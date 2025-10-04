/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: Planificador
 * Descripción: Administra la colección de procesos y su ejecución de forma
 *              secuencial (FIFO). No imprime: solo retorna Strings con los
 *              resultados para que Main los muestre.
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.ArrayList;
import java.util.List;

public class Planificador {
    private final List<Proceso> procesos = new ArrayList<>(); 
    private final List<String> historial = new ArrayList<>(); 

    
    public boolean agregarProceso(Proceso p) {
        if (p == null) return false; //si proceso es null, no se agrega
        // Si ya existe un proceso con el mismo PID, no lo agrega.
        return procesos.add(p);
    }

    public boolean eliminarProcesoPorPid(int pid) {
    boolean eliminado = false;
    java.util.Iterator<Proceso> it = procesos.iterator(); // usa un iterador para eliminar de forma segura durante la iteración
    while (it.hasNext()) { // mientras haya elementos por recorrer en la lista 
        Proceso p = it.next(); //proceso es el siguiente elemento de la lista
        if (p.getPid() == pid) { // si el pid del proceso es igual al pid buscado se elimina
            it.remove();
            eliminado = true;        
        }
    }
    return eliminado; 
}

    // Busca y retorna el proceso con el PID dado, o null si no existe.
    public Proceso buscarPorPid(int pid) {
        for (Proceso p : procesos) if (p.getPid() == pid) return p; //for each que recorre la lista de procesos y si encuentra el pid buscado lo retorna
        return null;
    }

    // Retorna una copia de la lista de procesos para evitar modificaciones externas.
    public List<Proceso> obtenerProcesos() {
        return List.copyOf(procesos);
    }

    
    public String ejecutarUno() {
        for (Proceso p : procesos) {
            if (!"finalizado".equals(p.getEstado())) { //si el proceso no está finalizado, lo ejecuta
                String msg = p.ejecutar();
                historial.add(msg);
                return msg;
            }
        }
        return "No hay procesos pendientes por ejecutar.";
    }

    
    public List<String> ejecutarTodosUnaRonda() {  //ejecuta todos los procesos una vez
        List<String> msgs = new ArrayList<>(); //almacena los mensajes de cada ejecución
        for (Proceso p : procesos) {
            if (!"finalizado".equals(p.getEstado())) { 
                String msg = p.ejecutar();
                msgs.add(msg);
                historial.add(msg);
            }
        }
        if (msgs.isEmpty()) msgs.add("No hay procesos pendientes por ejecutar.");
        return msgs;
    }

    
    public String obtenerEstado() {
    // Crea un "acumulador" eficiente para construir cadenas largas sin crear muchos objetos String.
    StringBuilder sb = new StringBuilder();

    sb.append("=== Estado de procesos ===\n"); //

    // Recorre todos los procesos y agrega su representación en texto (toString) línea por línea.
    for (Proceso p : procesos) {
        sb.append(p.toString()).append("\n"); // cada proceso en una línea
    }

    // Convierte el StringBuilder a String y quita espacios/saltos de línea
    return sb.toString().trim();
}
    

    // Retorna true si hay al menos un proceso no finalizado.
    public boolean hayProcesosActivos() {
        for (Proceso p : procesos) if (!"finalizado".equals(p.getEstado())) return true;
        return false;
    }

    // Retorna una copia del historial de ejecuciones para evitar modificaciones externas.
    public List<String> getHistorial() {
        return List.copyOf(historial);
    }
}
