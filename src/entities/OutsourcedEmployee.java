package entities;

public class OutsourcedEmployee extends Employee{

    private Double additonalCharge;

    public OutsourcedEmployee() {
     super();
    }

    public OutsourcedEmployee(Integer hours, String name, Double valuePerHour, Double additonalCharge) {
        super(hours, name, valuePerHour);
        this.additonalCharge = additonalCharge;
    }

    public Double getAdditonalCharge() {
        return additonalCharge;
    }

    public void setAdditonalCharge(Double additonalCharge) {
        this.additonalCharge = additonalCharge;
    }

    @Override
    public double payment(){
        return super.payment() + (additonalCharge * 1.1);
    }
}
