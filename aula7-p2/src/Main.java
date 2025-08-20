import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        
        Scanner sc = new Scanner(System.in);
        Date datein = null;
        Date dateout = null;

        System.out.print("Numero do quarto: ");
        int NumQuarto = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Data do check in (dd/MM/yyyy): ");
        String Checkin = sc.nextLine();
        try {
            datein = dateFormat.parse(Checkin);
        } catch (ParseException e) {
            System.out.println("Erro: Formato de data invalido.");
            sc.close();
            return;
        }
        
        System.out.print("Data do check out (dd/MM/yyyy): ");
        String Checkout = sc.nextLine();
        try {
            dateout = dateFormat.parse(Checkout);
        } catch (ParseException e) {
            System.out.println("Erro: Formato de data invalido.");
            sc.close();
            return;
        }

        if (datein != null && dateout != null) {
            if (dateout.before(datein)) {
                System.out.println("A data do check-out não pode ser antes da data de check-in");
                sc.close();
                return;
            } else {
                long diferenca = dateout.getTime() - datein.getTime();
                long dias = TimeUnit.DAYS.convert(diferenca, TimeUnit.MILLISECONDS);
                System.out.println("Reserva: Quarto " + NumQuarto + ", check-in: " + Checkin + ", check-out: " + Checkout + ", diarias: " + dias);
            }
        }

        System.out.println();

        System.out.println("Digite uma data para atualizar a reserva:");
        Date newdatein = null;
        Date newdateout = null;
        
        System.out.print("Data do check in (dd/MM/yyyy): ");
        Checkin = sc.nextLine();
        try {
            newdatein = dateFormat.parse(Checkin);
        } catch (ParseException e) {
            System.out.println("Erro: Formato de data invalido.");
            sc.close();
            return;
        }

        System.out.print("Data do check out (dd/MM/yyyy): ");
        Checkout = sc.nextLine();
        try {
            newdateout = dateFormat.parse(Checkout);
        } catch (ParseException e) {
            System.out.println("Erro: Formato de data invalido.");
            sc.close();
            return;
        }

        
        if (newdatein.before(datein) || newdateout.before(dateout)) {
            System.out.println("Alterações de reserva só podem ocorrer para datas futuras");
            sc.close();
            return;
        }
        else if (newdateout.before(newdatein)) {
                System.out.println("A data do check-out não pode ser antes da data de check-in");
                sc.close();
                return;
        }
        else {
            long diferenca = newdateout.getTime() - newdatein.getTime();
            long dias = TimeUnit.DAYS.convert(diferenca, TimeUnit.MILLISECONDS);
            System.out.println("Reserva: Quarto " + NumQuarto + ", check-in: " + Checkin + ", check-out: " + Checkout + ", diarias: " + dias);
        }
        
        sc.close();
    }
}