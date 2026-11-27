import java.util.*;

public class Invoice {

    private Customer customer;
    private List<Service> serviceList;
    private double totalAmount;

    public Invoice(Customer customer) {
        this.totalAmount = 0;
        this.serviceList = new ArrayList<>();
        this.customer = customer;
    }



    // mehtod for service add
    public void addService(Service service){
        serviceList.add(service);
        totalAmount += service.getPrice();
    }


    public void printInvoice(){
        System.out.println("---------Invoice-------");
        System.out.println();
        System.out.println("Customer : "+customer.getName()+" | Phone: "+customer.getPhone());
        System.out.println("Car: "+customer.getCar().getModel()+" | Number: "+customer.getCar().getCarNumber());
        System.out.println("Services: ");

        for(int i=0; i<serviceList.size(); i++){
            System.out.println("# "+serviceList.get(i).getName()+": $"+serviceList.get(i).getPrice());
        }

        System.out.println("Total Amount: "+totalAmount);
        System.out.println();
        System.out.println("---------Thank You-------");

    }
}
