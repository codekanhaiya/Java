

import java.util.ArrayList;
import java.util.List;

public class frameworkArrayList {
    public static void main(String[] args){

        List<String> nameList = new ArrayList();   //means--->   class ArrayList implements List{_____}
        nameList.add("Rahul");  //0
        nameList.add("Soni");   //1
        nameList.add("Vindra"); //2
        nameList.add("Kartik"); //3
        nameList.add("Rahul");  //4
        //nameList.add(4.5); --- can't store because BOXED-TYPE(OBJECT) is string

        System.out.println(nameList.get(2));
        System.out.println("________________________________");
        for (int i=0; i< nameList.size(); i++){
            System.out.println(nameList.get(i));
        }
        System.out.println("________________________________");
        for (String name: nameList) {
            System.out.println(name);
        }
        System.out.println("________________________________");

        //create ArrayList of Employee and print out their names.

        Employee e1 = new Employee("Kanhaiya");
        Employee e2 = new Employee("Sumit Gupta");
        Employee e3 = new Employee("Beauti Ji");

        List<Employee> employeeList = new ArrayList();
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);

        for (Employee employeeName:employeeList) {
            System.out.println(employeeName.name);
        }
    }

}
class Employee{
    String name;
    public Employee(String name){
        this.name=name;
    }
}

