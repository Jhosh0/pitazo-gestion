package vista;

import controlador.CampeonatoControlador;
import controlador.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Campeonato;
import modelo.entidades.Equipo;

public class FrmGestionCampeonato extends javax.swing.JFrame {

    private final CampeonatoControlador controlador;
    private final JFrame ventanaAnterior;
    private final List<Campeonato> campeonatosMostrados = new ArrayList<>();
    private final List<Equipo> inscritosMostrados = new ArrayList<>();
    private DefaultTableModel modeloCampeonatos;
    private DefaultTableModel modeloInscritos;
    private Campeonato seleccionado;

    public FrmGestionCampeonato(CampeonatoControlador controlador, JFrame ventanaAnterior) {
        this.controlador = controlador;
        this.ventanaAnterior = ventanaAnterior;
        initComponents();
        modeloCampeonatos = (DefaultTableModel) tblCampeonatos.getModel();
        modeloInscritos = (DefaultTableModel) tblInscritos.getModel();
        tblCampeonatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblInscritos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCampeonatos.getTableHeader().setReorderingAllowed(false);
        tblInscritos.getTableHeader().setReorderingAllowed(false);
        tblCampeonatos.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblCampeonatos.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < campeonatosMostrados.size()) {
                seleccionar(campeonatosMostrados.get(fila));
            }
        });
        cargarCampeonatos();
        mostrarInscripcion();
        setLocationRelativeTo(ventanaAnterior);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTemporada = new javax.swing.JLabel();
        txtTemporada = new javax.swing.JTextField();
        lblAyuda = new javax.swing.JLabel();
        scrCampeonatos = new javax.swing.JScrollPane();
        tblCampeonatos = new javax.swing.JTable();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        lblInscripcion = new javax.swing.JLabel();
        sepInscripcion = new javax.swing.JSeparator();
        lblSeleccionado = new javax.swing.JLabel();
        lblEquipo = new javax.swing.JLabel();
        cmbEquipo = new javax.swing.JComboBox<>();
        btnInscribir = new javax.swing.JButton();
        scrInscritos = new javax.swing.JScrollPane();
        tblInscritos = new javax.swing.JTable();
        btnRetirar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Torneos - FrmGestionCampeonato");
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
        pnlFondo.setPreferredSize(new java.awt.Dimension(760, 600));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Gestión de Torneos");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 760, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 760, 50);

        lblId.setText("ID:");
        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblId);
        lblId.setBounds(20, 75, 90, 25);

        pnlFondo.add(txtId);
        txtId.setBounds(110, 75, 170, 25);

        lblNombre.setText("Nombre:");
        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblNombre);
        lblNombre.setBounds(20, 110, 90, 25);

        pnlFondo.add(txtNombre);
        txtNombre.setBounds(110, 110, 170, 25);

        lblTemporada.setText("Temporada:");
        lblTemporada.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblTemporada);
        lblTemporada.setBounds(20, 145, 90, 25);

        txtTemporada.setToolTipText("Año del campeonato, por ejemplo 2026");
        pnlFondo.add(txtTemporada);
        txtTemporada.setBounds(110, 145, 170, 25);

        lblAyuda.setText("<html>Para buscar escriba el ID,<br>o el nombre y la temporada.</html>");
        lblAyuda.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblAyuda.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblAyuda);
        lblAyuda.setBounds(20, 185, 270, 40);

        tblCampeonatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Temporada", "Inscritos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrCampeonatos.setViewportView(tblCampeonatos);
        pnlFondo.add(scrCampeonatos);
        scrCampeonatos.setBounds(300, 75, 440, 160);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnGuardar);
        btnGuardar.setBounds(55, 250, 100, 30);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnBuscar);
        btnBuscar.setBounds(165, 250, 100, 30);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnActualizar);
        btnActualizar.setBounds(275, 250, 100, 30);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnEliminar);
        btnEliminar.setBounds(385, 250, 100, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnLimpiar);
        btnLimpiar.setBounds(495, 250, 100, 30);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        pnlFondo.add(btnVolver);
        btnVolver.setBounds(605, 250, 100, 30);

        lblInscripcion.setText("Inscripción de equipos");
        lblInscripcion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblInscripcion.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblInscripcion);
        lblInscripcion.setBounds(20, 295, 300, 20);

        pnlFondo.add(sepInscripcion);
        sepInscripcion.setBounds(20, 318, 720, 10);

        lblSeleccionado.setText(" ");
        lblSeleccionado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblSeleccionado);
        lblSeleccionado.setBounds(20, 325, 720, 25);

        lblEquipo.setText("Equipo:");
        lblEquipo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblEquipo);
        lblEquipo.setBounds(20, 360, 60, 25);

        pnlFondo.add(cmbEquipo);
        cmbEquipo.setBounds(80, 360, 300, 25);

        btnInscribir.setText("Inscribir");
        btnInscribir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInscribirActionPerformed(evt);
            }
        });
        pnlFondo.add(btnInscribir);
        btnInscribir.setBounds(390, 358, 110, 28);

        tblInscritos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Equipo", "Ciudad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrInscritos.setViewportView(tblInscritos);
        pnlFondo.add(scrInscritos);
        scrInscritos.setBounds(20, 395, 720, 150);

        btnRetirar.setText("Retirar equipo");
        btnRetirar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetirarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnRetirar);
        btnRetirar.setBounds(600, 555, 140, 30);

        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if (seleccionado != null) {
            cargarEquiposDisponibles();
        }
    }//GEN-LAST:event_formWindowActivated

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
            ventanaAnterior.toFront();
        }
    }//GEN-LAST:event_formWindowClosed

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

    private void btnInscribirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInscribirActionPerformed
        inscribir();
    }//GEN-LAST:event_btnInscribirActionPerformed

    private void btnRetirarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirarActionPerformed
        retirar();
    }//GEN-LAST:event_btnRetirarActionPerformed

    private void guardar() {
        try {
            controlador.registrar(txtId.getText(), txtNombre.getText(), txtTemporada.getText());
            Dialogos.info(this, "Campeonato registrado correctamente.");
            int id = Integer.parseInt(txtId.getText().trim());
            cargarCampeonatos();
            seleccionarEnTabla(id);
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void buscar() {
        try {
            Campeonato campeonato = txtId.getText().trim().isEmpty()
                    ? controlador.consultarPorNombreYAnio(txtNombre.getText(), txtTemporada.getText())
                    : controlador.consultarPorId(txtId.getText());
            seleccionarEnTabla(campeonato.getId());
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            controlador.modificar(txtId.getText(), txtNombre.getText(), txtTemporada.getText());
            Dialogos.info(this, "Campeonato actualizado correctamente.");
            int id = Integer.parseInt(txtId.getText().trim());
            cargarCampeonatos();
            seleccionarEnTabla(id);
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            Dialogos.error(this, "Seleccione o busque el campeonato que desea eliminar.");
            return;
        }
        if (!Dialogos.confirmar(this, "¿Eliminar el campeonato con ID " + id + "?")) {
            return;
        }
        try {
            controlador.eliminar(id);
            Dialogos.info(this, "Campeonato eliminado correctamente.");
            limpiar();
            cargarCampeonatos();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtTemporada.setText("");
        txtId.setEditable(true);
        tblCampeonatos.clearSelection();
        seleccionado = null;
        mostrarInscripcion();
        txtId.requestFocus();
    }

    private void inscribir() {
        try {
            controlador.inscribirEquipo(seleccionado, (Equipo) cmbEquipo.getSelectedItem());
            refrescarSeleccionado();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void retirar() {
        int fila = tblInscritos.getSelectedRow();
        if (fila < 0) {
            Dialogos.error(this, "Seleccione en la tabla el equipo que desea retirar.");
            return;
        }
        Equipo equipo = inscritosMostrados.get(fila);
        if (!Dialogos.confirmar(this, "¿Retirar a " + equipo.getNombre() + " de " + seleccionado.getNombre() + "?")) {
            return;
        }
        try {
            controlador.retirarEquipo(seleccionado, equipo);
            refrescarSeleccionado();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void seleccionar(Campeonato campeonato) {
        seleccionado = campeonato;
        txtId.setText(String.valueOf(campeonato.getId()));
        txtNombre.setText(campeonato.getNombre());
        txtTemporada.setText(String.valueOf(campeonato.getAnio()));
        txtId.setEditable(false);
        mostrarInscripcion();
    }

    private void refrescarSeleccionado() {
        int id = seleccionado.getId();
        cargarCampeonatos();
        seleccionarEnTabla(id);
    }

    private void seleccionarEnTabla(int idCampeonato) {
        for (int i = 0; i < campeonatosMostrados.size(); i++) {
            if (campeonatosMostrados.get(i).getId() == idCampeonato) {
                tblCampeonatos.setRowSelectionInterval(i, i);
                tblCampeonatos.scrollRectToVisible(tblCampeonatos.getCellRect(i, 0, true));
                seleccionar(campeonatosMostrados.get(i));
                return;
            }
        }
    }

    private void cargarCampeonatos() {
        try {
            List<Campeonato> campeonatos = controlador.listarCampeonatos();
            campeonatosMostrados.clear();
            campeonatosMostrados.addAll(campeonatos);
            modeloCampeonatos.setRowCount(0);
            for (Campeonato c : campeonatos) {
                modeloCampeonatos.addRow(new Object[]{c.getId(), c.getNombre(), c.getAnio(), c.cantidadInscritos()});
            }
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void mostrarInscripcion() {
        boolean hay = seleccionado != null;
        lblSeleccionado.setText(hay
                ? "Campeonato: " + seleccionado.getNombre() + " " + seleccionado.getAnio()
                : "Seleccione un campeonato en la tabla para inscribir o retirar equipos.");
        cmbEquipo.setEnabled(hay);
        btnInscribir.setEnabled(hay);
        btnRetirar.setEnabled(hay);
        cargarEquiposDisponibles();
        cargarInscritos();
    }

    private void cargarEquiposDisponibles() {
        Equipo elegido = (Equipo) cmbEquipo.getSelectedItem();
        cmbEquipo.removeAllItems();
        if (seleccionado == null) {
            return;
        }
        try {
            for (Equipo equipo : controlador.listarEquiposNoInscritos(seleccionado)) {
                cmbEquipo.addItem(equipo);
                if (elegido != null && equipo.getId() == elegido.getId()) {
                    cmbEquipo.setSelectedItem(equipo);
                }
            }
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void cargarInscritos() {
        modeloInscritos.setRowCount(0);
        inscritosMostrados.clear();
        if (seleccionado == null) {
            return;
        }
        try {
            inscritosMostrados.addAll(controlador.consultarInscritos(seleccionado));
            for (Equipo e : inscritosMostrados) {
                modeloInscritos.addRow(new Object[]{e.getId(), e.getNombre(), e.getCiudad()});
            }
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnInscribir;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRetirar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<modelo.entidades.Equipo> cmbEquipo;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblEquipo;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblInscripcion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSeleccionado;
    private javax.swing.JLabel lblTemporada;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrCampeonatos;
    private javax.swing.JScrollPane scrInscritos;
    private javax.swing.JSeparator sepInscripcion;
    private javax.swing.JTable tblCampeonatos;
    private javax.swing.JTable tblInscritos;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTemporada;
    // End of variables declaration//GEN-END:variables
}
