import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Calendar {
	public static void main(String[] args) {
		LocalDateTime myDateObj = LocalDateTime.now();  
	    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("MMM");
	    
	    
	    String formattedDate = myDateObj.format(myFormatObj);  
	    String object="//android.widget.Button[contains(@text,'"+formattedDate+"')]";
	    System.out.println(object);
	    System.out.println("After Formatting: " + formattedDate);  
//	    calendar.add(Calendar.MONTH, 8);
	    
	}

}
