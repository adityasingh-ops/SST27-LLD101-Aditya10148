public class Standard extends Shipment {
    Standard(double w){
        super(w);
    }

    @Override
    public double cost() {
        return 50 + 5* weightKg;
    }

}
