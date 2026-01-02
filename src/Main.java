import domain.WashingMachine;
import exception.DivisionByZeroException;


public class Main {
    public static void main(String[] args) throws DivisionByZeroException {

        // task 1
        try {
            Calculator.divide(10, 0);
        }catch (DivisionByZeroException e){
            System.out.println(e.getMessage());
        }

        // task 2
       Person person_1 = new Person("Fuad", 29);
       person_1.getNameAndAge();





    //task 3
       WashingMachine washingMachine = new WashingMachine(1,"Vestel", 400,1);
       washingMachine.applyDiscount(10);
       washingMachine.extendWarranty(1);

        System.out.println("Final price:"+ washingMachine.getPrice());
        System.out.println("Warranty year:"+ washingMachine.warrantyPeriod);

        // task 4

        OnlineCourse onlineCourse = new OnlineCourse("Java","Fariz Mikayilov", 10,"Udemy",14);

        onlineCourse.displayDetails();
        System.out.println(onlineCourse.isCertificateEligible());

    }
}


