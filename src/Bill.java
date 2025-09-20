public class Bill {

    private float consumedUnit;
    private Customer customer;
    private float totalAmount;

    public Bill(float consumedUnit,Customer customer,float totalAmount){
        this.consumedUnit=consumedUnit;
        this.customer=customer;
        this.totalAmount=totalAmount;
    }


    public void setConsumedUnit(float consumedUnit){
        this.consumedUnit=consumedUnit;
    }

    public Customer getCustomer(){
        return customer;
    }

    public float getConsumedUnit() {
        return consumedUnit;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public static float monthUnit(float totalUnit,float prevUnit){
        return totalUnit-prevUnit;

    }

    public static float calcBill(float monthUnit) {
        float amount;

        if (monthUnit <= 10) {
            amount = monthUnit * 1;
        } else if (monthUnit <= 30) {
            monthUnit -= 10;
            amount = 10 + (monthUnit * 10);
        } else {
            monthUnit -= 40;
            amount = 310 + (monthUnit * 2);
        }
        return amount;
    }

//
//        if(monthUnit<=10){
//            amount =monthUnit*1;
//        } else if (monthUnit<=30) {
//            amount = monthUnit*10;
//        }else{
//            amount=monthUnit*2;
//        }
//        return amount;
//    }

}
