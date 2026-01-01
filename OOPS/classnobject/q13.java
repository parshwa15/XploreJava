// 13 Create a class City that uses this keyword to differentiate variables.

class City{
    String name;
    int population;

    City(String name,int population){
        this.name = name;
        this.population = population;
    }

    void displaydetails(){
        System.out.println("City name = "+this.name);
        System.out.println("Population of city = "+this.population);
    }
}
public class q13 {
    public static void main(String[] args) {
        City c1 = new City("Pune", 10000);
        c1.displaydetails();
    }
}
