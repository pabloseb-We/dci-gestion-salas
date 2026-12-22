public class ValidadorSala {
    public static boolean cumpleCapacidad(int capacidadSala, int asistentes) {
        return capacidadSala >= asistentes && asistentes > 0;
    }
}