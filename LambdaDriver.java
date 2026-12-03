
public class LambdaDriver {

    public static void main(String[] args) {
        LambdaStudentRegistry studentRegistry = new LambdaStudentRegistry();
        studentRegistry.registerStudent("Shane");

        studentRegistry.registerStudent("Christina");
        studentRegistry.registerStudent("Nick");
        studentRegistry.printAll();

    }
}

