
public class reserva {
    private int NumQuarto;
    private String Checkin;
    private String Checkout;

    public reserva(int NumQuarto, String Checkin, String Checkout)
    {
        this.NumQuarto = NumQuarto;
        this.Checkin = Checkin;
        this.Checkout = Checkout;
    }

    public int NumQuarto()
    {
        return NumQuarto;
    }

    public String Checkin()
    {
        return Checkin;
    }

    public String Checkout()
    {
        return Checkout;
    }
}
