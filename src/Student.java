public class Student {

        // on déclare les attributs
        String name;
        int age;
        int grade;

        // Create a class constructor for the Student class
        public Student(String name, int age, int grade ){
            this.name= name;
            this.age = age;
            this.grade= grade;
        }

        // méthode  displayInfo()
        public void  displayInfo() {
            System.out.println("nom: "+name +" ,age= " +age+" ,grade= "+grade);
        }
    }

