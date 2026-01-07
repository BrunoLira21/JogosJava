package Swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.awt.font.TextAttribute.FONT;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class JogoDaVelhaSwing extends JFrame implements ActionListener {

    private JButton[] casas = new JButton[9];
    private boolean jogadorX = true;
    private JPanel cabecalho = new JPanel();
    private JPanel tabuleiro = new JPanel();
    private JPanel rodape = new JPanel();
    private JLabel identificacao = new JLabel("É a vez do jogador: X");
    private JLabel pontuacao = new JLabel("X: 0 | 0 :O");
    private int pontosX = 0;
    private int pontosO = 0;
    private JButton reset = new JButton("Recomeçar");
    
    
    public JogoDaVelhaSwing() {
        setTitle("Jogo da Velha");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);

        //Cabeçalho
        identificacao.setFont(new Font("Tahoma", Font.BOLD, 20));
        cabecalho.add(identificacao);
        add(cabecalho, BorderLayout.NORTH);

        //Tabuleiro
        tabuleiro.setLayout(new GridLayout(3, 3));
        for (int b = 0; b < 9; b++) {
            casas[b] = new JButton("");
            casas[b].setBackground(Color.WHITE);
            casas[b].setFocusPainted(false);
            casas[b].setFont(new Font("Tahoma", Font.BOLD, 30));
            casas[b].addActionListener(this);
            tabuleiro.add(casas[b]);
        }

        add(tabuleiro, BorderLayout.CENTER);

        //Base
        rodape.setFont(new Font("Tahoma", Font.BOLD, 20));
        rodape.add(pontuacao);


        add(rodape, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {        
        JButton jogada = (JButton) e.getSource();
        if (jogada.getText().equals("")) {
            jogada.setText(jogadorX ? "X" : "O");
                if (jogada.getText().equals("X")){
                        jogada.setForeground(Color.BLACK);
                        jogada.setBackground(new Color(173, 216, 230));
                }else{
                        jogada.setForeground(Color.BLACK);
                        jogada.setBackground(new Color(254, 200, 216));
            }
            
            jogadorX = !jogadorX;
            identificacao.setText("É a vez do jogador: " + (jogadorX ? "X" : "O"));
            VerificarVitoria();
        } 
       
    }
    public void VerificarVitoria() {
        String[][] casosVitoria = { //uma matriz 8x3 para verificar todas as 8 combinações possíveis de vitória
            {casas[0].getText(), casas[1].getText(), casas[2].getText()},//linha de cima
            {casas[3].getText(), casas[4].getText(), casas[5].getText()},//linha do meio
            {casas[6].getText(), casas[7].getText(), casas[8].getText()},//linha de baixo
            {casas[0].getText(), casas[3].getText(), casas[6].getText()},//coluna da esquerda
            {casas[1].getText(), casas[4].getText(), casas[7].getText()},//coluna do meio
            {casas[2].getText(), casas[5].getText(), casas[8].getText()},//coluna da direita
            {casas[0].getText(), casas[4].getText(), casas[8].getText()},//diagonal principal
            {casas[2].getText(), casas[4].getText(), casas[6].getText()} //diagonal secundaria
        };
 
        for (String[] linha : casosVitoria) {
            if (linha[0].equals(linha[1]) && linha[0].equals(linha[2]) && linha[0] != "") {
                JLabel mensagemVitoria = new JLabel("<html>O jogador <b>" + linha[0] + "</b> venceu!</html>");
                mensagemVitoria.setFont(new Font("Tahoma", Font.PLAIN, 15));
                mensagemVitoria.setHorizontalAlignment(SwingConstants.CENTER);
                JOptionPane.showMessageDialog(this, mensagemVitoria, "Vitória", JOptionPane.PLAIN_MESSAGE);
                if (linha[0].equals("X")) {
                    pontosX++;
                } else {
                    pontosO++;
                }
                pontuacao.setText("X: " + pontosX + " | " + pontosO + " : O");
                resetarJogo();
                break;
            }

        }
        boolean velha = true;
        for (JButton casa : casas) {
            if (casa.getText().equals("")) {
                velha = false;
            }
        }

        if (velha) {
            String mensagem = "Deu Velha!";
            JOptionPane.showMessageDialog(this, "<html><center>" + mensagem + "</center></html>", "Empate", JOptionPane.PLAIN_MESSAGE);
            resetarJogo();

        }

    }

    public void resetarJogo() {
        for (int c = 0; c < 9; c++) {
            casas[c].setText("");
        }

        for (JButton casa : casas) {
            casa.setBackground(Color.WHITE);
        }

    }

    public static void main(String[] args) {
        new JogoDaVelhaSwing();
    }

}
