package enums1;
import static enums1.SpicinessEnum.*;
public class Burrit02 {
     SpicinessEnum degree;
    public Burrit02(SpicinessEnum degree) {
        this.degree = degree;
    }
    @Override
    public String toString() {
        return "Burrito is " + degree;
    }
    public static void main(String[] args) {
        System.out.println(new Burrit02(NOT));
        System.out.println(new Burrit02(MEDIUM));
        System.out.println(new Burrit02(HOT));
    }
    
}
