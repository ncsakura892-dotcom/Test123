import java.util.Arrays;

public class Farm {
    private String address;
    private Cow[] cows = {};
    private Horse[] horse = {};
    private Sheep[] sheep = {};
    private int ownerName;

    public Farm() {
    }

    public Farm(String address, Cow[] cows, Horse[] horse, int ownerName, Sheep[] sheep) {
        this.address = address;
        this.cows = cows;
        this.horse = horse;
        this.ownerName = ownerName;
        this.sheep = sheep;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Cow[] getCows() {
        return cows;
    }

    public void setCows(Cow[] cows) {
        this.cows = cows;
    }

    public Horse[] getHorse() {
        return horse;
    }

    public void setHorse(Horse[] horse) {
        this.horse = horse;
    }

    public int getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(int ownerName) {
        this.ownerName = ownerName;
    }

    public Sheep[] getSheep() {
        return sheep;
    }

    public void setSheep(Sheep[] sheep) {
        this.sheep = sheep;
    }

    @Override
    public String toString() {
        return "Farm{" +
                "address='" + address + '\'' +
                ", cows=" + Arrays.toString(cows) +
                ", horse=" + Arrays.toString(horse) +
                ", sheep=" + Arrays.toString(sheep) +
                ", ownerName=" + ownerName +
                '}';
    }
}

