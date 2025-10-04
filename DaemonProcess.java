/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: DaemonProcess
 * Descripción: Proceso en segundo plano que simula la carga de shaders. En cada
 *              ejecución verifica si corresponde por intervalo; si sí, intenta
 *              cargar el siguiente shader y registra éxito o fallo. 
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DaemonProcess extends Proceso {
    private String servicio;              
    private boolean activo;               
    private int intervaloTrabajo;         // Cada cuántas ejecuciones intenta cargar un shader
    private final List<String> rutasShaders; // Lista de shaders a "cargar" (simulación)
    private int indiceShader;             // Próximo shader a procesar (índice en la lista)
    private final Set<String> cargados;  
    private final Set<String> fallidos;   
    private int ticks;                    // Contador simple para medir el intervalo

    public DaemonProcess(int pid, String nombre, String servicio, int intervaloTrabajo, List<String> rutasShaders) {
        super(pid, nombre);
        this.servicio = servicio;
        this.activo = true;
        this.intervaloTrabajo = Math.max(1, intervaloTrabajo); // evita que sea menor que 1
        this.rutasShaders = new ArrayList<>(rutasShaders);      // Copia la lista para evitar modificaciones externas
        this.indiceShader = 0;
        this.cargados = new LinkedHashSet<>();
        this.fallidos = new LinkedHashSet<>();
        this.ticks = 0;
    }

    
    public void activar() { this.activo = true; }
    public void desactivar() { this.activo = false; }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }

    public int getIntervaloTrabajo() { return intervaloTrabajo; }
    public void setIntervaloTrabajo(int intervaloTrabajo) { this.intervaloTrabajo = Math.max(1, intervaloTrabajo); }

    public List<String> getRutasShaders() { return List.copyOf(rutasShaders); }
    public int getIndiceShader() { return indiceShader; }
    public Set<String> getCargados() { return Set.copyOf(cargados); }
    public Set<String> getFallidos() { return Set.copyOf(fallidos); }

    @Override
    public String ejecutar() {
        // Si ya finalizó en una ejecución previa, reporta el estado.
        if ("finalizado".equals(getEstado())) {
            return getPid() + ": ya estaba finalizado.";
        }

        // Si está desactivado, no hace trabajo y queda listo
        if (!activo) {
            setEstado("listo");
            return "Daemon[pid=" + getPid() + "] '" + servicio + "' inactivo";
        }

       
        ticks++; // Incrementa el contador de ejecuciones
        int resto = ticks % intervaloTrabajo; //calcular resto al dividir ticks entre intervaloTrabajo. resto significa cuántas ejecuciones faltan para llegar al próximo intervalo

        // si resto no es 0, aún no es tiempo de trabajar
        if (resto != 0) {
            setEstado("listo");
            return "Daemon[pid=" + getPid() + "] '" + servicio + "' esperando intervalo ("
                    + resto + "/" + intervaloTrabajo + ").";
        }

        // Si ya no quedan shaders por procesar, puede finalizar.
        if (indiceShader >= rutasShaders.size()) {
            setEstado("finalizado");
            return "Daemon[pid=" + getPid() + "] '" + servicio + "' no hay más shaders por cargar. Finaliza.";
        }

        // Intenta "cargar" el siguiente shader (simulación con probabilidad de éxito).
        String shader = rutasShaders.get(indiceShader);
        boolean exito = Math.random() < 0.85; // 85% de éxito simulado

        String msg;
        if (exito) { //si tiene éxito lo añade a la lista de cargados
            cargados.add(shader);
            setEstado("listo");
            msg = "Daemon[pid=" + getPid() + "] cargó shader '" + shader
                    + "' (" + (indiceShader + 1) + "/" + rutasShaders.size() + ").";
        } else { //si falla lo añade a la lista de fallidos
            fallidos.add(shader);
            setEstado("listo");
            msg = "Daemon[pid=" + getPid() + "] FALLÓ cargar shader '" + shader
                    + "' (" + (indiceShader + 1) + "/" + rutasShaders.size() + ").";
        }

        indiceShader++; // Avanza al siguiente shader para la próxima ejecución
        return msg;
    }

    @Override
    public String toString() {
        return String.format(
            "[%s pid=%d, nombre=%s, estado=%s]", // Formato de cadena: %s y %d son marcadores. String.format(...) los sustituye en orden con: 1) nombre de la clase, 2) pid, 3) nombre y 4) estado, y retorna el texto resultante (no imprime).
            getClass().getSimpleName(), getPid(), getNombre(), getEstado()
        );
    }
}
