import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
public class Test {

public static void main(String[] args) {
	LocalDateTime myDateObj = LocalDateTime.now();  
    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MMM-yyyy || HH:mm");
    String formattedDate = myDateObj.format(myFormatObj);  
    System.out.println("Automation Testing || "+formattedDate);

   }
}