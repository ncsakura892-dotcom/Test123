import java.util.Arrays;

public class Cow  extends  Farm {


    private String name;
    private int age;
    private String colouer;
    private double weifht;
    Cow[] cows = {};

    public Cow() {
    }

    public Cow(int age, String colouer,  String name, double weifht) {
        this.age = age;
        this.colouer = colouer;
        this.cows = cows;
        this.name = name;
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

    public Cow[] getCows() {
        return cows;
    }

    public void setCows(Cow[] cows) {
        this.cows = cows;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeifht() {
        return weifht;
    }

    public void setWeifht(double weifht) {
        this.weifht = weifht;
    }

    @Override
    public String toString() {
        return "Cow{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", colouer='" + colouer + '\'' +
                ", weifht=" + weifht +
                ", cows=" + Arrays.toString(cows) +
                '}';
    }
}
