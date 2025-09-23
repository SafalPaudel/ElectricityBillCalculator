import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the no of house for bill calculation?");
        int noOfHouse = Integer.parseInt(input.nextLine());

        ArrayList<Bill> bills = new ArrayList<>();

        for (int i = 0; i < noOfHouse; i++) {

            System.out.println("Enter the customer name?");
            String name = input.nextLine();

            int houseNo = 0;
            while (true) {
                try {
                    System.out.println("Enter the HouseNO?");
                    houseNo = Integer.parseInt(input.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Enter corrrect format!");
                }
            }

            System.out.println("Enter the address?");
            String address = input.nextLine();

            Customer customer1 = new Customer(name, houseNo, address);

            while (true) {
                try {
                    System.out.println("Enter the consumed unit of previous month?");
                    float prevUnit = Float.parseFloat(input.nextLine());
                    while (true) {

                        System.out.println("Enter the total consumed unit?");
                        float totalUnit = Float.parseFloat(input.nextLine());
                        if (totalUnit > prevUnit) {
                            float unitConsumed = Bill.monthUnit(totalUnit, prevUnit);
                            float totalAmount = Bill.calcBill(unitConsumed);
                            Bill bill = new Bill(unitConsumed, customer1, totalAmount);
                            bills.add(bill);
                            break;

                        } else {
                            System.out.println("invalid unit");
                        }

                    }
                    break;


                } catch (Exception e) {
                    System.out.println("units should be in number");
                }
            }
        }


            float highestBill = 0;
            int sN = 1;
            Bill bill = null;
            for (Bill billDetail : bills) {
                System.out.println("\nSN:" + sN);
                System.out.println("Name:" + billDetail.getCustomer().getName());
                System.out.println("HouseNo:" + billDetail.getCustomer().getHouseNo());
                System.out.println("Address:" + billDetail.getCustomer().getAddress());
                System.out.println("Consumed Unit:" + billDetail.getConsumedUnit());
                System.out.println("Total Amount:" + billDetail.getTotalAmount());
                sN++;

                if (highestBill < billDetail.getTotalAmount()) {
                    highestBill = billDetail.getTotalAmount();

                    bill = billDetail;
                }
            }
            System.out.println("\nThe Highest Bill is:" + bill.getTotalAmount());
            System.out.println("The Highest Bill is:" + bill.getCustomer().getName());


        }
    }
