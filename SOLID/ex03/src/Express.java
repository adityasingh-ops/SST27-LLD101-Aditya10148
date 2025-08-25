public class Express extends Shipment {
    Express(double w){
        super(w);
    }

    @Override
    public double cost() {
        return 80 + 8* weightKg;
    }
    
}
