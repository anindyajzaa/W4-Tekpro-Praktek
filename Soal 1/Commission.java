//********************************************************************
// Commission.java
//
// Represents an hourly employee that also earns commission on sales.
//********************************************************************
public class Commission extends Hourly
{
    private double totalSales;
    private double commissionRate;

    //-----------------------------------------------------------------
    // Sets up a commission employee with the specified information.
    //-----------------------------------------------------------------
    public Commission (String eName, String eAddress, String ePhone,
                       String socSecNumber, double rate,
                       double commRate)
    {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        commissionRate = commRate;
        totalSales = 0;
    }

    //-----------------------------------------------------------------
    // Adds the specified sales to this employee's total sales.
    //-----------------------------------------------------------------
    public void addSales(double sales)
    {
        totalSales += sales;
    }

    //-----------------------------------------------------------------
    // Computes and returns the pay for this commission employee.
    //-----------------------------------------------------------------
    public double pay()
    {
        double payment = super.pay(); // bayar jam kerja dulu
        payment += totalSales * commissionRate; // tambah komisi
        totalSales = 0; // reset sales setelah dibayar
        return payment;
    }

    //-----------------------------------------------------------------
    // Returns information about this commission employee.
    //-----------------------------------------------------------------
    public String toString()
    {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}
