import java.util.*;

public class GarageService {

    private Map<String ,Customer> customers;
    private List<Service>  availableService;

    public GarageService() {
        this.customers = new HashMap<>();
        this.availableService = new ArrayList<>();
        loadService();
    }




    public void loadService(){
        availableService.add(new Service("Car wash",400));
        availableService.add(new Service("Oiling",600));
        availableService.add(new Service("Tyre",1200));
        availableService.add(new Service("Punture",200));
        availableService.add(new Service("Polishing",2400));
    }




    public void addCustomer(String name ,String phone ,String carNumber,String model){
        Car car=new Car(carNumber,model);
        Customer customer = new Customer(name,phone ,car);
        customers.put(carNumber,customer);
        System.out.println("Customer added successfully!");
    }

    public void createInvoice(String carNumber){
        if(!customers.containsKey(carNumber)){
            System.out.println("No Customer found with car number: "+carNumber);
            return;
        }


        Scanner sc = new Scanner(System.in);
        Customer customer = customers.get(carNumber);
        Invoice invoice = new Invoice(customer);

        System.out.println("Available Service:");
        for(int  i=0; i<availableService.size(); i++){
            System.out.println((i+1)+". "+availableService.get(i).getName()+" - $"+availableService.get(i).getPrice());
        }

        while(true){
            System.out.println("Enter Service Number to add(or 0 to finish): ");
            int choice = sc.nextInt();
            if(choice==0) break;
            if(choice>0 && choice<=availableService.size()){
                invoice.addService(availableService.get(choice-1));
                System.out.println("Service done");
            }else{
                System.out.println("Invalid choice");
            }
            invoice.printInvoice();
        }
    }
}
