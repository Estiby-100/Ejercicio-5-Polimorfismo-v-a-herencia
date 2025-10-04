/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: CPUProcess
 * Descripción: Proceso que simula trabajo de CPU sumando números. En cada
 *              ejecución avanza una porción (lotePorTick) de la lista de
 *              operandos y acumula el resultado. 
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.List;

public class CPUProcess extends Proceso {
    private final List<Integer> operandos;
    private int indiceActual;
    private long resultadoParcial;
    private int lotePorTick;

    public CPUProcess(int pid, String nombre, List<Integer> operandos, int lotePorTick) {
        super(pid, nombre);
        this.operandos = List.copyOf(operandos); // Crea una copia  de la lista recibida para evitar que desde fuera la modifiquen mientras el proceso trabaja.
        this.indiceActual = 0;   // Comienza desde el primer elemento (posición 0) de la lista de operandos
        this.resultadoParcial = 0L;  // Inicializa el acumulado de la suma en 0 
        this.lotePorTick = Math.max(1, lotePorTick); // Asegura que como mínimo se procese 1 elemento por ejecución 
    }

    public List<Integer> getOperandos() { return operandos; }
    public int getIndiceActual() { return indiceActual; }
    public long getResultadoParcial() { return resultadoParcial; }
    public void setLotePorTick(int lotePorTick) { this.lotePorTick = Math.max(1, lotePorTick); }

    @Override
    public String ejecutar() {
        if ("finalizado".equals(getEstado())) { // Si el proceso ya está finalizado, no hace nada y retorna un mensaje.
            return getPid() + ": ya estaba finalizado.";
        }

        setEstado("ejecutando");

        int procesados = 0; // Contador de operandos procesados en esta ejecución
        while (procesados < lotePorTick && indiceActual < operandos.size()) { // mientras procesados sea menor que lotePorTick e indiceActual sea menor que el tamaño de la lista de operandos
            resultadoParcial += operandos.get(indiceActual); // Suma el operando actual al resultado parcial
            indiceActual++;
            procesados++; // Incrementa el contador
        }

        if (indiceActual >= operandos.size()) { // Si ya se procesaron todos los operandos, marca el proceso como finalizado
            setEstado("finalizado");
            return "CPU[pid=" + getPid() + "] terminó suma. Resultado=" + resultadoParcial 
                    + " (procesados=" + indiceActual + "/" + operandos.size() + ")."; 
        } else { // Si aún quedan operandos por procesar, marca el proceso como listo para la próxima ejecución
            setEstado("listo");
            return "CPU[pid=" + getPid() + "] sumó " + procesados + " elem. Parcial=" + resultadoParcial
                    + " (idx=" + indiceActual + "/" + operandos.size() + ").";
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
