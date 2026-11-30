package vista;

import controlador.CampeonatoControlador;
import controlador.EquipoControlador;
import controlador.EstadisticaControlador;
import controlador.JugadorControlador;
import controlador.LoginControlador;
import controlador.PartidoControlador;
import controlador.UsuarioControlador;

public class Navegacion {

    private final LoginControlador loginControlador;
    private final UsuarioControlador usuarioControlador;
    private final EquipoControlador equipoControlador;
    private final JugadorControlador jugadorControlador;
    private final CampeonatoControlador campeonatoControlador;
    private final EstadisticaControlador estadisticaControlador;
    private final PartidoControlador partidoControlador;

    public Navegacion(LoginControlador loginControlador, UsuarioControlador usuarioControlador,
            EquipoControlador equipoControlador, JugadorControlador jugadorControlador,
            CampeonatoControlador campeonatoControlador, EstadisticaControlador estadisticaControlador,
            PartidoControlador partidoControlador) {
        this.loginControlador = loginControlador;
        this.usuarioControlador = usuarioControlador;
        this.equipoControlador = equipoControlador;
        this.jugadorControlador = jugadorControlador;
        this.campeonatoControlador = campeonatoControlador;
        this.estadisticaControlador = estadisticaControlador;
        this.partidoControlador = partidoControlador;
    }

    public void mostrarLogin() {
        new FrmLogin(this).setVisible(true);
    }

    public void mostrarMenu() {
        new FrmPrincipal(this).setVisible(true);
    }

    LoginControlador getLoginControlador() {
        return loginControlador;
    }

    UsuarioControlador getUsuarioControlador() {
        return usuarioControlador;
    }

    EquipoControlador getEquipoControlador() {
        return equipoControlador;
    }

    JugadorControlador getJugadorControlador() {
        return jugadorControlador;
    }

    CampeonatoControlador getCampeonatoControlador() {
        return campeonatoControlador;
    }

    EstadisticaControlador getEstadisticaControlador() {
        return estadisticaControlador;
    }

    PartidoControlador getPartidoControlador() {
        return partidoControlador;
    }
}