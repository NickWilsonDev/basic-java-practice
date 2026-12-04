import java.util.List;
import java.util.ArrayList;

public class LambdaStudentRegistry {
    private List<String> students = new ArrayList<>();

    void registerStudent(String name) {
        students.add(name);
    }

    /*void printAll() {
        Printer printer = new Printer() {
        @Override
        public void print(String name) {
            System.out.println(name);
        }
    }; */

    //basic example pretty much anonymous functions
    void printAll() {
        students.forEach((String name) -> {
        System.out.println(name);
        });
    

        // simplified version of above
        students.forEach( name -> System.out.println(name));

        // even more simplified version of above
        // with method inference
        students.forEach(System.out::println);
    }

}


