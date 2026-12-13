/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game;
import Modelo.*;
/**
 *
 * @author dell
 */
public class Game {
    private ComputerPlayer cp = new ComputerPlayer();
    private final Score score =new Score() ;
    private int matchCount;
    
    public GameResult Resultados(Move player, Move computer)
    {
                if (player == computer)
                    return GameResult.EMPATE;
                if(player == Move.PEDRA && computer == Move.TESOURA )
                    return GameResult.VITORIA;
                if(player == Move.PAPEL && computer == Move.PEDRA )
                    return GameResult.VITORIA;
                if(player == Move.TESOURA && computer == Move.PAPEL )
                    return GameResult.VITORIA;
            return GameResult.DERROTA;
    }
    public Match play(Move playerMove)
    {
        Move cpMove = cp.chooseMove();
        GameResult result = Resultados(playerMove, cpMove);
        matchCount++;
        score.register(result);
        return new Match(matchCount, playerMove, cpMove, result);
                
    }
    public Score getScore()
    {
        return score;
    }
    public void reset()
    {
        matchCount = 0;
        score.reset();
    }
    
}
