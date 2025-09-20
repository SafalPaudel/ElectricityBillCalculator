import java.util.Scanner;

public class Customer {
    private String name;
    private int houseNo;
    private String address;

   public Customer(String name,int houseNo,String address){
        this.name=name;
        this.address=address;
        this.houseNo=houseNo;

   }
   public String getName(){
       return name;
   }

   public void setName(String name){
       this.name=name;
   }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(int houseNo) {
        this.houseNo = houseNo;
    }
}
