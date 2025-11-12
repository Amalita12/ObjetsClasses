public class Product {
    int id;
    String name;
    float price;

    public Product(int id, String name, float price){
        this.id= id;
        this.name= name;
        this.price = price;
    }
    public void  displayProduct(){
        System.out.println("id= "+id+", name: "+name+", price= "+price);
    }
}
