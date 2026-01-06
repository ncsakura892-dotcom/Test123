import java.util.Arrays;

public class Sheep extends Farm  {

    private String name;
    private  int age;
    private  String colouer;
    private double  weifht;
    Sheep[] sheeps={};

    public Sheep() {
    }

    public Sheep(int age, String colouer, String name, double weifht) {
        this.age = age;
        this.colouer = colouer;
        this.name = name;
        this.sheeps = sheeps;
        this.weifht = weifht;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColouer() {
        return colouer;
    }

    public void setColouer(String colouer) {
        this.colouer = colouer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sheep[] getSheeps() {
        return sheeps;
    }

    public void setSheeps(Sheep[] sheeps) {
        this.sheeps = sheeps;
    }

    public double getWeifht() {
        return weifht;
    }

    public void setWeifht(double weifht) {
        this.weifht = weifht;
    }

    @Override
    public String toString() {
        return "Sheep{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", colouer='" + colouer + '\'' +
                ", weifht=" + weifht +
                ", sheeps=" + Arrays.toString(sheeps) +
                '}';
    }
}
