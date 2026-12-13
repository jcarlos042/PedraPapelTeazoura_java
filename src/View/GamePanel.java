/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Game.*;
import java.awt.*;
import java.net.URL;
import javax.swing.*;
import Modelo.*;

/**
 *
 * @author dell
 */
public class GamePanel extends JPanel {
     private final Game game = new Game();

    private final JButton btnPedra = criarBotao("Pedra", "pedra.png");
    private final JButton btnPapel = criarBotao("Papel", "papel.png");
    private final JButton btnTesoura = criarBotao("Tesoura", "tesoura.png");
    private final JButton btnReiniciar = new JButton("Reiniciar");
    private final JButton btnHistorico = new JButton("Histórico");

    private final JLabel lblJogador = new JLabel("A tua escolha: -", SwingConstants.CENTER);
    private final JLabel lblComputador = new JLabel("Computador: -", SwingConstants.CENTER);
    private final JLabel lblResultado = new JLabel("Faz a tua jogada!", SwingConstants.CENTER);
    private final JLabel lblPontos = new JLabel("Vitórias: 0 | Derrotas: 0 | Empates: 0", SwingConstants.CENTER);

    public GamePanel() {
        setLayout(new BorderLayout());

        JPanel topo = new JPanel(new GridLayout(0, 1));
        topo.add(new JLabel("@C2B || PEDRA, PAPEL E TESOURA", SwingConstants.CENTER));
        topo.add(new JLabel("Jogador vs Computador", SwingConstants.CENTER));
        add(topo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(0, 1));
        centro.add(lblJogador);
        centro.add(lblComputador);
        centro.add(lblResultado);
        add(centro, BorderLayout.CENTER);

        JPanel jogadas = new JPanel();
        jogadas.add(btnPedra);
        jogadas.add(btnPapel);
        jogadas.add(btnTesoura);

        JPanel opcoes = new JPanel();
        opcoes.add(btnReiniciar);
        opcoes.add(btnHistorico);

        JPanel fundo = new JPanel(new GridLayout(0, 1));
        fundo.add(jogadas);
        fundo.add(lblPontos);
        fundo.add(opcoes);
        add(fundo, BorderLayout.SOUTH);

        btnPedra.addActionListener(e -> jogar(Move.PEDRA));
        btnPapel.addActionListener(e -> jogar(Move.PAPEL));
        btnTesoura.addActionListener(e -> jogar(Move.TESOURA));
        btnReiniciar.addActionListener(e -> reiniciar());
    }

    private JButton criarBotao(String texto, String ficheiro) {
        URL url = getClass().getResource("/images/" + ficheiro);
        if (url == null) {
            return new JButton(texto);
        }
        Image img = new ImageIcon(url).getImage()
                .getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JButton botao = new JButton(texto, new ImageIcon(img));
        botao.setVerticalTextPosition(SwingConstants.BOTTOM);
        botao.setHorizontalTextPosition(SwingConstants.CENTER);
        return botao;
    }

    private void jogar(Move escolha) {
        Match m = game.play(escolha);
        lblJogador.setText("A tua escolha: " + m.getPlayerMove());
        lblComputador.setText("Computador: " + m.getComputerMove());
        lblResultado.setText("Resultado: " + m.getResult());
        atualizarPontos();
    }

    private void reiniciar() {
        game.reset();
        lblJogador.setText("A tua escolha: -");
        lblComputador.setText("Computador: -");
        lblResultado.setText("Faz a tua jogada!");
        atualizarPontos();
    }

    private void atualizarPontos() {
        Score s = game.getScore();
        lblPontos.setText("Vitórias: " + s.getWins() + " | Derrotas: "
                + s.getLoses() + " | Empates: " + s.getDraws());
}}