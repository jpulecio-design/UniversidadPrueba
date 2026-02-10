package Vista;

import Utilidades.Clase;
import Utilidades.Curso;
import Utilidades.Estudiante;
import Utilidades.Facultad;
import Utilidades.Profesor;
import Utilidades.Universidad;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Vista extends javax.swing.JFrame {

    private Universidad universidad;

    public Vista() {
        initComponents();
        configurarTablaSolicitantes();
        DefaultTableModel modeloInicial = new DefaultTableModel();
        modeloInicial.addColumn("ID");
        modeloInicial.addColumn("Nombre");
        tablaSolicitantes.setModel(modeloInicial);

        universidad = new Universidad();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        btnAgregarCurso = new javax.swing.JButton();
        btnModificarCurso = new javax.swing.JButton();
        btnEliminarCurso = new javax.swing.JButton();
        txtCodigoCurso = new javax.swing.JTextField();
        txtNombreCurso = new javax.swing.JTextField();
        txtCreditosCurso = new javax.swing.JTextField();
        txtCupoMaximo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtUsableCursos = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        btnLimpiarCurso = new javax.swing.JButton();
        comboFacultadCurso = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        btnAgregarProfesor = new javax.swing.JButton();
        btnModificarProfesor = new javax.swing.JButton();
        btnEliminarProfesor = new javax.swing.JButton();
        txtIdProfesor = new javax.swing.JTextField();
        txtNombreProfesor = new javax.swing.JTextField();
        txtEspecialidad = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnLimpiarProfesor = new javax.swing.JButton();
        txtUsableProfesor = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        comboFacultadProfe = new javax.swing.JComboBox<>();
        jLabel26 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        btnAgregarEstudiante = new javax.swing.JButton();
        btnModificarEstudiante = new javax.swing.JButton();
        btnEliminarEstudiante = new javax.swing.JButton();
        txtIdEstudiante = new javax.swing.JTextField();
        txtNombreEstudiante = new javax.swing.JTextField();
        txtCarrera = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnLimpiarEstudiante = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        txtUsableEstudiante = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        btnVerDetallesCurso = new javax.swing.JButton();
        btnVerEstudiantes = new javax.swing.JButton();
        btnVerClases = new javax.swing.JButton();
        btnVerEstadisticas = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaInfo = new javax.swing.JTextArea();
        btnVerProfesores = new javax.swing.JButton();
        jLabel33 = new javax.swing.JLabel();
        txtConsultar = new javax.swing.JTextField();
        jPanel14 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        btnAgregarFacultad = new javax.swing.JButton();
        btnModificarFacultad = new javax.swing.JButton();
        btnEliminarFacultad = new javax.swing.JButton();
        txtIdFacultad = new javax.swing.JTextField();
        txtNombreFacultad = new javax.swing.JTextField();
        txtNumeroProgramas = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        btnLimpiarFacultad = new javax.swing.JButton();
        txtUsableFacultad = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        btnAsignarProfesor = new javax.swing.JButton();
        btnAgregarClase = new javax.swing.JButton();
        btnInscribirEstudiante = new javax.swing.JButton();
        txtDiaClase = new javax.swing.JTextField();
        txtHorarioClase = new javax.swing.JTextField();
        txtAulaClase = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        comboCursos = new javax.swing.JComboBox<>();
        comboProfesores = new javax.swing.JComboBox<>();
        comboEstudiantes = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        btnAgregarSolicitante = new javax.swing.JButton();
        btnModificarSolicitante = new javax.swing.JButton();
        btnEliminarSolicitante = new javax.swing.JButton();
        txtIdSolicitante = new javax.swing.JTextField();
        txtNombreSolicitante = new javax.swing.JTextField();
        txtCarreraSolicitante = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        btnLimpiarSolicitante = new javax.swing.JButton();
        jLabel30 = new javax.swing.JLabel();
        txt_UsableSolicitante = new javax.swing.JTextField();
        jPanel21 = new javax.swing.JPanel();
        btnConvertir = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        txt_BusquedaSol = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaSolicitantes = new javax.swing.JTable();
        jLabel20 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBackground(new java.awt.Color(153, 0, 0));

        jPanel7.setBackground(new java.awt.Color(255, 255, 153));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Cursos"));

        btnAgregarCurso.setText("Agregar");
        btnAgregarCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarCursoActionPerformed(evt);
            }
        });

        btnModificarCurso.setText("Modificar");
        btnModificarCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarCursoActionPerformed(evt);
            }
        });

        btnEliminarCurso.setText("Eliminar");
        btnEliminarCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarCursoActionPerformed(evt);
            }
        });

        txtCodigoCurso.setEditable(false);

        jLabel1.setText("Codigo del curso:");

        jLabel2.setText("Nombre del curso:");

        jLabel3.setText("Creditos del curso:");

        jLabel4.setText("Cupo maximo:");

        jLabel18.setText("id usable:");

        btnLimpiarCurso.setText("Limpiar");
        btnLimpiarCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarCursoActionPerformed(evt);
            }
        });

        jLabel32.setText("Facultad:");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btnAgregarCurso)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnModificarCurso)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminarCurso)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiarCurso))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCreditosCurso)
                            .addComponent(txtNombreCurso)
                            .addComponent(txtCodigoCurso)
                            .addComponent(txtCupoMaximo, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtUsableCursos, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboFacultadCurso, 0, 170, Short.MAX_VALUE))))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigoCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(21, 21, 21)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCreditosCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCupoMaximo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboFacultadCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsableCursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarCurso)
                    .addComponent(btnModificarCurso)
                    .addComponent(btnEliminarCurso)
                    .addComponent(btnLimpiarCurso))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(192, 192, 192)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(193, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Gestion de cursos", jPanel2);

        jPanel8.setBackground(new java.awt.Color(255, 255, 153));

        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder("Profesores"));

        btnAgregarProfesor.setText("Guardar");
        btnAgregarProfesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarProfesorActionPerformed(evt);
            }
        });

        btnModificarProfesor.setText("Modificar");
        btnModificarProfesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarProfesorActionPerformed(evt);
            }
        });

        btnEliminarProfesor.setText("Eliminar");
        btnEliminarProfesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProfesorActionPerformed(evt);
            }
        });

        txtIdProfesor.setEditable(false);

        jLabel5.setText("Id del profesor:");

        jLabel6.setText("Nombre del profesor:");

        jLabel7.setText("Especialidad:");

        btnLimpiarProfesor.setText("Limpiar");
        btnLimpiarProfesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarProfesorActionPerformed(evt);
            }
        });

        jLabel19.setText("id Usable:");

        jLabel26.setText("Facultad:");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAgregarProfesor)
                        .addGap(12, 12, 12)
                        .addComponent(btnModificarProfesor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminarProfesor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLimpiarProfesor))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtUsableProfesor, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20))
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(32, 32, 32)
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(comboFacultadProfe, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtNombreProfesor, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE)
                                    .addComponent(txtIdProfesor)
                                    .addComponent(txtEspecialidad, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdProfesor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreProfesor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(21, 21, 21)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboFacultadProfe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsableProfesor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19))
                .addGap(18, 18, 18)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarProfesor)
                    .addComponent(btnModificarProfesor)
                    .addComponent(btnEliminarProfesor)
                    .addComponent(btnLimpiarProfesor))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(187, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestion de profesores", jPanel3);

        jPanel9.setBackground(new java.awt.Color(255, 255, 153));

        jPanel13.setBorder(javax.swing.BorderFactory.createTitledBorder("Estudiantes\n"));

        btnAgregarEstudiante.setText("Agregar");
        btnAgregarEstudiante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarEstudianteActionPerformed(evt);
            }
        });

        btnModificarEstudiante.setText("Modificar");
        btnModificarEstudiante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarEstudianteActionPerformed(evt);
            }
        });

        btnEliminarEstudiante.setText("Eliminar");
        btnEliminarEstudiante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEstudianteActionPerformed(evt);
            }
        });

        txtIdEstudiante.setEditable(false);

        jLabel8.setText("Id del estudiante:");

        jLabel9.setText("Nombre del estudiante:");

        jLabel10.setText("Carrera:");

        btnLimpiarEstudiante.setText("Limpiar");
        btnLimpiarEstudiante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarEstudianteActionPerformed(evt);
            }
        });

        jLabel21.setText("id usable: ");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel21))
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtNombreEstudiante, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                                    .addComponent(txtIdEstudiante, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCarrera)
                                    .addComponent(txtUsableEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))))
                        .addGap(27, 27, 27))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(btnAgregarEstudiante)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificarEstudiante)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminarEstudiante)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiarEstudiante)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdEstudiante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreEstudiante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(21, 21, 21)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(txtUsableEstudiante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarEstudiante)
                    .addComponent(btnModificarEstudiante)
                    .addComponent(btnEliminarEstudiante)
                    .addComponent(btnLimpiarEstudiante))
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(211, Short.MAX_VALUE)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(180, 180, 180))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestion de estudiantes", jPanel4);

        jPanel11.setBackground(new java.awt.Color(255, 255, 153));

        jPanel16.setBorder(javax.swing.BorderFactory.createTitledBorder("Consultas"));

        btnVerDetallesCurso.setText("Ver cursos");
        btnVerDetallesCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerDetallesCursoActionPerformed(evt);
            }
        });

        btnVerEstudiantes.setText("Ver estudiantes");
        btnVerEstudiantes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerEstudiantesActionPerformed(evt);
            }
        });

        btnVerClases.setText("Ver clases");
        btnVerClases.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerClasesActionPerformed(evt);
            }
        });

        btnVerEstadisticas.setText("Ver estadisticas");
        btnVerEstadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerEstadisticasActionPerformed(evt);
            }
        });

        txtAreaInfo.setColumns(20);
        txtAreaInfo.setRows(5);
        jScrollPane1.setViewportView(txtAreaInfo);

        btnVerProfesores.setText("Ver profesores");
        btnVerProfesores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerProfesoresActionPerformed(evt);
            }
        });

        jLabel33.setText("ID");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 712, Short.MAX_VALUE)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(btnVerDetallesCurso)
                        .addGap(18, 18, 18)
                        .addComponent(btnVerEstudiantes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnVerProfesores)
                        .addGap(18, 18, 18)
                        .addComponent(btnVerClases)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnVerEstadisticas)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVerDetallesCurso)
                    .addComponent(btnVerEstudiantes)
                    .addComponent(btnVerClases)
                    .addComponent(btnVerEstadisticas)
                    .addComponent(btnVerProfesores)
                    .addComponent(jLabel33)
                    .addComponent(txtConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Consultas", jPanel6);

        jPanel18.setBackground(new java.awt.Color(255, 255, 153));

        jPanel19.setBorder(javax.swing.BorderFactory.createTitledBorder("Facultad"));

        btnAgregarFacultad.setText("Agregar");
        btnAgregarFacultad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarFacultadActionPerformed(evt);
            }
        });

        btnModificarFacultad.setText("Modificar");
        btnModificarFacultad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarFacultadActionPerformed(evt);
            }
        });

        btnEliminarFacultad.setText("Eliminar");
        btnEliminarFacultad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarFacultadActionPerformed(evt);
            }
        });

        txtIdFacultad.setEditable(false);

        jLabel22.setText("Id de la facultad:");

        jLabel23.setText("Nombre de la facultad:");

        jLabel24.setText("Numero de programas:");

        btnLimpiarFacultad.setText("Limpiar");
        btnLimpiarFacultad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarFacultadActionPerformed(evt);
            }
        });

        jLabel25.setText("id Usable:");

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAgregarFacultad)
                        .addGap(12, 12, 12)
                        .addComponent(btnModificarFacultad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminarFacultad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                        .addComponent(btnLimpiarFacultad))
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel22)
                            .addComponent(jLabel23)
                            .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(32, 32, 32)
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtNombreFacultad, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE)
                                .addComponent(txtIdFacultad, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNumeroProgramas))
                            .addComponent(txtUsableFacultad, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdFacultad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22))
                .addGap(18, 18, 18)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreFacultad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addGap(21, 21, 21)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumeroProgramas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24))
                .addGap(18, 18, 18)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsableFacultad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25))
                .addGap(34, 34, 34)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarFacultad)
                    .addComponent(btnModificarFacultad)
                    .addComponent(btnEliminarFacultad)
                    .addComponent(btnLimpiarFacultad))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(187, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Facultad", jPanel14);

        jPanel10.setBackground(new java.awt.Color(255, 255, 153));

        jPanel15.setBorder(javax.swing.BorderFactory.createTitledBorder("Configuracion de clase"));

        btnAsignarProfesor.setText("Asignar profesor");
        btnAsignarProfesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarProfesorActionPerformed(evt);
            }
        });

        btnAgregarClase.setText("Agregar a clase");
        btnAgregarClase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarClaseActionPerformed(evt);
            }
        });

        btnInscribirEstudiante.setText("Inscribir estudiante");
        btnInscribirEstudiante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInscribirEstudianteActionPerformed(evt);
            }
        });

        txtAulaClase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAulaClaseActionPerformed(evt);
            }
        });

        jLabel11.setText("Dia de clase:");

        jLabel12.setText("Horario de clase:");

        jLabel13.setText("Aula de la clase:");

        jLabel15.setText("Cursos para asignar:");

        jLabel16.setText("Profesores para asignar:");

        jLabel17.setText("Estudiantes para asignar:");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13))
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDiaClase, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHorarioClase, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtAulaClase, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel15)
                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(7, 7, 7)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(comboCursos, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(comboProfesores, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(comboEstudiantes, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(141, 141, 141)
                .addComponent(btnAsignarProfesor)
                .addGap(18, 18, 18)
                .addComponent(btnAgregarClase)
                .addGap(18, 18, 18)
                .addComponent(btnInscribirEstudiante)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDiaClase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHorarioClase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtAulaClase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13)))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboCursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboProfesores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboEstudiantes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17))))
                .addGap(63, 63, 63)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAsignarProfesor)
                    .addComponent(btnAgregarClase)
                    .addComponent(btnInscribirEstudiante))
                .addContainerGap(97, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(55, Short.MAX_VALUE)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        jTabbedPane1.addTab("Gestor de clases", jPanel10);

        jPanel17.setBackground(new java.awt.Color(255, 255, 153));

        jPanel20.setBorder(javax.swing.BorderFactory.createTitledBorder("Inscripciones"));

        btnAgregarSolicitante.setText("Agregar");
        btnAgregarSolicitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarSolicitanteActionPerformed(evt);
            }
        });

        btnModificarSolicitante.setText("Modificar");
        btnModificarSolicitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarSolicitanteActionPerformed(evt);
            }
        });

        btnEliminarSolicitante.setText("Eliminar");
        btnEliminarSolicitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarSolicitanteActionPerformed(evt);
            }
        });

        txtIdSolicitante.setEditable(false);

        jLabel27.setText("Id del solicitante:");

        jLabel28.setText("Nombre del solicitante:");

        jLabel29.setText("Carrera:");

        btnLimpiarSolicitante.setText("Limpiar");
        btnLimpiarSolicitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarSolicitanteActionPerformed(evt);
            }
        });

        jLabel30.setText("id usable: ");

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel27)
                            .addComponent(jLabel28)
                            .addComponent(jLabel29)
                            .addComponent(jLabel30))
                        .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtNombreSolicitante, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                                    .addComponent(txtIdSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel20Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCarreraSolicitante)
                                    .addComponent(txt_UsableSolicitante, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))))
                        .addGap(27, 27, 27))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addComponent(btnAgregarSolicitante)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificarSolicitante)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminarSolicitante)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiarSolicitante)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27))
                .addGap(18, 18, 18)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28))
                .addGap(21, 21, 21)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCarreraSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30)
                    .addComponent(txt_UsableSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarSolicitante)
                    .addComponent(btnModificarSolicitante)
                    .addComponent(btnEliminarSolicitante)
                    .addComponent(btnLimpiarSolicitante))
                .addGap(28, 28, 28))
        );

        jPanel21.setBorder(javax.swing.BorderFactory.createTitledBorder("Admisiones"));

        btnConvertir.setText("Agregar Solicitante");
        btnConvertir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConvertirActionPerformed(evt);
            }
        });

        jLabel31.setText("id busqueda solicitante:");

        tablaSolicitantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(tablaSolicitantes);

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(btnConvertir))
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txt_BusquedaSol, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(76, Short.MAX_VALUE))
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(txt_BusquedaSol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnConvertir)
                .addGap(29, 29, 29)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Inscripciones", jPanel17);

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/PNG/sdlg mejorado+.jpg"))); // NOI18N
        jLabel20.setText("jLabel20");

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/PNG/cooltext495081241289106.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 787, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(jPanel1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInscribirEstudianteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInscribirEstudianteActionPerformed
        Curso curso = (Curso) comboCursos.getSelectedItem();
        Estudiante estudiante = (Estudiante) comboEstudiantes.getSelectedItem();

        if (curso != null && estudiante != null) {
            curso.inscribirEstudiante(estudiante);
            JOptionPane.showMessageDialog(this, "Estudiante inscrito en el curso");
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona curso y estudiante");
        }
        cargarCombos();
    }//GEN-LAST:event_btnInscribirEstudianteActionPerformed

    private void btnAgregarClaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarClaseActionPerformed
        Curso curso = (Curso) comboCursos.getSelectedItem();
        String dia = txtDiaClase.getText();
        String horario = txtHorarioClase.getText();
        String aula = txtAulaClase.getText();

        if (curso != null) {
            curso.agregarClase(dia, horario, aula);
            JOptionPane.showMessageDialog(this, "Clase agregada al curso");
            limpiarCamposClase();
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un curso");
        }
        cargarCombos();
    }//GEN-LAST:event_btnAgregarClaseActionPerformed

    private void btnAsignarProfesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarProfesorActionPerformed
        Curso curso = (Curso) comboCursos.getSelectedItem();
        Profesor profesor = (Profesor) comboProfesores.getSelectedItem();

        if (curso != null && profesor != null) {
            curso.asignarProfesor(profesor);
            JOptionPane.showMessageDialog(this, "Profesor asignado al curso");
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona curso y profesor");
        }
        cargarCombos();
    }//GEN-LAST:event_btnAsignarProfesorActionPerformed

    private void btnVerEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerEstadisticasActionPerformed
        String stats = universidad.getEstadisticas();
        txtAreaInfo.setText(stats);
    }//GEN-LAST:event_btnVerEstadisticasActionPerformed

    private void btnVerClasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerClasesActionPerformed
        Curso curso = (Curso) comboCursos.getSelectedItem();

        if (curso != null) {
            String info = "Clases de " + curso.getNombre() + ":\n\n";
            for (Clase c : curso.getClases()) {
                info += c.getInfo() + "\n";
            }
            txtAreaInfo.setText(info);
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un curso");
        }
    }//GEN-LAST:event_btnVerClasesActionPerformed

    private void btnVerEstudiantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerEstudiantesActionPerformed
        try {

            String idTexto = txtConsultar.getText().trim();

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un ID de estudiante");
                return;
            }

            int idBuscado = Integer.parseInt(idTexto);

            Estudiante estudianteEncontrado = universidad.buscarEstudiante(idBuscado);

            if (estudianteEncontrado != null) {
                String info = estudianteEncontrado.getInfo();
                txtAreaInfo.setText(info);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró un estudiante con el ID: " + idBuscado);
                txtAreaInfo.setText("");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido");
        }

        cargarCombos();
    }//GEN-LAST:event_btnVerEstudiantesActionPerformed

    private void btnVerDetallesCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDetallesCursoActionPerformed
        try {
            // Obtener el código del txtConsultar
            String codigoTexto = txtConsultar.getText().trim();

            if (codigoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un código de curso");
                return;
            }

            // Convertir el texto a número
            int codigoBuscado = Integer.parseInt(codigoTexto);

            // Buscar el curso por código usando el método de Universidad
            Curso cursoEncontrado = universidad.buscarCurso(codigoBuscado);

            if (cursoEncontrado != null) {
                String info = cursoEncontrado.getInfoCompleta();
                txtAreaInfo.setText(info);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró un curso con el código: " + codigoBuscado);
                txtAreaInfo.setText(""); // Limpiar el área de texto
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El código debe ser un número válido");
        }

        cargarCombos();
    }//GEN-LAST:event_btnVerDetallesCursoActionPerformed

    private void btnEliminarEstudianteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEstudianteActionPerformed
        int id = Integer.parseInt(txtUsableEstudiante.getText());
        Estudiante estudiante = universidad.buscarEstudiante(id);

        if (estudiante != null) {
            universidad.eliminarEstudiante(id);
            JOptionPane.showMessageDialog(this, "Estudiante eliminado correctamente.");
            limpiarCamposEstudiante();
            cargarCombos();
        } else {
            JOptionPane.showMessageDialog(this, "Estudiante no encontrado con ID: " + id);
        }
    }//GEN-LAST:event_btnEliminarEstudianteActionPerformed

    private void btnModificarEstudianteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarEstudianteActionPerformed
        int id = Integer.parseInt(txtUsableEstudiante.getText());
        Estudiante estudiante = universidad.buscarEstudiante(id);

        if (estudiante == null) {
            // crear nuevo 
            estudiante = new Estudiante(
                    id,
                    txtNombreEstudiante.getText(),
                    txtCarrera.getText()
            );
            universidad.agregarEstudiante(estudiante);
            JOptionPane.showMessageDialog(this, "Nuevo estudiante creado con ID: " + id);
        } else {
            // modificar existente
            estudiante.setNombre(txtNombreEstudiante.getText());
            estudiante.setCarrera(txtCarrera.getText());
            JOptionPane.showMessageDialog(this, "Estudiante modificado.");
        }

        txtIdEstudiante.setText(String.valueOf(id)); // sincronizar vista
        cargarCombos();
    }//GEN-LAST:event_btnModificarEstudianteActionPerformed
    private void configurarTablaSolicitantes() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Carrera");
        tablaSolicitantes.setModel(modelo);
    }

    private void agregarSolicitanteATabla(Estudiante estudiante) {
        DefaultTableModel modelo = (DefaultTableModel) tablaSolicitantes.getModel();
        Object[] fila = {
            estudiante.getId(),
            estudiante.getNombre(),
            estudiante.getCarrera()
        };
        modelo.addRow(fila);
    }
    private void btnAgregarEstudianteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEstudianteActionPerformed

        int nuevoId = universidad.obtenerProximoIdEstudiante();
        String nombre = txtNombreEstudiante.getText();
        String carrera = txtCarrera.getText();
        if (nombre.isEmpty() || carrera.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y carrera son obligatorios.");
            return;
        }

        Estudiante nuevo = new Estudiante(nuevoId, nombre, carrera);
        universidad.agregarEstudiante(nuevo);

        txtUsableEstudiante.setText(String.valueOf(nuevoId));
        txtIdEstudiante.setText(String.valueOf(nuevoId));

        JOptionPane.showMessageDialog(this, "Estudiante agregado con ID: " + nuevoId);
        cargarCombos();
    }//GEN-LAST:event_btnAgregarEstudianteActionPerformed

    private void btnEliminarProfesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarProfesorActionPerformed
        int id = Integer.parseInt(txtUsableProfesor.getText());
        Profesor profesor = universidad.buscarProfesor(id);

        if (profesor == null) {
            JOptionPane.showMessageDialog(this, "Profesor no encontrado con ID: " + id);
            return;
        }

        // primero quitar de su facultad si la tiene
        Facultad facultad = profesor.getFacultad();
        if (facultad != null) {
            facultad.removerProfesor(profesor);
        }

        // luego eliminar de la universidad
        universidad.eliminarProfesor(id);

        JOptionPane.showMessageDialog(this, "Profesor eliminado correctamente.");
        limpiarCamposProfesor();
        cargarCombos();
    }//GEN-LAST:event_btnEliminarProfesorActionPerformed

    private void btnModificarProfesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarProfesorActionPerformed
        int id = Integer.parseInt(txtUsableProfesor.getText());
        Profesor profesor = universidad.buscarProfesor(id);

        if (profesor == null) {
            JOptionPane.showMessageDialog(this, "No se puede modificar: profesor con ID " + id + " no existe.");
            return;
        }

        String nombre = txtNombreProfesor.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        Facultad nuevaFacultad = (Facultad) comboFacultadProfe.getSelectedItem();

        if (nombre.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y especialidad son obligatorios.");
            return;
        }

        // quitar de la facultad actual si cambia
        Facultad facultadActual = profesor.getFacultad();
        if (facultadActual != null && facultadActual != nuevaFacultad) {
            facultadActual.removerProfesor(profesor);
        }

        // asignar a la nueva facultad 
        if (nuevaFacultad != null && facultadActual != nuevaFacultad) {
            nuevaFacultad.asignarProfesor(profesor);
        }

        // actualizar datos del profesor
        profesor.setNombre(nombre);
        profesor.setEspecialidad(especialidad);

        JOptionPane.showMessageDialog(this, "Profesor modificado correctamente.");
        cargarCombos();
    }//GEN-LAST:event_btnModificarProfesorActionPerformed

    private void btnAgregarProfesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarProfesorActionPerformed
        int nuevoId = universidad.obtenerProximoIdProfesor();
        String nombre = txtNombreProfesor.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        Facultad facultadSeleccionada = (Facultad) comboFacultadProfe.getSelectedItem();

        if (nombre.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y especialidad son obligatorios.");
            return;
        }

        Profesor nuevoProfesor = new Profesor(nuevoId, nombre, especialidad);

        // asignar a facultad usando el metodo de Facultad 
        if (facultadSeleccionada != null) {
            facultadSeleccionada.asignarProfesor(nuevoProfesor);
        }

        universidad.agregarProfesor(nuevoProfesor);

        txtUsableProfesor.setText(String.valueOf(nuevoId));
        txtIdProfesor.setText(String.valueOf(nuevoId));
        JOptionPane.showMessageDialog(this, "Profesor agregado con ID: " + nuevoId);
        cargarCombos();
    }//GEN-LAST:event_btnAgregarProfesorActionPerformed

    private void btnEliminarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarCursoActionPerformed
        int id = Integer.parseInt(txtUsableCursos.getText());
        Curso curso = universidad.buscarCurso(id);

        if (curso == null) {
            JOptionPane.showMessageDialog(this, "Curso no encontrado con ID: " + id);
            return;
        }

        //  quitar de su facultad (si la tiene)
        Facultad facultad = curso.getFacultad();
        if (facultad != null) {
            facultad.removerCurso(curso);
        }

        // eliminar de la universidad
        universidad.eliminarCurso(id);

        JOptionPane.showMessageDialog(this, "Curso eliminado correctamente.");
        limpiarCamposCurso();
        cargarCombos();
    }//GEN-LAST:event_btnEliminarCursoActionPerformed

    private void btnModificarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarCursoActionPerformed

        int id = Integer.parseInt(txtUsableCursos.getText());
        Curso curso = universidad.buscarCurso(id);

        if (curso == null) {
            JOptionPane.showMessageDialog(this, "No se puede modificar: curso con ID " + id + " no existe.");
            return; // no creamos uno nuevo aquí
        }

        String nombre = txtNombreCurso.getText().trim();
        int creditos = Integer.parseInt(txtCreditosCurso.getText().trim());
        int cupo = Integer.parseInt(txtCupoMaximo.getText().trim());
        Facultad nuevaFacultad = (Facultad) comboFacultadCurso.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre del curso es obligatorio.");
            return;
        }

        // quitar de la facultad actual si cambia
        Facultad facultadActual = curso.getFacultad();
        if (facultadActual != null && facultadActual != nuevaFacultad) {
            facultadActual.removerCurso(curso);
        }

        //  asignar a la nueva facultad
        if (nuevaFacultad != null && facultadActual != nuevaFacultad) {
            nuevaFacultad.asignarCurso(curso);
        }

        // actualizar datos
        curso.setNombre(nombre);
        curso.setCreditos(creditos);
        curso.setCupoMaximo(cupo);

        JOptionPane.showMessageDialog(this, "Curso modificado correctamente.");
        cargarCombos();
    }//GEN-LAST:event_btnModificarCursoActionPerformed

    private void btnAgregarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarCursoActionPerformed

        int nuevoId = universidad.obtenerProximoIdCurso();
        String nombre = txtNombreCurso.getText().trim();
        int creditos = Integer.parseInt(txtCreditosCurso.getText().trim());
        int cupo = Integer.parseInt(txtCupoMaximo.getText().trim());
        Facultad facultadSeleccionada = (Facultad) comboFacultadCurso.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre del curso es obligatorio.");
            return;
        }

        Curso nuevoCurso = new Curso(nuevoId, nombre, creditos, cupo);

        // asignar a facultad usando el metodo de Facultad
        if (facultadSeleccionada != null) {
            facultadSeleccionada.asignarCurso(nuevoCurso);
        }

        universidad.agregarCurso(nuevoCurso);

        txtCodigoCurso.setText(String.valueOf(nuevoId));
        txtUsableCursos.setText(String.valueOf(nuevoId)); // para poder modificar o eliminar despues
        JOptionPane.showMessageDialog(this, "Curso agregado con ID: " + nuevoId);
        cargarCombos();

    }//GEN-LAST:event_btnAgregarCursoActionPerformed

    private void txtAulaClaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAulaClaseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAulaClaseActionPerformed

    private void btnLimpiarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCursoActionPerformed
        limpiarCamposCurso();
    }//GEN-LAST:event_btnLimpiarCursoActionPerformed

    private void btnLimpiarProfesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarProfesorActionPerformed
        limpiarCamposProfesor();
    }//GEN-LAST:event_btnLimpiarProfesorActionPerformed

    private void btnLimpiarEstudianteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarEstudianteActionPerformed
        limpiarCamposEstudiante();
    }//GEN-LAST:event_btnLimpiarEstudianteActionPerformed

    private void btnVerProfesoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerProfesoresActionPerformed
        try {
            String idTexto = txtConsultar.getText().trim();

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un ID de profesor");
                return;
            }

            int idBuscado = Integer.parseInt(idTexto);
            Profesor profesor = universidad.buscarProfesor(idBuscado);

            if (profesor != null) {
                txtAreaInfo.setText(profesor.getInfo());
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró un profesor con el ID: " + idBuscado);
                txtAreaInfo.setText("");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido");
        }
    }//GEN-LAST:event_btnVerProfesoresActionPerformed

    private void btnAgregarFacultadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarFacultadActionPerformed
        int nuevoId = universidad.obtenerProximoIdFacultad();
        String nombre = txtNombreFacultad.getText();
        int numeroProgramas = Integer.parseInt(txtNumeroProgramas.getText());
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre es obligatorios.");
            return;
        }
        Facultad nuevaFacultad = new Facultad(nuevoId, nombre, numeroProgramas);
        universidad.agregarFacultad(nuevaFacultad);

        txtUsableFacultad.setText(String.valueOf(nuevoId));
        txtIdFacultad.setText(String.valueOf(nuevoId));

        JOptionPane.showMessageDialog(this, "Facultad agregada con ID: " + nuevoId);
        cargarCombos();
    }//GEN-LAST:event_btnAgregarFacultadActionPerformed

    private void btnModificarFacultadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarFacultadActionPerformed
        int id = Integer.parseInt(txtUsableFacultad.getText());
        Facultad facultad = universidad.buscarFacultad(id);

        if (facultad == null) {
            
            String nombre = txtNombreFacultad.getText();
            int numeroProgramas = Integer.parseInt(txtNumeroProgramas.getText());
            facultad = new Facultad(id, nombre, numeroProgramas);
            universidad.agregarFacultad(facultad);
            JOptionPane.showMessageDialog(this, "Nueva facultad creada con ID: " + id);
        } else {
            
            facultad.setNombre_facultad(txtNombreFacultad.getText());
            facultad.setNumero_programas(Integer.parseInt(txtNumeroProgramas.getText()));
            JOptionPane.showMessageDialog(this, "Facultad modificada.");
        }

        txtIdFacultad.setText(String.valueOf(id));
        cargarCombos();
    }//GEN-LAST:event_btnModificarFacultadActionPerformed

    private void btnEliminarFacultadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarFacultadActionPerformed
        int id = Integer.parseInt(txtUsableFacultad.getText());
        Facultad facultad = universidad.buscarFacultad(id);

        if (facultad != null) {
            universidad.eliminarFacultad(id);
            JOptionPane.showMessageDialog(this, "Facultad eliminada correctamente.");
            limpiarCamposFacultad();
            cargarCombos();
        } else {
            JOptionPane.showMessageDialog(this, "Facultad no encontrada con ID: " + id);
        }
    }//GEN-LAST:event_btnEliminarFacultadActionPerformed

    private void btnLimpiarFacultadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarFacultadActionPerformed
        limpiarCamposFacultad();
    }//GEN-LAST:event_btnLimpiarFacultadActionPerformed

    private void btnAgregarSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarSolicitanteActionPerformed
        int nuevoId = universidad.obtenerProximoIdAdmitido();
        String nombre = txtNombreSolicitante.getText().trim();
        String carrera = txtCarreraSolicitante.getText().trim();

        if (nombre.isEmpty() || carrera.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.");
            return;
        }

        Estudiante nuevoAdmitido = new Estudiante(nuevoId, nombre, carrera);
        universidad.agregarAdmitido(nuevoAdmitido);

        recargarTablaSolicitantes();

        JOptionPane.showMessageDialog(this, "Solicitante admitido con ID: " + nuevoId);
        limpiarCamposSolicitante();
    }//GEN-LAST:event_btnAgregarSolicitanteActionPerformed


    private void btnModificarSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarSolicitanteActionPerformed
        String idTexto = txt_UsableSolicitante.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un solicitante de la tabla.");
            return;
        }
        int id = Integer.parseInt(txt_UsableSolicitante.getText());
        Estudiante admitido = universidad.buscarAdmitido(id);

        if (admitido == null) {
            // crear nuevo admitido con id
            String nombre = txtNombreSolicitante.getText();
            String carrera = txtCarreraSolicitante.getText();
            admitido = new Estudiante(id, nombre, carrera);
            universidad.agregarAdmitido(admitido);
            JOptionPane.showMessageDialog(this, "Nuevo solicitante admitido con ID: " + id);
        } else {
            // modificar existente
            admitido.setNombre(txtNombreSolicitante.getText());
            admitido.setCarrera(txtCarreraSolicitante.getText());
            JOptionPane.showMessageDialog(this, "Solicitante modificado.");
        }

        recargarTablaSolicitantes(); //  actualiza toda la tabla
        txtIdSolicitante.setText(String.valueOf(id));
        cargarCombos();
        limpiarCamposSolicitante();
    }//GEN-LAST:event_btnModificarSolicitanteActionPerformed

    private void btnEliminarSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarSolicitanteActionPerformed
        String idTexto = txt_BusquedaSol.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID en el campo de búsqueda.");
            return;
        }

        int id = Integer.parseInt(idTexto);
        Estudiante admitido = universidad.buscarAdmitido(id);

        if (admitido != null) {
            universidad.eliminarAdmitido(id);
            JOptionPane.showMessageDialog(this, "Solicitante eliminado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, "Solicitante no encontrado con ID: " + id);
        }

        recargarTablaSolicitantes();
        limpiarCamposSolicitante();
        cargarCombos();
    }//GEN-LAST:event_btnEliminarSolicitanteActionPerformed
    private void recargarTablaSolicitantes() {
        DefaultTableModel modelo = (DefaultTableModel) tablaSolicitantes.getModel();
        modelo.setRowCount(0); // limpia la tabla

        for (Estudiante e : universidad.getAdmitidos()) {
            modelo.addRow(new Object[]{
                e.getId(),
                e.getNombre(),
                e.getCarrera()
            });
        }
    }
    private void btnLimpiarSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarSolicitanteActionPerformed
        limpiarCamposSolicitante();
    }//GEN-LAST:event_btnLimpiarSolicitanteActionPerformed

    private void btnConvertirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConvertirActionPerformed
        String idTexto = txt_BusquedaSol.getText().trim();

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un ID de solicitante en el campo de búsqueda.");
            return;
        }

        int id = Integer.parseInt(idTexto);
        Estudiante admitido = universidad.buscarAdmitido(id);

        if (admitido == null) {
            JOptionPane.showMessageDialog(this, "No se encontró un solicitante admitido con ID: " + id);
            return;
        }

        universidad.convertirAdmitidoAEstudiante(id);
        JOptionPane.showMessageDialog(this, " Solicitante ID " + id + " convertido exitosamente a estudiante.");

        recargarTablaSolicitantes(); // actualiza la tabla 
        txt_BusquedaSol.setText(""); // limpia el campo de busqueda

        cargarCombos();
    }//GEN-LAST:event_btnConvertirActionPerformed
    private void limpiarCamposSolicitante() {
        txt_UsableSolicitante.setText("");
        txtIdSolicitante.setText("");
        txtNombreSolicitante.setText("");
        txtCarreraSolicitante.setText("");
    }

    private void limpiarCamposCurso() {
        txtCodigoCurso.setText("");
        txtNombreCurso.setText("");
        txtCreditosCurso.setText("");
        txtCupoMaximo.setText("");
        txtUsableCursos.setText("");
        comboFacultadCurso.setSelectedIndex(-1);

    }

    private void limpiarCamposProfesor() {
        txtIdProfesor.setText("");
        txtNombreProfesor.setText("");
        txtEspecialidad.setText("");
        txtUsableProfesor.setText("");
        comboFacultadProfe.setSelectedIndex(-1);
    }

    private void limpiarCamposEstudiante() {
        txtIdEstudiante.setText("");
        txtNombreEstudiante.setText("");
        txtCarrera.setText("");
    }

    private void limpiarCamposClase() {
        txtDiaClase.setText("");
        txtHorarioClase.setText("");
        txtAulaClase.setText("");
    }

    private void limpiarTablaSolicitantes() {
        DefaultTableModel modelo = (DefaultTableModel) tablaSolicitantes.getModel();
        modelo.setRowCount(0); // elimina todas las filas
    }

    private void limpiarCamposFacultad() {
        txtUsableFacultad.setText("");
        txtIdFacultad.setText("");
        txtNombreFacultad.setText("");
        txtNumeroProgramas.setText("");
    }

    private void cargarCombos() { //limpia los combos
        comboCursos.removeAllItems();
        comboProfesores.removeAllItems();
        comboEstudiantes.removeAllItems();
        comboFacultadProfe.removeAllItems();
        comboFacultadCurso.removeAllItems();

        for (Curso c : universidad.getCursos()) {
            comboCursos.addItem(c);
        }

        for (Profesor p : universidad.getProfesores()) {
            comboProfesores.addItem(p);
        }

        for (Estudiante e : universidad.getEstudiantes()) {
            comboEstudiantes.addItem(e);
        }
        for (Facultad f : universidad.getFacultades()) {
            comboFacultadProfe.addItem(f);
            comboFacultadCurso.addItem(f);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Vista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarClase;
    private javax.swing.JButton btnAgregarCurso;
    private javax.swing.JButton btnAgregarEstudiante;
    private javax.swing.JButton btnAgregarFacultad;
    private javax.swing.JButton btnAgregarProfesor;
    private javax.swing.JButton btnAgregarSolicitante;
    private javax.swing.JButton btnAsignarProfesor;
    private javax.swing.JButton btnConvertir;
    private javax.swing.JButton btnEliminarCurso;
    private javax.swing.JButton btnEliminarEstudiante;
    private javax.swing.JButton btnEliminarFacultad;
    private javax.swing.JButton btnEliminarProfesor;
    private javax.swing.JButton btnEliminarSolicitante;
    private javax.swing.JButton btnInscribirEstudiante;
    private javax.swing.JButton btnLimpiarCurso;
    private javax.swing.JButton btnLimpiarEstudiante;
    private javax.swing.JButton btnLimpiarFacultad;
    private javax.swing.JButton btnLimpiarProfesor;
    private javax.swing.JButton btnLimpiarSolicitante;
    private javax.swing.JButton btnModificarCurso;
    private javax.swing.JButton btnModificarEstudiante;
    private javax.swing.JButton btnModificarFacultad;
    private javax.swing.JButton btnModificarProfesor;
    private javax.swing.JButton btnModificarSolicitante;
    private javax.swing.JButton btnVerClases;
    private javax.swing.JButton btnVerDetallesCurso;
    private javax.swing.JButton btnVerEstadisticas;
    private javax.swing.JButton btnVerEstudiantes;
    private javax.swing.JButton btnVerProfesores;
    private javax.swing.JComboBox<Curso> comboCursos;
    private javax.swing.JComboBox<Estudiante> comboEstudiantes;
    private javax.swing.JComboBox<Facultad> comboFacultadCurso;
    private javax.swing.JComboBox<Facultad> comboFacultadProfe;
    private javax.swing.JComboBox<Profesor> comboProfesores;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tablaSolicitantes;
    private javax.swing.JTextArea txtAreaInfo;
    private javax.swing.JTextField txtAulaClase;
    private javax.swing.JTextField txtCarrera;
    private javax.swing.JTextField txtCarreraSolicitante;
    private javax.swing.JTextField txtCodigoCurso;
    private javax.swing.JTextField txtConsultar;
    private javax.swing.JTextField txtCreditosCurso;
    private javax.swing.JTextField txtCupoMaximo;
    private javax.swing.JTextField txtDiaClase;
    private javax.swing.JTextField txtEspecialidad;
    private javax.swing.JTextField txtHorarioClase;
    private javax.swing.JTextField txtIdEstudiante;
    private javax.swing.JTextField txtIdFacultad;
    private javax.swing.JTextField txtIdProfesor;
    private javax.swing.JTextField txtIdSolicitante;
    private javax.swing.JTextField txtNombreCurso;
    private javax.swing.JTextField txtNombreEstudiante;
    private javax.swing.JTextField txtNombreFacultad;
    private javax.swing.JTextField txtNombreProfesor;
    private javax.swing.JTextField txtNombreSolicitante;
    private javax.swing.JTextField txtNumeroProgramas;
    private javax.swing.JTextField txtUsableCursos;
    private javax.swing.JTextField txtUsableEstudiante;
    private javax.swing.JTextField txtUsableFacultad;
    private javax.swing.JTextField txtUsableProfesor;
    private javax.swing.JTextField txt_BusquedaSol;
    private javax.swing.JTextField txt_UsableSolicitante;
    // End of variables declaration//GEN-END:variables
}
