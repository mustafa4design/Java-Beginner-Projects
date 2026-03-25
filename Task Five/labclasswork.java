public class labclasswork {

    static class Person {
        String name;
        int height;
        int age;
        String address;

        Person(String name, int height, int age, String address) {  //constructor

            this.name=name;
            this.height=height;
            this.age=age;
            this.address=address;

        }

        void hello(){    //method
            System.out.println("Name: " + name);
            System.out.println("Height: " + height);
            System.out.println("Age: " + age);
            System.out.println("Address: " + address);
        }
    }

    public static void main(String[] args) { //main file

        Person p1 = new  Person("mustafa",5,20,"karachi");  
        Person p2=new Person("unaiza",4,19,"karachi");
        p1.hello();
        p2.hello();


    }
}