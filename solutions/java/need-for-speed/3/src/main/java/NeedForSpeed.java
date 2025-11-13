
class NeedForSpeed {
	
	private int speed;
	private int batteryDrain;
	private int battery = 100;
	private int meters = 0;
	
	
	public int getBatteryDrain () {
		return this.batteryDrain;
	}
	
	public int getSpeed() {
		return this.speed;
	}
	
	
    NeedForSpeed(int s, int bd) {
           this.speed = s;
           this.batteryDrain = bd;
    }

    public boolean batteryDrained() {
        return this.battery < this.batteryDrain;
    }

    public int distanceDriven() {
        return this.meters;
    }

    public void drive() {
       if(!this.batteryDrained() ) {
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
        
    	int maxDrive = 100 / car.getBatteryDrain();
    	int maxDistance = maxDrive * car.getSpeed();
    			
    	
        return (distance <= maxDistance);
        	
    }
}
