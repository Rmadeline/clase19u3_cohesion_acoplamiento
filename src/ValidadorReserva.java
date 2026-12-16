// TODO 1 (Alta Cohesión): Implementar la validación exclusiva de datos de una Reserva.
// Debe retornar true solo cuando reserva != null, huésped no esté vacío y noches > 0....
public class ValidadorReserva {
    public boolean esValida(Reserva reserva) {
        if (reserva == null) {
            return false;
        }
        String huesped = reserva.getHuesped();
        if (huesped == null || huesped.trim().isEmpty()) {
            return false;
        }
        return reserva.getNoches() > 0;
    }
}