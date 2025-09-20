import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the customer name?");
        String name= input.nextLine();

        System.out.println("Enter the HouseNO?");
        int houseNo=Integer.parseInt(input.nextLine()) ;

        System.out.println("Enter the address?");
        String address=input.nextLine();

        Customer customer1= new Customer(name,houseNo,address);

        System.out.println("Enter the consumed unit of previous month?");
        float prevUnit=Float.parseFloat(input.nextLine());

        System.out.println("Enter the total consumed unit?");
        float totalUnit=Float.parseFloat(input.nextLine());

        float unitConsumed= Bill.monthUnit(totalUnit,prevUnit);

        float totalAmount=Bill.calcBill(unitConsumed);

        Bill bill=new Bill(unitConsumed,customer1,totalAmount);

        System.out.println("Customer Name : " +bill.getCustomer().getName());
        System.out.println("Address: "+ bill.getCustomer().getAddress());
        System.out.println("House No: "+ bill.getCustomer().getHouseNo());
        System.out.println("Total Unit Consumed: "+bill.getConsumedUnit());
        System.out.println("Total Amount: Rs."+bill.getTotalAmount());

    }
}