public abstract class Animal 
{
    protected String name;
    protected int age;

    public Animal(String n, int a) 
    {
        this.name = n;
        this.age = a;
    }

    public abstract void makeSound();

    public void eat() {
        System.out.println(name + " is eating...");
    }
}