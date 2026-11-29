package vista;

import controlador.EstadisticaControlador;
import controlador.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

public class FrmEstadisticaJugador extends javax.swing.JFrame {

    private final EstadisticaControlador controlador;
    private final JFrame ventanaAnterior;
    private final List<Jugador> mostrados = new ArrayList<>();
    private DefaultTableModel modelo;
    private boolean recargandoEquipos;

    public FrmEstadisticaJugador(EstadisticaControlador controlador, JFrame ventanaAnterior) {
        this.controlador = controlador;
        this.ventanaAnterior = ventanaAnterior;
        initComponents();
        modelo = (DefaultTableModel) tblEstadisticas.getModel();
        tblEstadisticas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblEstadisticas.getTableHeader().setReorderingAllowed(false);
        Dialogos.anchos(tblEstadisticas, 45, 65, 170, 50, 50, 55, 40, 40);
        tblEstadisticas.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblEstadisticas.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < mostrados.size()) {
                prepararRegistro(mostrados.get(fila));
            }
        });
        cargarEquipos();
        limpiar();
        setLocationRelativeTo(ventanaAnterior);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblIdJugador = new javax.swing.JLabel();
        txtIdJugador = new javax.swing.JTextField();
        lblJugador = new javax.swing.JLabel();
        lblNombreJugador = new javax.swing.JLabel();
        lblMinutos = new javax.swing.JLabel();
        txtMinutos = new javax.swing.JTextField();
        lblGoles = new javax.swing.JLabel();
        txtGoles = new javax.swing.JTextField();
        lblFaltas = new javax.swing.JLabel();
        txtFaltas = new javax.swing.JTextField();
        lblAmarillas = new javax.swing.JLabel();
        txtAmarillas = new javax.swing.JTextField();
        lblRojas = new javax.swing.JLabel();
        txtRojas = new javax.swing.JTextField();
        lblAyuda = new javax.swing.JLabel();
        lblEquipoFiltro = new javax.swing.JLabel();
        cmbEquipo = new javax.swing.JComboBox<>();
        scrEstadisticas = new javax.swing.JScrollPane();
        tblEstadisticas = new javax.swing.JTable();
        lblResumen = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Estadísticas - FrmEstadisticaJugador");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        pnlFondo.setBackground(new java.awt.Color(238, 241, 245));
        pnlFondo.setPreferredSize(new java.awt.Dimension(860, 470));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Estadísticas de Jugadores");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 860, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 860, 50);

        lblIdJugador.setText("ID jugador:");
        lblIdJugador.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblIdJugador);
        lblIdJugador.setBounds(20, 75, 100, 25);
        pnlFondo.add(txtIdJugador);
        txtIdJugador.setBounds(120, 75, 160, 25);

        lblJugador.setText("Jugador:");
        lblJugador.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblJugador);
        lblJugador.setBounds(20, 110, 100, 25);

        lblNombreJugador.setText(" ");
        lblNombreJugador.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblNombreJugador);
        lblNombreJugador.setBounds(120, 110, 160, 25);

        lblMinutos.setText("Minutos:");
        lblMinutos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblMinutos);
        lblMinutos.setBounds(20, 145, 100, 25);
        pnlFondo.add(txtMinutos);
        txtMinutos.setBounds(120, 145, 160, 25);

        lblGoles.setText("Goles:");
        lblGoles.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblGoles);
        lblGoles.setBounds(20, 180, 100, 25);
        pnlFondo.add(txtGoles);
        txtGoles.setBounds(120, 180, 160, 25);

        lblFaltas.setText("Faltas:");
        lblFaltas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblFaltas);
        lblFaltas.setBounds(20, 215, 100, 25);
        pnlFondo.add(txtFaltas);
        txtFaltas.setBounds(120, 215, 160, 25);

        lblAmarillas.setText("Amarillas:");
        lblAmarillas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblAmarillas);
        lblAmarillas.setBounds(20, 250, 100, 25);
        pnlFondo.add(txtAmarillas);
        txtAmarillas.setBounds(120, 250, 160, 25);

        lblRojas.setText("Rojas:");
        lblRojas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblRojas);
        lblRojas.setBounds(20, 285, 100, 25);
        pnlFondo.add(txtRojas);
        txtRojas.setBounds(120, 285, 160, 25);

        lblAyuda.setText("<html><b>Registrar partido</b> suma lo de un partido.<br><b>Modificar totales</b> corrige el acumulado:<br>use primero <b>Consultar</b>.</html>");
        pnlFondo.add(lblAyuda);
        lblAyuda.setBounds(20, 320, 270, 60);

        lblEquipoFiltro.setText("Equipo:");
        lblEquipoFiltro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblEquipoFiltro);
        lblEquipoFiltro.setBounds(300, 75, 60, 25);

        cmbEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbEquipoActionPerformed(evt);
            }
        });
        pnlFondo.add(cmbEquipo);
        cmbEquipo.setBounds(360, 75, 480, 25);

        tblEstadisticas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Camiseta", "Jugador", "Min", "Goles", "Faltas", "TA", "TR"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrEstadisticas.setViewportView(tblEstadisticas);

        pnlFondo.add(scrEstadisticas);
        scrEstadisticas.setBounds(320, 110, 540, 270);

        lblResumen.setText(" ");
        lblResumen.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblResumen);
        lblResumen.setBounds(300, 385, 540, 20);

        btnRegistrar.setText("Registrar partido");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnRegistrar);
        btnRegistrar.setBounds(120, 420, 140, 30);

        btnModificar.setText("Modificar totales");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnModificar);
        btnModificar.setBounds(270, 420, 140, 30);

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnConsultar);
        btnConsultar.setBounds(420, 420, 100, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnLimpiar);
        btnLimpiar.setBounds(530, 420, 100, 30);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        pnlFondo.add(btnVolver);
        btnVolver.setBounds(640, 420, 100, 30);

        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        cargarEquipos();
    }//GEN-LAST:event_formWindowActivated

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
            ventanaAnterior.toFront();
        }
    }//GEN-LAST:event_formWindowClosed

    private void cmbEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEquipoActionPerformed
        if (!recargandoEquipos) {
            cargarTabla();
        }
    }//GEN-LAST:event_cmbEquipoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        modificar();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        consultar();
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void registrar() {
        try {
            controlador.registrar(txtIdJugador.getText(), txtMinutos.getText(), txtGoles.getText(),
                    txtFaltas.getText(), txtAmarillas.getText(), txtRojas.getText());
            Dialogos.info(this, "Estadísticas del partido sumadas al jugador.");
            despuesDeGuardar();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void modificar() {
        if (!Dialogos.confirmar(this, "Los valores escritos reemplazarán los totales del jugador. ¿Continuar?")) {
            return;
        }
        try {
            controlador.modificar(txtIdJugador.getText(), txtMinutos.getText(), txtGoles.getText(),
                    txtFaltas.getText(), txtAmarillas.getText(), txtRojas.getText());
            Dialogos.info(this, "Totales del jugador actualizados.");
            despuesDeGuardar();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void consultar() {
        try {
            Jugador jugador = controlador.consultarPorJugador(txtIdJugador.getText());
            seleccionarEquipo(jugador.getEquipo().getId());
            seleccionarFila(jugador);
            mostrarTotales(jugador);
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void despuesDeGuardar() {
        String id = txtIdJugador.getText().trim();
        cargarTabla();
        try {
            Jugador jugador = controlador.consultarPorJugador(id);
            seleccionarFila(jugador);
            prepararRegistro(jugador);
        } catch (ReglaNegocioException ex) {
            limpiar();
        }
    }

    private void limpiar() {
        txtIdJugador.setText("");
        lblNombreJugador.setText(" ");
        ponerCeros();
        tblEstadisticas.clearSelection();
        txtIdJugador.requestFocus();
    }

    private void prepararRegistro(Jugador jugador) {
        txtIdJugador.setText(String.valueOf(jugador.getId()));
        lblNombreJugador.setText(jugador.toString());
        ponerCeros();
    }

    private void mostrarTotales(Jugador jugador) {
        txtIdJugador.setText(String.valueOf(jugador.getId()));
        lblNombreJugador.setText(jugador.toString());
        txtMinutos.setText(String.valueOf(jugador.getMinutosJugados()));
        txtGoles.setText(String.valueOf(jugador.getGoles()));
        txtFaltas.setText(String.valueOf(jugador.getFaltas()));
        txtAmarillas.setText(String.valueOf(jugador.contarAmarillas()));
        txtRojas.setText(String.valueOf(jugador.contarRojas()));
    }

    private void ponerCeros() {
        txtMinutos.setText("0");
        txtGoles.setText("0");
        txtFaltas.setText("0");
        txtAmarillas.setText("0");
        txtRojas.setText("0");
    }

    private void seleccionarFila(Jugador jugador) {
        int fila = mostrados.indexOf(jugador);
        if (fila >= 0) {
            tblEstadisticas.getSelectionModel().setValueIsAdjusting(true);
            tblEstadisticas.setRowSelectionInterval(fila, fila);
            tblEstadisticas.getSelectionModel().setValueIsAdjusting(false);
            tblEstadisticas.scrollRectToVisible(tblEstadisticas.getCellRect(fila, 0, true));
        }
    }

    private void seleccionarEquipo(int idEquipo) {
        for (int i = 0; i < cmbEquipo.getItemCount(); i++) {
            if (cmbEquipo.getItemAt(i).getId() == idEquipo) {
                if (cmbEquipo.getSelectedIndex() != i) {
                    cmbEquipo.setSelectedIndex(i);
                }
                return;
            }
        }
    }

    private void cargarEquipos() {
        try {
            List<Equipo> equipos = controlador.listarEquipos();
            Equipo elegido = (Equipo) cmbEquipo.getSelectedItem();
            recargandoEquipos = true;
            cmbEquipo.removeAllItems();
            for (Equipo equipo : equipos) {
                cmbEquipo.addItem(equipo);
            }
            if (elegido != null) {
                seleccionarEquipo(elegido.getId());
            }
            recargandoEquipos = false;
            Equipo actual = (Equipo) cmbEquipo.getSelectedItem();
            if (elegido == null || actual == null || actual.getId() != elegido.getId()) {
                cargarTabla();
            }
        } catch (ReglaNegocioException ex) {
            recargandoEquipos = false;
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void cargarTabla() {
        mostrados.clear();
        modelo.setRowCount(0);
        Equipo equipo = (Equipo) cmbEquipo.getSelectedItem();
        if (equipo == null) {
            lblResumen.setText("Registre primero un equipo con jugadores.");
            return;
        }
        try {
            mostrados.addAll(controlador.consultarPorEquipo(equipo));
            for (Jugador j : mostrados) {
                modelo.addRow(new Object[]{j.getId(), j.getDorsal(), j.getNombreCompleto(), j.getMinutosJugados(),
                    j.getGoles(), j.getFaltas(), j.contarAmarillas(), j.contarRojas()});
            }
            EstadisticaControlador.ResumenEquipo r = controlador.resumirEquipo(equipo);
            lblResumen.setText("Totales: " + r.goles + " goles · " + r.minutos + " min · " + r.faltas + " faltas · "
                    + r.amarillas + " TA · " + r.rojas + " TR · Goleador: "
                    + (r.goleador != null ? r.goleador.getNombreCompleto() + " (" + r.goleador.getGoles() + ")" : "—"));
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<modelo.entidades.Equipo> cmbEquipo;
    private javax.swing.JLabel lblAmarillas;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblEquipoFiltro;
    private javax.swing.JLabel lblFaltas;
    private javax.swing.JLabel lblGoles;
    private javax.swing.JLabel lblIdJugador;
    private javax.swing.JLabel lblJugador;
    private javax.swing.JLabel lblMinutos;
    private javax.swing.JLabel lblNombreJugador;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblRojas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrEstadisticas;
    private javax.swing.JTable tblEstadisticas;
    private javax.swing.JTextField txtAmarillas;
    private javax.swing.JTextField txtFaltas;
    private javax.swing.JTextField txtGoles;
    private javax.swing.JTextField txtIdJugador;
    private javax.swing.JTextField txtMinutos;
    private javax.swing.JTextField txtRojas;
    // End of variables declaration//GEN-END:variables
}
