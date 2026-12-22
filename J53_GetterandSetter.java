
//no private , no use of setter and getter
class Carrr{
    private final String model;  //private and final
    private String color;
    private int price;

    Carrr(String model,String color,int price){
        this.model=model;
        this.color=color;
        this.price=price;
    }
    String getModel(){
        return this.model;
    }
    String getColor(){
        return this.color;
    }
    String getPrice(){
        return "$" + this.price;
    }
//Setter  
    void setColor(String color){
        this.color=color;
    }
    void setPrice(int price){
        if(price<0){
            System.out.println("Price can't be less than zero");
        }else{
            this.price=price;
        }
    }
}
//----------------------------------------------------------------------------------------
public class J53_GetterandSetter {
    public static void main(String[] args) {
        
    Carrr car =new Carrr("Charger","yellow" , 10000);
    car.setColor("Blue");
    car.setPrice(-5000);


    System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

    
    }
}
/*they help protect object data and add rules for accessing or modifying them.
GETTERS = Methods that make a field READLABLE 
SETTERS = Methods that make a field WRITABLE */