import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class Calculator implements ActionListener{

    boolean isOperatorClicked = false;
    String oldValue;

    JFrame jf;
    JLabel displayLabel;
    JButton sevenButton;
    JButton eightButton;
    JButton nineButton;
    JButton fourButton;
    JButton fiveButton;
    JButton sixButton;
    JButton oneButton;
    JButton twoButton;
    JButton threeButton;
    JButton dotButton;
    JButton zeroButton;
    JButton equalButton;
    JButton divisionButton;
    JButton multiplicationButton;
    JButton subtractionButton;
    JButton additionButton;
    JButton clearButton;
    

    public Calculator(){

        jf =new JFrame("Calculator");
        jf.setSize(600, 600);
        jf.setLayout(null);
        jf.setLocation(300,150);

        displayLabel = new JLabel();
        displayLabel.setFont(new Font("Arial", Font.BOLD, 30));
        displayLabel.setBounds(30, 50, 540, 40);
        displayLabel.setBackground(Color.GRAY);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setForeground(Color.CYAN);

        jf.add(displayLabel);


        sevenButton = new JButton("7");
        sevenButton.setBounds(30, 130, 80, 80);
        sevenButton.addActionListener(this);
        sevenButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(sevenButton);

        eightButton = new JButton("8");
        eightButton.setBounds(130, 130, 80, 80);
        eightButton.addActionListener(this);
        eightButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(eightButton);

        nineButton = new JButton("9");
        nineButton.setBounds(230, 130, 80, 80);
        nineButton.addActionListener(this);
        nineButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(nineButton);

        fourButton = new JButton("4");
        fourButton.setBounds(30, 230, 80, 80);
        fourButton.addActionListener(this);
        fourButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(fourButton);

        fiveButton = new JButton("5");
        fiveButton.setBounds(130, 230, 80, 80);
        fiveButton.addActionListener(this);
        fiveButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(fiveButton);

    sixButton = new JButton("6");
        sixButton.setBounds(230, 230, 80, 80);
        sixButton.addActionListener(this);
        sixButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(sixButton);

        oneButton = new JButton("1");
        oneButton.setBounds(30, 330, 80, 80);
        oneButton.addActionListener(this);
        oneButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(oneButton);

        twoButton = new JButton("2");
        twoButton.setBounds(130, 330, 80, 80);
        twoButton.addActionListener(this);
        twoButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(twoButton);

        threeButton = new JButton("3");
        threeButton.setBounds(230, 330, 80, 80);
        threeButton.addActionListener(this);
        threeButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(threeButton);
        
        dotButton = new JButton(".");
        dotButton.setBounds(30, 430, 80, 80);
        dotButton.addActionListener(this);
        dotButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(dotButton);

        zeroButton = new JButton("0");
        zeroButton.setBounds(130, 430, 80, 80);
        zeroButton.addActionListener(this);
        zeroButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(zeroButton);

        clearButton = new JButton("C");
        clearButton.setBounds(230, 430, 80, 80);
        clearButton.addActionListener(this);
        clearButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(clearButton);

        divisionButton = new JButton("/");
        divisionButton.setBounds(330, 130, 80, 80);
        divisionButton.addActionListener(this);
        divisionButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(divisionButton);

        multiplicationButton = new JButton("x");
        multiplicationButton.setBounds(330, 230, 80, 80);
        multiplicationButton.addActionListener(this);
        multiplicationButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(multiplicationButton);

        subtractionButton = new JButton("-");
        subtractionButton.setBounds(330, 330, 80, 80);
        subtractionButton.addActionListener(this);
        subtractionButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(subtractionButton);
        
        additionButton = new JButton("+");
        additionButton.setBounds(330, 430, 80, 80);
        additionButton.addActionListener(this);
        additionButton.setFont(new Font("Arial", Font.BOLD, 20));
        jf.add(additionButton);

        equalButton = new JButton("=");
        equalButton.setBounds(430, 130, 80, 380);
        equalButton.addActionListener(this);
        equalButton.setFont(new Font("Arial", Font.BOLD, 40));
        jf.add(equalButton);

        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
    }


        public static void main(String[] args){
        Calculator c = new Calculator();
    }


        @Override
        public void actionPerformed(ActionEvent e) {

            //Numbers
            
            if(e.getSource() == sevenButton){
                String labelText = displayLabel.getText();

                if(isOperatorClicked){
                    displayLabel.setText("7"); 
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "7");
                }
                displayLabel.setText(displayLabel.getText() + "7");
                
                jf.getContentPane().setBackground(Color.GREEN);
            }
            else if(e.getSource() == eightButton){
                String labelText = displayLabel.getText();

                if(isOperatorClicked){
                    displayLabel.setText("8"); 
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "8");
                }
                displayLabel.setText(labelText + "8");
                jf.getContentPane().setBackground(Color.RED);
            }
            else if(e.getSource() == nineButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("9");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "9");
                }
                jf.getContentPane().setBackground(Color.YELLOW);
            }
            else if(e.getSource() == fourButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("4");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "4");
                }
                jf.getContentPane().setBackground(Color.BLUE);
            }
            else if(e.getSource() == fiveButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("5");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "5");
                }
                jf.getContentPane().setBackground(Color.PINK);
            }
            else if(e.getSource() == sixButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("6");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "6");
                }
                jf.getContentPane().setBackground(Color.ORANGE);
            }
            else if(e.getSource() == oneButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("1");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "1");
                }
                jf.getContentPane().setBackground(Color.MAGENTA);
            }
            else if(e.getSource() == twoButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("2");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "2");
                }
                jf.getContentPane().setBackground(Color.CYAN);
            }
            else if(e.getSource() == threeButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("3");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "3");
                }
                jf.getContentPane().setBackground(Color.LIGHT_GRAY);
            }
            else if(e.getSource() == dotButton){
                String labelText = displayLabel.getText();
                displayLabel.setText(labelText + ".");
                jf.getContentPane().setBackground(Color.DARK_GRAY);
            }
            else if(e.getSource() == zeroButton){
                String labelText = displayLabel.getText();
                if(isOperatorClicked){
                    displayLabel.setText("0");
                    isOperatorClicked = false;
                } else {
                    displayLabel.setText(labelText + "0");
                }
                jf.getContentPane().setBackground(Color.WHITE);
            }

            //equals  


            else if(e.getSource() == equalButton){
                String newValue = displayLabel.getText();
                float oldValueFloat = Float.parseFloat(oldValue);
                float newValueFloat = Float.parseFloat(newValue);
                
                float result = oldValueFloat + newValueFloat;
                displayLabel.setText(result + "");
                isOperatorClicked = false;
                


                jf.getContentPane().setBackground(Color.BLACK);
            }

            //Operators


            else if(e.getSource() == divisionButton){
                isOperatorClicked = true;
                oldValue = displayLabel.getText();
                jf.getContentPane().setBackground(Color.GRAY);
            }
            else if(e.getSource() == multiplicationButton){
                isOperatorClicked = true;
                oldValue = displayLabel.getText();
                jf.getContentPane().setBackground(Color.CYAN);
            }
            else if(e.getSource() == subtractionButton){
                isOperatorClicked = true;
                oldValue = displayLabel.getText();
                jf.getContentPane().setBackground(Color.PINK);
            }
            else if(e.getSource() == additionButton){
                isOperatorClicked = true;
                oldValue = displayLabel.getText();
                jf.getContentPane().setBackground(Color.ORANGE);
            }
            else if(e.getSource() == clearButton){
                displayLabel.setText("");
                jf.getContentPane().setBackground(Color.WHITE);
            }
            
            
        }
}