/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author dell
 */
public class Match {
private final int  number ;
private final Move playerMove;
private final Move computerMove;
private final GameResult result;

            public Match(int number, Move playerMove, Move computerMove, GameResult result){
                this.number = number;
                this.playerMove= playerMove;
                this.computerMove = computerMove;
                this.result = result;
            }
    public int getNumber() {
        return number;
    }
    public Move getPlayerMove() {
        return playerMove;
    }
    public Move getComputerMove() {
        return computerMove;
    }
    public GameResult getResult() {
        return result;
    }
}
