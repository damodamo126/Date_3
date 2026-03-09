import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class Main {
    public static void main(String[] args) {

        String dateString = Data.date().format(DateTimeFormatter.ofPattern("yyyy"));
        System.out.println("Anno: "  + dateString);

        String dateString2 = Data.date().format(DateTimeFormatter.ofPattern("MMMM"));
        System.out.println("Mese: "  + dateString2);

        String dateString3 = Data.date().format(DateTimeFormatter.ofPattern("dd"));
        System.out.println("Giorno: "  + dateString3);

        String dateString4 = Data.date().format(DateTimeFormatter.ofPattern("EEEE"));
        System.out.println("Giorno della settimana: "  + dateString4);

    }
}
