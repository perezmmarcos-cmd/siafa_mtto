package finanmadrid.test.lang;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;

import org.junit.Test;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;

public class DateTest {

	@Test
	public void testContarDias() throws FinanMadridException {
		
		Date fechaIni = Parser.mkDate("30/01/2016");
		Date fechaFin = Parser.mkDate("01/01/2016");
		int dias1 = FechaUtil.diferenciaDias(fechaIni, fechaFin);
		int dias2 = FechaUtil.diferenciaDias2(fechaIni, fechaFin);
		System.out.println("Fecha inicio:"+fechaIni +"  Fecha Fin: "+fechaFin);
		System.out.println("Metodo 1:  "+dias1);
		System.out.println("Metodo 2:  "+dias2);
		
	}
}
