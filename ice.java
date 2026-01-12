class Icecream{
    void Tasty(){
        System.out.println(" Tastes yummy");
    }}
class Chocolate extends Icecream{
    void belgium(){
        System.out.println("***Belgium Chocolate***");
    }
}


public class Ice{
public static void main (String[] args) {
    Chocolate c=new Chocolate();
    c.belgium();
    c.Tasty();
}
}
