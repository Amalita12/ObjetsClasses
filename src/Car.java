public class Car {
    String brand;
    String model;
    int year;

    public Car(String brand, String model, int year){
        this.brand= brand;
        this.model = model;
        this.year= year;
}
public void displayCar(){
        System.out.println("brand:"+brand+", model: "+model+", year:"+year);
}

}
