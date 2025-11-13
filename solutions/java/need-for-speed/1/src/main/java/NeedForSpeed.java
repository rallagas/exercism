
class NeedForSpeed {
	
	private int speed;
	private int battery = 100;
	private int batteryDrain;
	private int meters = 0;
	
	
    NeedForSpeed(int s, int bd) {
           this.speed = s;
           this.batteryDrain = bd;
    }

    public boolean batteryDrained() {
        return this.battery < 1 || this.battery < this.batteryDrain  ? true : false;
    }

    public int distanceDriven() {
        return this.meters;
    }

      public void drive() {
       if(!this.batteryDrained()) {
        this.meters += this.speed;
        this.battery-=this.batteryDrain;
       }
    }

    public static NeedForSpeed nitro() {
       return new NeedForSpeed(50,4);
    }
}

class RaceTrack {
	
    private int distance;

	RaceTrack(int distance) {
        this.distance = distance;
    }
	
    public boolean canFinishRace(NeedForSpeed car) {
        while(!car.batteryDrained()) {
        	car.drive();
        }
        return (car.batteryDrained() && car.distanceDriven() >= this.distance) ? true : false;
        	
    }
}

