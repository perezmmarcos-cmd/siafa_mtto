package finanmadrid.persistencia.ext;

import java.util.Calendar;
import java.util.Date;

import finanmadrid.persistencia.pojo.Amortizaciones;

public class ExtractUtil {
	
	// las operaciones dejan de tener dias de gracia, solo tiene el primer dia 
	// del mes para que la operacion sea No exigible
	//recibo exigible
	public static boolean recExige(Amortizaciones amor, Date aplica) {
		if(amor == null) {
			return false;
		}
		
		if(aplica == null){
			aplica = new Date();
		}
		
		Calendar change = Calendar.getInstance();
		change.setTime(aplica);
		// Fecha de exigibilidad
		
		if(change.get(Calendar.DAY_OF_MONTH) < 1) {
			change.add(Calendar.DAY_OF_MONTH, -change.get(Calendar.DAY_OF_MONTH)-1);
		}
		
		if(amor.getFechaFin().before(change.getTime())) {
			return true;
		}
		return false;
	}	
	
	public static boolean recExige(Date fechaFinRecibo, Date aplica) {
		if(fechaFinRecibo == null) {
			return false;
		}
		
		if(aplica == null){
			aplica = new Date();
		}
		
		Calendar change = Calendar.getInstance();
		change.setTime(aplica);
		// Fecha de exigibilidad
		
		if(change.get(Calendar.DAY_OF_MONTH) < 1) {
			change.add(Calendar.DAY_OF_MONTH, -change.get(Calendar.DAY_OF_MONTH)-1);
		}
		
		if(fechaFinRecibo.before(change.getTime())) {
			return true;
		}
		return false;
	}	
}
