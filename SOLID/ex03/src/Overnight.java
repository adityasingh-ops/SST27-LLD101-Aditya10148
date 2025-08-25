public class Overnight extends Shipment {
    Overnight(double w){
        super(w);
    }

    @Override
    public double cost() {
        return 120 + 10* weightKg;
    }
    
}
