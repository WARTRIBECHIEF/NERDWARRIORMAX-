package nerdwarriormax;
public class minorEnemies {
private String name;
private int health;

public minorEnemies(String n, int h){
this.name=n;
this.health=h;
}

public void takeDamage(int damage) throws EnemyDefeatedException{
this.health -= damage;
System.out.println(name+"Taking "+damage+"damage! Current HP: "+(health>0?health:0));
if(this.health<=0){
    throw new EnemyDefeatedException(this.name);
}
}
public int getHealth(){
return health;}

}
