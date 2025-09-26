import java.sql.Array;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
public class Main {

    public static void main(String[] args) {
        // rock paper scissors game
        // declare variable
        // get choice from the users
        // get random choice for the computer
        // check win condition
        // ask to play again
        //goodbye message
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        // java slot machine
        // declare variables
        // display welcome message
        // play if balance > 0
        // enter bet amount
           // verify if bet > balance
           // verify if bet > 0
           // subtract bet from balance
        // spin row
        // print row
        // get payout
        // ask to play again
        // display exit message
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;

        System.out.println("welcome to java slot machine !! ");
        System.out.println("symbols : 🍒 🍉 🍋 🔔 ⭐ ");
        while(balance > 0){
            System.out.println("current balance " + balance);
            System.out.println("place your bet amount : ");
            bet = scanner.nextInt();
            scanner.nextLine();
            if(balance < bet){
                System.out.println("insufficient balance !! ");
                continue;
            }
            else if(bet <= 0){
                System.out.println("cannot place this bet !! ");
                continue;
            }
            else{
                balance -= bet;
                System.out.println("your remaining balance is : "+ balance);
            }
            System.out.println("spinning....");
             row = spinRow();
             printRow(row);
             payout = getPayout(row,bet);
             if(payout > 0){
                 System.out.println("you won $ " + payout);
                 balance = balance + payout;
             }
             else{
                 System.out.println("you lost " + bet);
             }
            System.out.println("do you want to play again ?(Y or N) ");
             playAgain = scanner.nextLine().toUpperCase();
             if(!playAgain.equals("Y")){
                 break;
             }


        }
        System.out.println("game over ur final balance is : " + balance);

        scanner.close();
    }
    static String[] spinRow(){
        String[] symbols ={"🍒", "🍉","🍋", "🔔","⭐"};
        String[] row = new String[3];
        Random random = new Random();

         for(int i = 0 ; i < 3 ; i++){
             row[i] = symbols[random.nextInt(symbols.length)];
         }
         return  row;
    }
    static void printRow(String[] row){
        System.out.println(" " + String.join(" | ",row));
    }
    static int getPayout(String[] row, int bet ){
        if(row[0].equals(row[1]) && row[1].equals(row[2]) ) {


            return switch (row[0]) {
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 6;
                case "⭐" -> bet * 7;
                default -> 0;
            };
        }
        else if(row[0].equals(row[1])  ) {


            return switch (row[0]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 6;
                default -> 0;
            };
        }
         else if(row[1].equals(row[2]) ) {


            return switch (row[1]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 6;
                default -> 0;
            };
        }
        return 0;



    }

    }






        










