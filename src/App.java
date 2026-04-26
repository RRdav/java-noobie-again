import models.*;

public class App {
    public static void main(String[] args) throws Exception {
        Fat fatty1 = new Fat("RR");
        Fat fatty2 = new Fat("SS", 5000);

        fatty1.print();
        fatty2.print();
        // Accessing the shared method from the abstract class
        fatty1.sharedMethod();
    }


}
