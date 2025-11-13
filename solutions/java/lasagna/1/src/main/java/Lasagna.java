public class Lasagna {
    
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int minutes){
        return expectedMinutesInOven() - minutes;
    }
    public int preparationTimeInMinutes(int num_of_layers){
        return num_of_layers * 2;
    }
    
    // TODO: define the 'preparationTimeInMinutes()' method
    public int totalTimeInMinutes(int num_of_layers, int min_in_oven){
        return preparationTimeInMinutes(num_of_layers) + min_in_oven;
        
    }
    // TODO: define the 'totalTimeInMinutes()' method
}
