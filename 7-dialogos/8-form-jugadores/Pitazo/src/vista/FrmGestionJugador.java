package vista;

import controlador.JugadorControlador;
import controlador.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

public class FrmGestionJugador extends javax.swing.JFrame {

    private static final String TODOS = "Todos los equipos";

    private final JugadorControlador controlador;
    private final JFrame ventanaAnterior;
    private final List<Jugador> mostrados = new ArrayList<>();
    private DefaultTableModel modelo;
    private boolean recargandoEquipos;

    public FrmGestionJugador(JugadorControlador controlador, JFrame ventanaAnterior) {
        this.controlador = controlador;
        this.ventanaAnterior = ventanaAnterior;
        initComponents();
        modelo = (DefaultTableModel) tblJugadores.getModel();
        tblJugadores.getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblJugadores.getTableHeader().setReorderingAllowed(false);
        tblJugadores.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblJugadores.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < mostrados.size()) {
                llenar(mostrados.get(fila));
            }
        });
        cargarEquipos();
        cargarTabla();
        setLocationRelativeTo(ventanaAnterior);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblIdentificacion = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblEdad = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        lblCamiseta = new javax.swing.JLabel();
        txtCamiseta = new javax.swing.JTextField();
        lblEquipo = new javax.swing.JLabel();
        cmbEquipo = new javax.swing.JComboBox<>();
        lblPlantilla = new javax.swing.JLabel();
        cmbPlantilla = new javax.swing.JComboBox<>();
        scrJugadores = new javax.swing.JScrollPane();
        tblJugadores = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Jugadores - FrmGestionJugador");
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
        pnlFondo.setPreferredSize(new java.awt.Dimension(840, 470));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Gestión de Jugadores");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 840, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 840, 50);

        lblIdentificacion.setText("Identificación:");
        lblIdentificacion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblIdentificacion);
        lblIdentificacion.setBounds(20, 75, 100, 25);

        pnlFondo.add(txtIdentificacion);
        txtIdentificacion.setBounds(120, 75, 170, 25);

        lblNombre.setText("Nombre:");
        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblNombre);
        lblNombre.setBounds(20, 110, 100, 25);

        pnlFondo.add(txtNombre);
        txtNombre.setBounds(120, 110, 170, 25);

        lblApellido.setText("Apellido:");
        lblApellido.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblApellido);
        lblApellido.setBounds(20, 145, 100, 25);

        pnlFondo.add(txtApellido);
        txtApellido.setBounds(120, 145, 170, 25);

        lblEdad.setText("Edad:");
        lblEdad.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblEdad);
        lblEdad.setBounds(20, 180, 100, 25);

        pnlFondo.add(txtEdad);
        txtEdad.setBounds(120, 180, 170, 25);

        lblCamiseta.setText("Camiseta:");
        lblCamiseta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblCamiseta);
        lblCamiseta.setBounds(20, 215, 100, 25);

        pnlFondo.add(txtCamiseta);
        txtCamiseta.setBounds(120, 215, 170, 25);

        lblEquipo.setText("Equipo:");
        lblEquipo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblEquipo);
        lblEquipo.setBounds(20, 250, 100, 25);

        pnlFondo.add(cmbEquipo);
        cmbEquipo.setBounds(120, 250, 170, 25);

        lblPlantilla.setText("Plantilla de:");
        lblPlantilla.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblPlantilla);
        lblPlantilla.setBounds(310, 75, 90, 25);

        cmbPlantilla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPlantillaActionPerformed(evt);
            }
        });
        pnlFondo.add(cmbPlantilla);
        cmbPlantilla.setBounds(400, 75, 420, 25);

        tblJugadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Apellido", "Edad", "Camiseta", "Equipo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrJugadores.setViewportView(tblJugadores);
        pnlFondo.add(scrJugadores);
        scrJugadores.setBounds(310, 110, 510, 270);

        lblTotal.setText(" ");
        lblTotal.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblTotal);
        lblTotal.setBounds(310, 385, 510, 20);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnGuardar);
        btnGuardar.setBounds(95, 420, 100, 30);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnBuscar);
        btnBuscar.setBounds(205, 420, 100, 30);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnActualizar);
        btnActualizar.setBounds(315, 420, 100, 30);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnEliminar);
        btnEliminar.setBounds(425, 420, 100, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnLimpiar);
        btnLimpiar.setBounds(535, 420, 100, 30);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        pnlFondo.add(btnVolver);
        btnVolver.setBounds(645, 420, 100, 30);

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

    private void cmbPlantillaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPlantillaActionPerformed
        if (!recargandoEquipos) {
            cargarTabla();
        }
    }//GEN-LAST:event_cmbPlantillaActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardar();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscar();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void guardar() {
        try {
            controlador.registrar(txtIdentificacion.getText(), txtApellido.getText(), txtNombre.getText(),
                    txtEdad.getText(), txtCamiseta.getText(), (Equipo) cmbEquipo.getSelectedItem());
            Dialogos.info(this, "Jugador registrado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void buscar() {
        try {
            Jugador jugador = controlador.consultarPorId(txtIdentificacion.getText());
            cmbPlantilla.setSelectedIndex(0);
            int fila = mostrados.indexOf(jugador);
            if (fila >= 0) {
                tblJugadores.setRowSelectionInterval(fila, fila);
                tblJugadores.scrollRectToVisible(tblJugadores.getCellRect(fila, 0, true));
            }
            llenar(jugador);
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            controlador.modificar(txtIdentificacion.getText(), txtApellido.getText(), txtNombre.getText(),
                    txtEdad.getText(), txtCamiseta.getText(), (Equipo) cmbEquipo.getSelectedItem());
            Dialogos.info(this, "Jugador actualizado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        String id = txtIdentificacion.getText().trim();
        if (id.isEmpty()) {
            Dialogos.error(this, "Seleccione o busque el jugador que desea eliminar.");
            return;
        }
        if (!Dialogos.confirmar(this, "¿Eliminar al jugador con identificación " + id + "?")) {
            return;
        }
        try {
            controlador.eliminar(id);
            Dialogos.info(this, "Jugador eliminado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void limpiar() {
        txtIdentificacion.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtCamiseta.setText("");
        txtIdentificacion.setEditable(true);
        if (cmbEquipo.getItemCount() > 0) {
            cmbEquipo.setSelectedIndex(0);
        }
        tblJugadores.clearSelection();
        txtIdentificacion.requestFocus();
    }

    private void llenar(Jugador jugador) {
        txtIdentificacion.setText(String.valueOf(jugador.getId()));
        txtNombre.setText(jugador.getNombre());
        txtApellido.setText(jugador.getApellido());
        txtEdad.setText(String.valueOf(jugador.getEdad()));
        txtCamiseta.setText(String.valueOf(jugador.getDorsal()));
        seleccionarEquipo(cmbEquipo, jugador.getEquipo().getId());
        txtIdentificacion.setEditable(false);
    }

    private void cargarEquipos() {
        try {
            List<Equipo> equipos = controlador.listarEquiposDisponibles();
            Object elegidoForm = cmbEquipo.getSelectedItem();
            Object elegidoFiltro = cmbPlantilla.getSelectedItem();

            recargandoEquipos = true;
            cmbEquipo.removeAllItems();
            cmbPlantilla.removeAllItems();
            cmbPlantilla.addItem(TODOS);
            for (Equipo equipo : equipos) {
                cmbEquipo.addItem(equipo);
                cmbPlantilla.addItem(equipo);
            }
            if (elegidoForm instanceof Equipo e) {
                seleccionarEquipo(cmbEquipo, e.getId());
            }
            if (elegidoFiltro instanceof Equipo e) {
                seleccionarEquipo(cmbPlantilla, e.getId());
            }
            recargandoEquipos = false;

            if (elegidoFiltro instanceof Equipo && !(cmbPlantilla.getSelectedItem() instanceof Equipo)) {
                cargarTabla();
            }
        } catch (ReglaNegocioException ex) {
            recargandoEquipos = false;
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void cargarTabla() {
        try {
            Object filtro = cmbPlantilla.getSelectedItem();
            List<Jugador> jugadores = filtro instanceof Equipo equipo
                    ? controlador.consultarPlantilla(equipo)
                    : controlador.listarJugadores();

            mostrados.clear();
            mostrados.addAll(jugadores);
            modelo.setRowCount(0);
            for (Jugador j : jugadores) {
                modelo.addRow(new Object[]{j.getId(), j.getNombre(), j.getApellido(), j.getEdad(),
                    j.getDorsal(), j.getEquipo().getNombre()});
            }
            lblTotal.setText(filtro instanceof Equipo equipo
                    ? "Plantilla de " + equipo.getNombre() + ": " + jugadores.size() + " jugador(es)"
                    : "Total de jugadores: " + jugadores.size());
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private static void seleccionarEquipo(JComboBox<?> combo, int idEquipo) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i) instanceof Equipo e && e.getId() == idEquipo) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<modelo.entidades.Equipo> cmbEquipo;
    private javax.swing.JComboBox<Object> cmbPlantilla;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCamiseta;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblEquipo;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPlantilla;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrJugadores;
    private javax.swing.JTable tblJugadores;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCamiseta;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
