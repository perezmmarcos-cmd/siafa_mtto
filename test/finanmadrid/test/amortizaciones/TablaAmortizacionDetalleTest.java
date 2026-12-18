package finanmadrid.test.amortizaciones;

import java.util.Date;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class TablaAmortizacionDetalleTest extends AbstractDependencyInjectionSpringContextTests {
	
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private AmortizacionDetalleService amortizacionDetalleManejador = (AmortizacionDetalleService) getApplicationContext().getBean("amortizacionDetalleManejador");
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador = (ConsultaDetalleOperacionService) getApplicationContext().getBean("consultaDetalleOperacionManejador");

	
	public void testGuardarTablaOrdinaria()  throws FinanMadridException, ValidationException {
//		
//		Long[] idOperArray = {29418L};
//
//		for (Long idOper : idOperArray) {
			Long idOper = 30986L;	
//			Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
//			SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(operacion.getProspectoOperaciones().getIdProsOper());
//			
//			
////			amortizacionDetalleManejador.guardarTablasAmortizacion(idOper, 1L, fechaFirma, datosCotizacion.getPlazoInicial(), datosCotizacion.getTasa()/100, datosCotizacion.getIva());
			
//			Double principal = accesorios.getAuto() + accesorios.getGarantiaExtendida() + accesorios.getLocalizador() + accesorios.getAccesorios()+
//					accesorios.getAsistenciaIntegral() +accesorios.getGarantiaEstetica();
			Double seguroVida = 1200.00;
			
			Date fechaFirma = Parser.mkDate("26/12/2017", "dd/MM/yyyy");
			Double principal = 170900.00 + 2474.00 + 10851.57;
			
			Double seguroAuto = 0.0;
			Double comisionApertura =  6442.93 / 1.16;
			Double ivaComisionApertura = comisionApertura * 0.16 ;			
			Long plazo = 60L;
			Double tasaIva = 0.16;
			Double tasaInteresAnual = 0.1425;
			
			SqlDatosOperacion datosOperacion = new SqlDatosOperacion(idOper, plazo, null, tasaIva, tasaInteresAnual, principal, seguroAuto, seguroVida, comisionApertura, ivaComisionApertura);
			amortizacionDetalleManejador.eliminarTablaDesde(idOper, 1L);
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, 1l, fechaFirma, plazo,false);

//		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

