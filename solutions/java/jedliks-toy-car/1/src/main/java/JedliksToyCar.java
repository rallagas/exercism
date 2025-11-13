public class JedliksToyCar {

    private double meters = 0.00;
	 private double battery = 100.00;

    public static JedliksToyCar buy() {
      return new JedliksToyCar();
    }

 
    public String distanceDisplay() {
    	int m = (int) this.meters;
    	return "Driven ".concat(String.valueOf(m)).concat(" meters");
    }

    public String batteryDisplay() {
    	int b = (int) this.battery;
    	return this.battery < 1 ? "Battery empty" : "Battery at ".concat(String.valueOf(b)).concat("%");
    }

    public void drive() {
       if(this.battery > 0 && this.meters <= 2000) {
    	this.battery -= 1.00;
    	this.meters += 20.00;
       }
    }
}
