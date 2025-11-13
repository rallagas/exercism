public class CarsAssemble {
    public static final double CARS_PER_HOUR = 221.00;
    public static final double MINS_PER_HOUR = 60.00;
    public double productionRatePerHour(int speed) {
         
        double new_speed = speed;
        double success_rate = 0.00;

        if(new_speed >= 1 && new_speed <= 4){
            success_rate = 1.00;
        }
        else if(new_speed >= 5 && new_speed <= 8){
            success_rate = 0.90;
        }
        else if(new_speed >= 9 && new_speed < 10){
            success_rate = 0.80;
        }
        else{
            success_rate = 0.77;
        }   
        return (CARS_PER_HOUR * new_speed) * success_rate;
    }
    public int workingItemsPerMinute(int speed) {
        
        double perHour = productionRatePerHour(speed);
        double perMin = perHour / MINS_PER_HOUR;
        return (int) perMin;
    }
}
