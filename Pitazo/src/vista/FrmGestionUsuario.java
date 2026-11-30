package vista;

import controlador.ReglaNegocioException;
import controlador.UsuarioControlador;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

public class FrmGestionUsuario extends javax.swing.JFrame {

    private final UsuarioControlador controlador;
    private final JFrame ventanaAnterior;
    private final List<Usuario> mostrados = new ArrayList<>();
    private DefaultTableModel modelo;

    public FrmGestionUsuario(UsuarioControlador controlador, JFrame ventanaAnterior) {
        this.controlador = controlador;
        this.ventanaAnterior = ventanaAnterior;
        initComponents();
        modelo = (DefaultTableModel) tblUsuarios.getModel();
        tblUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblUsuarios.getTableHeader().setReorderingAllowed(false);
        for (Rol rol : controlador.listarRoles()) {
            cmbRol.addItem(rol);
        }
        tblUsuarios.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblUsuarios.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < mostrados.size()) {
                llenar(mostrados.get(fila));
            }
        });
        cargarTabla();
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
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblRol = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox<>();
        lblContrasena = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        lblConfirmar = new javax.swing.JLabel();
        txtConfirmar = new javax.swing.JPasswordField();
        lblAyuda = new javax.swing.JLabel();
        scrUsuarios = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnCambiarContrasena = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Usuarios - FrmGestionUsuario");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        pnlFondo.setBackground(new java.awt.Color(238, 241, 245));
        pnlFondo.setPreferredSize(new java.awt.Dimension(880, 470));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Gestión de Usuarios");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 880, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 880, 50);

        lblId.setText("ID:");
        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblId);
        lblId.setBounds(20, 75, 100, 25);

        pnlFondo.add(txtId);
        txtId.setBounds(120, 75, 170, 25);

        lblUsuario.setText("Usuario:");
        lblUsuario.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblUsuario);
        lblUsuario.setBounds(20, 110, 100, 25);

        pnlFondo.add(txtUsuario);
        txtUsuario.setBounds(120, 110, 170, 25);

        lblNombre.setText("Nombre:");
        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblNombre);
        lblNombre.setBounds(20, 145, 100, 25);

        pnlFondo.add(txtNombre);
        txtNombre.setBounds(120, 145, 170, 25);

        lblRol.setText("Rol:");
        lblRol.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblRol);
        lblRol.setBounds(20, 180, 100, 25);

        pnlFondo.add(cmbRol);
        cmbRol.setBounds(120, 180, 170, 25);

        lblContrasena.setText("Contraseña:");
        lblContrasena.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblContrasena);
        lblContrasena.setBounds(20, 215, 100, 25);

        pnlFondo.add(txtContrasena);
        txtContrasena.setBounds(120, 215, 170, 25);

        lblConfirmar.setText("Confirmar:");
        lblConfirmar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblConfirmar);
        lblConfirmar.setBounds(20, 250, 100, 25);

        pnlFondo.add(txtConfirmar);
        txtConfirmar.setBounds(120, 250, 170, 25);

        lblAyuda.setText("<html>La contraseña se usa en <b>Guardar</b> y en <b>Cambiar contraseña</b>.<br>Mínimo 6 caracteres, con letras y números.<br><b>Actualizar</b> no cambia la contraseña.</html>");
        lblAyuda.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        pnlFondo.add(lblAyuda);
        lblAyuda.setBounds(20, 290, 280, 70);

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Usuario", "Nombre", "Rol"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrUsuarios.setViewportView(tblUsuarios);
        pnlFondo.add(scrUsuarios);
        scrUsuarios.setBounds(310, 75, 550, 300);

        lblTotal.setText(" ");
        lblTotal.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblTotal);
        lblTotal.setBounds(310, 385, 550, 20);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnGuardar);
        btnGuardar.setBounds(25, 420, 100, 30);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnBuscar);
        btnBuscar.setBounds(135, 420, 100, 30);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnActualizar);
        btnActualizar.setBounds(245, 420, 100, 30);

        btnCambiarContrasena.setText("Cambiar contraseña");
        btnCambiarContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarContrasenaActionPerformed(evt);
            }
        });
        pnlFondo.add(btnCambiarContrasena);
        btnCambiarContrasena.setBounds(355, 420, 170, 30);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnEliminar);
        btnEliminar.setBounds(535, 420, 100, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnLimpiar);
        btnLimpiar.setBounds(645, 420, 100, 30);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        pnlFondo.add(btnVolver);
        btnVolver.setBounds(755, 420, 100, 30);

        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void btnCambiarContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarContrasenaActionPerformed
        cambiarContrasena();
    }//GEN-LAST:event_btnCambiarContrasenaActionPerformed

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
            controlador.registrar(txtId.getText(), txtUsuario.getText(), txtNombre.getText(),
                    (Rol) cmbRol.getSelectedItem(), txtContrasena.getPassword(), txtConfirmar.getPassword());
            Dialogos.info(this, "Usuario registrado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            limpiarContrasenas();
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void buscar() {
        try {
            Usuario usuario = controlador.consultarPorId(txtId.getText());
            int fila = mostrados.indexOf(usuario);
            if (fila >= 0) {
                tblUsuarios.setRowSelectionInterval(fila, fila);
                tblUsuarios.scrollRectToVisible(tblUsuarios.getCellRect(fila, 0, true));
            }
            llenar(usuario);
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            controlador.modificar(txtId.getText(), txtUsuario.getText(), txtNombre.getText(),
                    (Rol) cmbRol.getSelectedItem());
            Dialogos.info(this, "Usuario actualizado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void cambiarContrasena() {
        try {
            controlador.cambiarContrasena(txtId.getText(), txtContrasena.getPassword(), txtConfirmar.getPassword());
            limpiarContrasenas();
            Dialogos.info(this, "Contraseña cambiada correctamente.");
        } catch (ReglaNegocioException ex) {
            limpiarContrasenas();
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            Dialogos.error(this, "Seleccione o busque el usuario que desea eliminar.");
            return;
        }
        if (!Dialogos.confirmar(this, "¿Eliminar el usuario con ID " + id + "?")) {
            return;
        }
        try {
            controlador.eliminar(id);
            Dialogos.info(this, "Usuario eliminado correctamente.");
            limpiar();
            cargarTabla();
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    private void limpiar() {
        txtId.setText("");
        txtUsuario.setText("");
        txtNombre.setText("");
        limpiarContrasenas();
        txtId.setEditable(true);
        if (cmbRol.getItemCount() > 0) {
            cmbRol.setSelectedIndex(0);
        }
        tblUsuarios.clearSelection();
        txtId.requestFocus();
    }

    private void limpiarContrasenas() {
        txtContrasena.setText("");
        txtConfirmar.setText("");
    }

    private void llenar(Usuario usuario) {
        txtId.setText(String.valueOf(usuario.getId()));
        txtUsuario.setText(usuario.getNombreUsuario());
        txtNombre.setText(usuario.getNombreCompleto());
        cmbRol.setSelectedItem(usuario.getRol());
        limpiarContrasenas();
        txtId.setEditable(false);
    }

    private void cargarTabla() {
        try {
            List<Usuario> usuarios = controlador.listarUsuarios();
            mostrados.clear();
            mostrados.addAll(usuarios);
            modelo.setRowCount(0);
            for (Usuario u : usuarios) {
                modelo.addRow(new Object[]{u.getId(), u.getNombreUsuario(), u.getNombreCompleto(), u.getRol().getNombre()});
            }
            lblTotal.setText("Total de usuarios: " + usuarios.size());
        } catch (ReglaNegocioException ex) {
            Dialogos.error(this, ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCambiarContrasena;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<modelo.entidades.Rol> cmbRol;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblConfirmar;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrUsuarios;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JPasswordField txtConfirmar;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
