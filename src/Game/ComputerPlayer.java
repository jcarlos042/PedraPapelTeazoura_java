/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */ 

package Game;
import Modelo.Move;
import java.security.*;
/**
 *
 * @author dell
 */
public class ComputerPlayer {
private final SecureRandom random = new SecureRandom();

 public Move chooseMove()
 {
     return Move.values()[random.nextInt(Move.values().length)];
 }
}

