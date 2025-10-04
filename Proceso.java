/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: Proceso
 * Descripción: Clase base abstracta para representar un proceso del sistema.
 *              Define atributos comunes (pid, nombre, estado)
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.Objects;

public abstract class Proceso {
    private final int pid;
    private String nombre;
    private String estado;  

    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
        this.estado = "listo";
    }

    
    public int getPid() { return pid; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    
    public abstract String ejecutar();

    @Override //aqui el override sirve para sobreescribir el metodo toString de la clase
    public String toString() {
        return String.format(
            "[%s pid=%d, nombre=%s, estado=%s]",  // Formato de cadena: %s y %d son marcadores. String.format(...) los sustituye en orden con: 1) nombre de la clase (%s), 2) pid (%d), 3) nombre (%s) y 4) estado (%s)
            getClass().getSimpleName(), pid, nombre, estado
        );
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Proceso)) return false;   // Si el objeto comparado NO es de tipo Proceso (o subclase), no puede ser "igual"
        Proceso p = (Proceso) o; 
        return pid == p.pid;  // Dos procesos se consideran iguales si comparten el mismo PID (identificador único).
    
    }

    @Override
    public int hashCode() {
         // Calcula un código hash basado únicamente en 'pid' para que se relacione con equals().
        return Objects.hash(pid);
    }
}
