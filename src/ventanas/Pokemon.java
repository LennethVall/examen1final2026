package ventanas;

import java.awt.EventQueue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import clases.LigaCombateException;
import clases.PreguntaSeguridad;
import clases.RespuestaSeguridad;
import clases.Usuario;
import conection.ConnectionDB;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;



public class Pokemon extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private JTextField textName;
    private JPasswordField passwordField;
    private JTextField textPregunta;
    private JTextField textRespuesta;

    private JButton btnAceptar;

    private PreguntaSeguridad preguntaActual;
    private int intentos = 0;
    private int idUsuarioActual = -1;

 
    public Pokemon() {
        setTitle("Pokemon");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setBounds(48, 25, 100, 14);
        contentPane.add(lblUsuario);

        textName = new JTextField();
        textName.setBounds(176, 25, 185, 20);
        contentPane.add(textName);

        JLabel lblPass = new JLabel("Contraseña");
        lblPass.setBounds(48, 75, 100, 14);
        contentPane.add(lblPass);

        passwordField = new JPasswordField();
        passwordField.setBounds(176, 75, 185, 20);
        contentPane.add(passwordField);

        JLabel lblPregunta = new JLabel("Pregunta");
        lblPregunta.setBounds(48, 125, 100, 14);
        contentPane.add(lblPregunta);

        textPregunta = new JTextField();
        textPregunta.setBounds(176, 125, 185, 20);
        textPregunta.setEditable(false);
        contentPane.add(textPregunta);

        JLabel lblRespuesta = new JLabel("Respuesta");
        lblRespuesta.setBounds(48, 175, 100, 14);
        contentPane.add(lblRespuesta);

        textRespuesta = new JTextField();
        textRespuesta.setBounds(176, 175, 185, 20);
        contentPane.add(textRespuesta);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(300, 220, 100, 25);
        btnAceptar.addActionListener(this);
        contentPane.add(btnAceptar);
    }

        private void cargarPregunta() {
            preguntaActual = ConnectionDB.obtenerPreguntaAleatoria(idUsuarioActual);
            if (preguntaActual != null) {
                textPregunta.setText(preguntaActual.getPregunta());
            }
        }

        private void fallo(String mensaje) {
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);

            intentos++;

            if (intentos >= 3) {
                JOptionPane.showMessageDialog(this, "Has agotado los 3 intentos.");
                System.exit(0);
            }

            textName.setText("");
            passwordField.setText("");
            textRespuesta.setText("");
            textPregunta.setText("");

            idUsuarioActual = -1;
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            String user = textName.getText().trim();
            String pass = new String(passwordField.getPassword()).trim();
            String resp = textRespuesta.getText().trim();

            // 1. Si aún no se ha validado usuario → validar usuario
            if (idUsuarioActual == -1) {

                if (!ConnectionDB.validarUsuario(user, pass)) {
                    fallo("Usuario o contraseña incorrectos.");
                    return;
                }

                idUsuarioActual = ConnectionDB.obtenerIdUsuario(user);
                cargarPregunta();
                return;
            }

            // 2. Validar respuesta
            if (!ConnectionDB.validarRespuesta(idUsuarioActual, preguntaActual.getIdPregunta(), resp)) {
                fallo("La respuesta de seguridad no es correcta.");
                return;
            }

            // 3. Si todo OK → mostrar menú
            JOptionPane.showMessageDialog(this, "Acceso concedido.");
            try {
                MenuConsola.mostrarMenu();
            } catch (SQLException | LigaCombateException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error en el menú: " + ex.getMessage());
            }
            dispose();

        }

        public static void main(String[] args) {
            EventQueue.invokeLater(() -> {
                Pokemon frame = new Pokemon();
                frame.setVisible(true);
            });
        }
    }