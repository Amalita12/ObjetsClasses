//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  Student s1 = new Student("Amal",24,18); // objet et on appelle constructor
  s1.displayInfo();

  Product p = new Product(897, "HP", 6000);
  p.displayProduct();

  Rectangle Area = new Rectangle(5,9);
  Area.displayRectangle();

  BankAccount b= new BankAccount(675, 7000);
  b.deposit(500);
  b.withdraw(100);
  b.displayBalance();

  Car car1 = new Car("Toyota", "Corolla",2024);
  car1.displayCar();

  Circle circle1 = new Circle(12);
  circle1.displayCircle();

    Movie m1 = new Movie("You", 10);
    m1.displayRating();

    Employee S1= new Employee("Sara", 12000);
    S1.displaysalary();

}



