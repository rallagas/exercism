
class SalaryCalculator {
	
    public double salaryMultiplier(int ds) {
    	return ds >= 5 ? 0.85 : 1.0 ;
    }

    public int bonusMultiplier(int productsSold) {
        return productsSold < 20  ? 10 : 13; 
    }

    public double bonusForProductsSold(int productsSold) {
        return this.bonusMultiplier(productsSold) * productsSold;
    }

    public double finalSalary(int daysSkipped, int productsSold) {
    	double res = 0.00;
        res = ((1000 * this.salaryMultiplier(daysSkipped)) + this.bonusForProductsSold(productsSold));
        return res > 2000.00 ? 2000.00 : res;
    } 
}