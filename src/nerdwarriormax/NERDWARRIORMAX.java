/**
 *Jimmy Hernandez
* COSC1437
* 02112026
* JDK 25

 */
package nerdwarriormax;

import java.util.Scanner;
public class NERDWARRIORMAX {
    public static void main(String[] args) {
       Scanner input= new Scanner(System.in);
       
       
System.out.println("This is the beginnig of KRO: ");
//hero stats
int a = (int)(Math.random()*100)+1;
int b = (int)(Math.random()*100)+1;
int c = (int)(Math.random()*100)+1;
int d = (int)(Math.random()*100)+1;
int totalPower=(a+b+c+d);

int heroExp=0;
int heroLevel=1;
int totalPowe=(int)(Math.random()*100)+50;
//Enemy attacks
minorEnemies goblin=new minorEnemies
        ("Fat Black Drunk Goblin",(int)(Math.random()*100)+1);
int enemyAttack=(int)(Math.random()*100)+1;


float aa = (float)(Math.random()*100)+1;
float bb = (float)(Math.random()*100)+1;
//enemy buffs
float cc = (float)(Math.random()*100)+1;
float dd = (float)(Math.random()*100)+1;
//hero buffs
float addPowera=(aa+totalPower);
float newTotalPowera=(totalPower+addPowera);
float addPowerb=(bb+totalPower);
float newTotalPowerb=(totalPower+addPowerb);
double damage = 0;


System.out.println("My helmet is Power Level "+a+"\nMy Chest Plate is"
+ " Power level "+b+ "\nMy Weapon is Power level "+c+ "\nMy Soul"
+ " Power is "+d+ "\n\nMy Total power is "+ totalPower);
if(totalPower<=150)
{

System.out.println("You are not strong enough, but the GODs favour"
+ " you " +addPowera);

System.out.println("\n\nNew Total Power: "+newTotalPowera);


}
else
{

System.out.println("Take this for being to COOL for your "
+ "journey "+addPowerb);
System.out.println("\n\nNew Total Power: "+newTotalPowerb);


}

System.out.println("An enemy is approaching and it attacks");
System.out.println(enemyAttack);
if(enemyAttack > newTotalPowera)
{
System.out.println("The enemy is Strong run");

}
else
{

System.out.println("Defeat the enemy");


}
int playerAttack;
System.out.println("The Hero Attacks");
playerAttack=input.nextInt();
switch(playerAttack)
{
case 1: System.out.println("\nForward "
        + " Slash! "+(enemyAttack-(Math.random()*3)+1));
break;
case 2: System.out.println("\nSpinning "
        + " kick! "+(enemyAttack-(Math.random()*4)+1));
break;
case 3: System.out.println("\nHead "
        + " Smash"+(enemyAttack-(Math.random()*9)+1));
break;

}
while(enemyAttack>0)
{
switch(playerAttack)
{
case 1: System.out.println("\nForward "
        + " Slash! "+(enemyAttack-(Math.random()*3)+1));
break;
case 2: System.out.println("\n1Spinning "
        + " kick! "+(enemyAttack-(Math.random()*4)+1));
break;
case 3: System.out.println("\nHead "
        + " Smash: "+(enemyAttack-(Math.random()*9)+1));
break;

}
enemyAttack-=damage;
if(enemyAttack<0)
{
enemyAttack=0;
}
if(enemyAttack>0)
{
    System.out.println("Choose Next attack: ");
    playerAttack=input.nextInt();
    
}

}
    System.out.println("You have defeated the enemy!!!!!");
    
}
    
}

   