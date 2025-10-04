/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: ControladorProcesos
 * Descripción: controla el registro de procesos y delega su ejecución
 *              al Planificador 
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ControladorProcesos {

    private final Planificador planificador = new Planificador(); 
    private final AtomicInteger pidSeq = new AtomicInteger(1000); // Generador incremental de PID por medio de AtomicInteger

    //genera un nuevo PID único
    private int generarPid() {
        return pidSeq.getAndIncrement();
    }

  
    public String crearCPU(String nombre, List<Integer> operandos, int lotePorTick) {
        int pid = generarPid();
        CPUProcess p = new CPUProcess(pid, nombre, new ArrayList<>(operandos), Math.max(1, lotePorTick)); //Crea una copia de la lista recibida para evitar que desde fuera la modifiquen mientras el proceso trabaja
        planificador.agregarProceso(p);
        return "Creado CPUProcess: " + p.toString();
    }

   
    public String crearIO(String nombre, String rutaPrograma, int tiempoEsperaInicial, int maxReintentos) {
        int pid = generarPid();
        IOProcess p = new IOProcess(pid, nombre, rutaPrograma, Math.max(1, tiempoEsperaInicial), Math.max(0, maxReintentos)); // Asegura que el tiempo de espera inicial sea al menos 1 y los reintentos no negativos
        planificador.agregarProceso(p);
        return "Creado IOProcess: " + p.toString();
    }

    
    public String crearDaemon(String nombre, String servicio, int intervaloTrabajo, List<String> rutasShaders) {
        int pid = generarPid();
        DaemonProcess p = new DaemonProcess(pid, nombre, servicio, Math.max(1, intervaloTrabajo), rutasShaders);
        planificador.agregarProceso(p);
        return "Creado DaemonProcess: " + p.toString();
    }

 
    public String listarProcesos() {
        return planificador.obtenerEstado();
    }

   
    public String eliminarProceso(int pid) {
        boolean ok = planificador.eliminarProcesoPorPid(pid); 
        return ok ? "Proceso " + pid + " eliminado." : "No se encontró el proceso " + pid + "."; // si ok es true, retorna el mensaje de eliminado, si no, el de no encontrado
    }

   
    public String buscarProceso(int pid) {
        Proceso p = planificador.buscarPorPid(pid);
        if (p == null) return "No se encontró el proceso " + pid + "."; // si p es null, retorna el mensaje de no encontrado
        return "Encontrado: " + p.toString();
    }

    

    
    public String ejecutarUno() {
        return planificador.ejecutarUno();
    }

    
    public List<String> ejecutarRonda() {
        return planificador.ejecutarTodosUnaRonda();
    }

    
    public String estadoActual() {
        return planificador.obtenerEstado();
    }
}

