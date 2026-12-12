package genaricWebDriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {

		Random random = new Random();
		int randonInt = random.nextInt(2000);
		return randonInt;

	}

	public String getSystemDate() {

		Date dateObj = new Date();
		SimpleDateFormat simpledate = new SimpleDateFormat("yyyy-MM-dd");
		String date = simpledate.format(dateObj);
		return date;

	}

	public String getRequiredDateYYYYDDMM(int days) {
		SimpleDateFormat simpledate = new SimpleDateFormat("yyyy-MM-dd");
 		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, days);
		String reqdate = simpledate.format(calendar.getTime());
		return reqdate;
	}

}
