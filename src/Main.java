public class Main 
{
    public static void main(String[] args) 
    {
        Animal a = new RobotDog("Bolt", 2, 90);
        a.eat();
        a.makeSound();

        Animal dog2 = new RobotDog("Rex", 3, 50);       
        Rechargeable dog3 = new RobotDog("Zed", 4, 30); 

        dog2.makeSound();  
        if (dog2 instanceof RobotDog rd) {
            rd.recharge(20);
        }

        dog3.recharge(15);
    }
}