import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Rockpaperscissor{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random r=new Random();
        ArrayList<String> a=new ArrayList<>();
        a.add("rock");
        a.add("paper");
        a.add("scissor");
        System.out.println("_____________  WELCOME TO ROCK PAPER SCISSOR GAME _______________");
        System.out.println("Do you want to play the game y/n");
        String b=sc.next();
        while(b.equals("y")){
             System.out.println("enter the option you choose rock / paper / scissor");
             String u=sc.next();
             String c=a.get(r.nextInt(a.size()));
             if(u.equals("rock")&&c.equals("scissor")){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(u+" beats  "+c+"\n");
                System.out.println("you win \n");
                System.out.println("you wish to play again y/n");
                b=sc.next();
             }
             else if(c.equals("rock")&&u.equals("scissor")){
               System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(c+" beats  "+u+"\n");
                System.out.println("you win \n");
                System.out.println("you wish to play again y/n");
                b=sc.next();
             }
            else if(u.equals("scissor")&&c.equals("paper")){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(u+" beats  "+c+"\n");
                System.out.println("you win \n");
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
            else if(c.equals("scissor")&&u.equals("paper")){
                   System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(c+" beats  "+u+"\n");
                System.out.println("you loose \n");
                System.out.println("you wish to play again y/n");
                b=sc.next();
             }
              else if(u.equals("paper")&&c.equals("rock")){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(u+" beats  "+c+"\n");
                System.out.println("you win \n");
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
              else if(c.equals("paper")&&u.equals("rock")){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(c+" beats  "+u+"\n");
                System.out.println("you loose \n");
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
              else if((u.equals("scissor")&&c.equals("scissor"))||(u.equals("paper")&&c.equals("paper"))||(u.equals("rock")&&c.equals("rock"))){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(u+" tie  "+c+"\n");
                System.out.println("both are tie \n");
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
             else if((c.equals("scissor")&&u.equals("scissor"))&&(c.equals("paper")&&u.equals("paper"))&&(c.equals("rock")&&u.equals("rock"))){
                System.out.println("you choose  "+u);
                System.out.println("system choose  "+c);
                System.out.println(c+" tie  "+u+"\n");
                System.out.println("both are tie \n");
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
             else{
                System.out.println("you wish to play again y/n");
                b=sc.next(); 
             }
    }
}
}