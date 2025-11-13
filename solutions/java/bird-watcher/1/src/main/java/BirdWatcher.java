
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        return this.birdsPerDay;
    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        for(int countbird : this.birdsPerDay){
            if(countbird < 1){
                return true;
            }
        }
        return false;
    }

  public int getCountForFirstDays(int numberOfDays) {
        int d = 0;
        d = numberOfDays > this.birdsPerDay.length ? this.birdsPerDay.length : numberOfDays;
        int result = 0;
        for(int i = 0; i < d ; i++){
            result += this.birdsPerDay[i];
        }
        return result;   
    }

     public int getBusyDays() {
        int count = 0;
        for(int x : this.birdsPerDay){
            if(x >= 5) count++ ;
        }
        return count;
    }
}
