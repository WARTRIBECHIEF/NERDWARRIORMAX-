package nerdwarriormax;
public class EnemyDefeatedException extends Exception {
    public EnemyDefeatedException(String name) {
        super("The" + name.toUpperCase()+"Has Been VANQUISHED!");
    }
   
}
