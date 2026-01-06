import java.util.Arrays;

public class Horse extends Farm {
    private String name;
    private int age;
    private String colouer;
    private double weifht;
    Horse[] horses = {};

    public Horse() {
    }

    public Horse(int age, String colouer, String name, double weifht) {
        this.age = age;
        this.colouer = colouer;
        this.horses = horses;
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

    public Horse[] getHorses() {
        return horses;
    }

    public void setHorses(Horse[] horses) {
        this.horses = horses;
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
        return "Horse{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", colouer='" + colouer + '\'' +
                ", weifht=" + weifht +
                ", horses=" + Arrays.toString(horses) +
                '}';
    }
}
