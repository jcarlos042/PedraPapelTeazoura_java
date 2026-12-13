/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author dell
 */
public class Score {
    private int wins;
    private int loses;
    private int draws;

    public int getWins() {
        return wins;
    }
    public int getLoses() {
        return loses;
    }
    public int getDraws() {
        return draws;
    }
    public void register(GameResult result)
    {
        switch(result)
        {
            case VITORIA -> wins++;
            case DERROTA -> loses++;
            case EMPATE -> draws++;
        }
    }
      public void reset()
        {
                wins = 0;
                loses = 0;
                draws = 0;
        }
}
