// *******************************************************
// Salesperson.java
//
// Merepresentasikan seorang sales person yang memiliki
// nama depan, nama belakang, dan total penjualan.
// *******************************************************

public class Salesperson implements Comparable<Salesperson>
{
    private String firstName, lastName;
    private int totalSales;

    //------------------------------------------------------
    // Constructor: Menginisialisasi data sales person
    //------------------------------------------------------
    public Salesperson (String first, String last, int sales)
    {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    //-------------------------------------------
    // Mengembalikan data sales person dalam bentuk String
    //-------------------------------------------
    public String toString()
    {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    //-------------------------------------------
    // Mengecek apakah nama sales person sama
    //-------------------------------------------
    public boolean equals (Object other)
    {
        Salesperson temp = (Salesperson) other;
        return (lastName.equals(temp.getLastName()) &&
                firstName.equals(temp.getFirstName()));
    }

    //--------------------------------------------------
    // Perbandingan berdasarkan:
    // 1. Total sales
    // 2. Jika sama → lastName
    // 3. Jika masih sama → firstName
    //--------------------------------------------------
    public int compareTo(Salesperson other)
    {
        Salesperson temp = (Salesperson) other;

        // Bandingkan total sales dulu
        int result = this.totalSales - temp.totalSales;

        // Kalau sales sama, bandingkan last name
        if (result == 0)
        {
            result = this.lastName.compareTo(temp.lastName);

            // Kalau last name juga sama, bandingkan first name
            if (result == 0)
            {
                result = this.firstName.compareTo(temp.firstName);
            }
        }

        return result;
    }

    //-------------------------
    // Getter firstName
    //-------------------------
    public String getFirstName()
    {
        return firstName;
    }

    //-------------------------
    // Getter lastName
    //-------------------------
    public String getLastName()
    {
        return lastName;
    }

    //-------------------------
    // Getter totalSales
    //-------------------------
    public int getSales()
    {
        return totalSales;
    }
}