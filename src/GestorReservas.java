import java.util.Locale;

// TODO 4 (Bajo Acoplamiento por Constructor): Validar usando validador y notificar usando notificación.
// Si no es válida, retornar "Reserva invalida: " + reserva.getCodigo()....
// Si es válida, retornar notificacion.enviar(codigo + " - " + huésped + " ($" + total con 2 decimales + ")").
public class GestorReservas {
    private final ValidadorReserva validador;
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        if (reserva == null) {
            return "Reserva invalida: SIN_CODIGO";
        }
        if (!validador.esValida(reserva)) {
            return "Reserva invalida: " + reserva.getCodigo();
        }

        double total = reserva.getNoches() * reserva.getTarifaNoche();
        String totalFormateado = String.format(Locale.US, "%.2f", total);
        String mensaje = reserva.getCodigo() + " - " + reserva.getHuesped() + " ($" + totalFormateado + ")";
        return notificacion.enviar(mensaje);
    }
}