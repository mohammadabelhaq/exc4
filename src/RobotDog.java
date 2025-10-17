public class RobotDog extends Animal implements Rechargeable {
    private int batteryLevel;

    public RobotDog(String name, int age, int batteryLevel) {
        super(name, age); // call كونستركتر الأب
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void makeSound() {
        System.out.println("Beep! Woof! (Robot Dog Sound)");
    }

    @Override
    public void eat() {
        super.eat(); // call دالة الأب
        System.out.println("RobotDog uses electricity instead of food.");
    }

    @Override
    public void recharge(int amount) {
        batteryLevel = Math.min(100, Math.max(0, batteryLevel + amount));
        System.out.println(name + " recharged to " + batteryLevel + "%.");
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String toString() {
        return "RobotDog{name='" + name + "', age=" + age + ", batteryLevel=" + batteryLevel + "%}";
    }
}