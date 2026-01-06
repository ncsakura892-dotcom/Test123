import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Cow cow1 = new Cow(1, "AK", "IE", 150);
        Cow cow2 = new Cow(2, "KAPA", "IE", 140);
        Cow cow3 = new Cow(3, "CAPY", "IE", 130);
        Cow cow4 = new Cow(4, "KOK", "IE", 120);
        Cow cow5 = new Cow(5, "KYZYI", "IE", 110);
        Cow[] cows1 = {cow1, cow2, cow3, cow4, cow5};
        Cow[] cows2 = {cow1, cow2, cow3};

        Sheep sheep1 = new Sheep(1,"AK","sa",10);
        Sheep sheep2 = new Sheep(2,"KAPA","sa",20);
        Sheep sheep3 = new Sheep(3,"CARY","SA",30);
        Sheep[] sheeps = {sheep1, sheep2, sheep3};

        Horse horse1 = new Horse(1,"KOK","DIE",220);
        Horse horse2 = new Horse(2,"CAPY","DIE",230);

        Horse[] horses = {horse1,horse2};

        Farm farm1 = new Farm("ASANOV125",cows1,horses,21,sheeps);
        Farm farm2 = new Farm("ASANOV155",cows2,horses,21,sheeps);
        System.out.println(farm1);
        System.out.println(farm2);
    }
}