/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculator;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import calculator.Calculator_1;
public class CalculadoraFrame extends JFrame implements ActionListener {

    private JTextArea txtValor1;
    Calculator_1 calc = new Calculator_1();
    private JTextArea txtValor2;
    private JLabel lblResultado;
    private JButton btnSuma;
    private JButton btnResta;
    private JButton btnMultiplicacion;
    private JButton btnDivision;
    private JButton btnReset;

    public CalculadoraFrame() {
        setTitle("Calculadora Swing");
        setSize(380, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblValor1 = new JLabel("Valor 1:");
        lblValor1.setBounds(30, 30, 80, 25);
        add(lblValor1);

        txtValor1 = new JTextArea();
        txtValor1.setBounds(110, 30, 220, 30);
        txtValor1.setFont(new Font("Arial", Font.PLAIN, 14));
        add(txtValor1);

        JLabel lblValor2 = new JLabel("Valor 2:");
        lblValor2.setBounds(30, 80, 80, 25);
        add(lblValor2);

        txtValor2 = new JTextArea();
        txtValor2.setBounds(110, 80, 220, 30);
        txtValor2.setFont(new Font("Arial", Font.PLAIN, 14));
        add(txtValor2);

        btnSuma = new JButton("+");
        btnSuma.setBounds(30, 140, 65, 40);
        btnSuma.setFont(new Font("Arial", Font.BOLD, 18));
        btnSuma.addActionListener(this);
        add(btnSuma);

        btnResta = new JButton("-");
        btnResta.setBounds(105, 140, 65, 40);
        btnResta.setFont(new Font("Arial", Font.BOLD, 18));
        btnResta.addActionListener(this);
        add(btnResta);

        btnMultiplicacion = new JButton("*");
        btnMultiplicacion.setBounds(180, 140, 65, 40);
        btnMultiplicacion.setFont(new Font("Arial", Font.BOLD, 18));
        btnMultiplicacion.addActionListener(this);
        add(btnMultiplicacion);

        btnDivision = new JButton("/");
        btnDivision.setBounds(255, 140, 65, 40);
        btnDivision.setFont(new Font("Arial", Font.BOLD, 18));
        btnDivision.addActionListener(this);
        add(btnDivision);

        btnReset = new JButton("Reset");
        btnReset.setBounds(30, 195, 290, 35);
        btnReset.setFont(new Font("Arial", Font.BOLD, 14));
        btnReset.addActionListener(this);
        add(btnReset);

        lblResultado = new JLabel("Resultado: ", SwingConstants.CENTER);
        lblResultado.setBounds(30, 260, 290, 40);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblResultado);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnReset) {
            txtValor1.setText("");
            txtValor2.setText("");
            lblResultado.setText("Resultado: ");
            return;
        }

        try {
            int v1 = Integer.parseInt(txtValor1.getText().trim());
            int v2 = Integer.parseInt(txtValor2.getText().trim());
            int res = 0;

            if (e.getSource() == btnSuma) {
                res = calc.add(v1, v2);
            } else if (e.getSource() == btnResta) {
                res = calc.menos(v1, v2);
            } else if (e.getSource() == btnMultiplicacion) {
                res = (int) calc.Multiplicar(v1, v2);
            } else if (e.getSource() == btnDivision) {
                if (v2 == 0) {
                    JOptionPane.showMessageDialog(this, "No se puede dividir entre cero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                res = (int) calc.divide(v1, v2);
            }

            lblResultado.setText("Resultado: " + res);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa valores numéricos válidos.", "Error de entrada", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraFrame().setVisible(true);
        });
    }
}