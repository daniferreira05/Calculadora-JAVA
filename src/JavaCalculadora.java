import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;

public class JavaCalculadora {

    private double total1 = 0.0;
    private double total2 = 0.0;
    private char math_operator;

    private JPanel JavaClaculadora;
    private JTextField txtDisplay;
    private JButton Decimal;
    private JButton Button3;
    private JButton Button6;
    private JButton Button7;
    private JButton Button8;
    private JButton Button9;
    private JButton ButtonC;
    private JButton Button4;
    private JButton Button5;
    private JButton Button1;
    private JButton Button2;
    private JButton Button0;
    private JButton Igual;
    private JButton Soma;
    private JButton Porcent;
    private JButton Potencia;
    private JButton Divisao;
    private JButton Multiplicar;
    private JButton Subt;


    private void getOperator(String bntText){
        math_operator = bntText.charAt(0);
        total1 = total1 + Double.parseDouble(txtDisplay.getText());
        txtDisplay.setText("");
    }


    public JavaCalculadora() {
        Button0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button0Text = txtDisplay.getText() + Button0.getText();
                txtDisplay.setText(Button0Text);

            }
        });
        Button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button1Text = txtDisplay.getText() + Button1.getText();
                txtDisplay.setText(Button1Text);
            }
        });
        Button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button2Text = txtDisplay.getText() + Button2.getText();
                txtDisplay.setText(Button2Text);
            }
        });

        Button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button3Text = txtDisplay.getText() + Button3.getText();
                txtDisplay.setText(Button3Text);
            }
        });
        Button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button4Text = txtDisplay.getText() + Button4.getText();
                txtDisplay.setText(Button4Text);
            }
        });

        Button5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button5Text = txtDisplay.getText() + Button5.getText();
                txtDisplay.setText(Button5Text);
            }
        });
        Button6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button6Text = txtDisplay.getText() + Button6.getText();
                txtDisplay.setText(Button6Text);
            }
        });
        Button7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button7Text = txtDisplay.getText() + Button7.getText();
                txtDisplay.setText(Button7Text);
            }
        });
        Button8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button8Text = txtDisplay.getText() + Button8.getText();
                txtDisplay.setText(Button8Text);
            }
        });
        Button9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String Button9Text = txtDisplay.getText() + Button9.getText();
                txtDisplay.setText(Button9Text);
            }
        });
        JavaClaculadora.addComponentListener(new ComponentAdapter() {
        });
        Igual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                switch ( math_operator ) {
                    case '+':
                        total2 = total1 + Double.parseDouble( txtDisplay.getText( ) ) ;
                        break;
                    case '-':
                        total2 = total1 - Double.parseDouble(txtDisplay.getText());
                        break;
                    case '/':
                        total2 = total1 / Double.parseDouble(txtDisplay.getText());
                        break;
                    case '*':
                        total2 = total1 * Double.parseDouble(txtDisplay.getText());
                        break;
                    case '%':
                        total2 = total1 / 100.00;
                        break;
                }
                txtDisplay.setText( Double.toString(total2) );
                total1 = 0;
            }
        });
        ButtonC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                total2 = 0;
                txtDisplay.setText("");
            }
        });
        Soma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                //total1 = total1 + Double.parseDouble(txtDisplay.getText());
                //txtDisplay.setText("");
                String button_text = Soma.getText();
                getOperator(button_text);
            }
        });
        Subt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String button_text = Subt.getText();
                getOperator(button_text);
            }
        });
        Multiplicar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String button_text = Multiplicar.getText();
                getOperator(button_text);
            }
        });
        Divisao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String button_text = Divisao.getText();
                getOperator(button_text);
            }
        });
        Porcent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String button_text = Porcent.getText();
                getOperator(button_text);
            }
        });
        Decimal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("JavaCalculadora");
        frame.setContentPane(new JavaCalculadora().JavaClaculadora);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }


}
