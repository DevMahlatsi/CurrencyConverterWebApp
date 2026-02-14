package za.ac.tut.conversion;

public class ConversionConcrete {
    private double amount;
    private String toCurrency;
    private final double USD = 10;

    public ConversionConcrete(double amount, String toCurrency) {
        this.amount = amount;
        this.toCurrency = toCurrency;
    }
    
    public double convert(){
        double newAmount = 0;
        if(toCurrency.equals("dollar")){
            newAmount = amount / USD;
        }
        else if(toCurrency.equals("rand")){
            newAmount = amount * USD;
        }
        return newAmount;
    }
    public String[] getDetails(){
        String[] results = {Double.toString(convert()), Double.toString(amount), toCurrency };
        return results;
    }
    
}
