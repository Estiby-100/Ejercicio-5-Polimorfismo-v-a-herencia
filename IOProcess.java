/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: IOProcess
 * Descripción: Proceso que simula la apertura de un programa (E/S). En la primera
 *              ejecución inicia la "apertura" y entra en espera; en 
 *              posteriores decrementa el tiempo simulado y decide éxito/fallo.
 *              
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.concurrent.ThreadLocalRandom;

public class IOProcess extends Proceso {
    private String rutaPrograma;       
    private boolean enEspera;          
    private int tiempoEsperaRestante;  
    private final int tiempoEsperaBase;
    private int reintentos;
    private int maxReintentos;         

    public IOProcess(int pid, String nombre, String rutaPrograma, int tiempoEsperaInicial, int maxReintentos) {
        super(pid, nombre);
        this.rutaPrograma = rutaPrograma;
        this.enEspera = false;
        this.tiempoEsperaBase = Math.max(1, tiempoEsperaInicial); // Asegura que el tiempo de espera base sea al menos 1
        this.tiempoEsperaRestante = 0;
        this.reintentos = 0;
        this.maxReintentos = Math.max(0, maxReintentos);
    }

    
    public String getRutaPrograma() { return rutaPrograma; }
    public void setRutaPrograma(String rutaPrograma) { this.rutaPrograma = rutaPrograma; }

    public boolean isEnEspera() { return enEspera; }
    public void setEnEspera(boolean enEspera) { this.enEspera = enEspera; }

    public int getTiempoEsperaRestante() { return tiempoEsperaRestante; }
    public void setTiempoEsperaRestante(int v) { this.tiempoEsperaRestante = Math.max(0, v); } //el tiempo restante nunca puede ser negativo

    public int getReintentos() { return reintentos; }
    public void setReintentos(int r) { this.reintentos = Math.max(0, r); } // Nunca negativo

    public int getMaxReintentos() { return maxReintentos; }
    public void setMaxReintentos(int m) { this.maxReintentos = Math.max(0, m); }

    @Override
    public String ejecutar() {
        // Si ya terminó en una ejecución previa, solo reporta el estado.
        if ("finalizado".equals(getEstado())) {
            return getPid() + ": ya estaba finalizado.";
        }

        
        if (!enEspera) { //si no está en espera, es la primera ejecución
            enEspera = true;
            tiempoEsperaRestante = tiempoEsperaBase; 
            setEstado("bloqueado"); // Cambia el estado a "bloqueado" al iniciar la espera
            return "IO[pid=" + getPid() + "] inicia abrir '" + rutaPrograma
                    + "'. Espera=" + tiempoEsperaRestante + ".";
        }

        // Mientras está en espera, baja el tiempo.
        tiempoEsperaRestante--;
        if (tiempoEsperaRestante > 0) { // Si aún queda tiempo de espera, sigue bloqueado
            setEstado("bloqueado");
            return "IO[pid=" + getPid() + "] esperando abrir '" + rutaPrograma
                    + "'... (" + tiempoEsperaRestante + ")";
        }

        // Al terminar la espera: decidir éxito/fallo simulado.
        boolean exito = ThreadLocalRandom.current().nextDouble() < 0.8; // 80% prob. de éxito
        if (exito) { 
            enEspera = false;
            setEstado("finalizado");
            return "IO[pid=" + getPid() + "] abrió '" + rutaPrograma + "' con éxito.";
        } else {  
            reintentos++; //si falla incrementa el contador de reintentos
            if (reintentos > maxReintentos) { // Si se agotaron los reintentos, finaliza con fallo
                enEspera = false;
                setEstado("finalizado");
                return "IO[pid=" + getPid() + "] falló abrir '" + rutaPrograma + "' (sin más reintentos).";
            } else {
                // Reintenta: vuelve a esperar el tiempo base.
                tiempoEsperaRestante = tiempoEsperaBase;
                setEstado("bloqueado");
                return "IO[pid=" + getPid() + "] falló al abrir '" + rutaPrograma
                        + "'. Reintentando (" + reintentos + "/" + maxReintentos + ").";
            }
        }
    }

    @Override
    public String toString() {
        return String.format(
            "[%s pid=%d, nombre=%s, estado=%s]", // Formato de cadena: %s y %d son marcadores. String.format(...) los sustituye en orden con: 1) nombre de la clase, 2) pid, 3) nombre y 4) estado, y retorna el texto resultante (no imprime).
            getClass().getSimpleName(), getPid(), getNombre(), getEstado()
        );
    }
}

