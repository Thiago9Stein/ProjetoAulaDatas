package pack;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class DataDate {
	public static void main(String[]args) {
		DateFormat fd = DateFormat.getDateInstance(DateFormat.LONG);
		SimpleDateFormat ds = new SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy");
		SimpleDateFormat hr = new SimpleDateFormat("hh:mm:ss");
		Date data = new Date();
		System.out.println("Data Simples: "+ds.format(data));
		System.out.println("\nData Extenso: "+(fd.format(data)+" "+hr.format(data)).toUpperCase());
	}
}