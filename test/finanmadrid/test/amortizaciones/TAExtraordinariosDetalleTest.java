package finanmadrid.test.amortizaciones;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;

/**
 * Genracion de detalle de tabla de amortizacion
 * 
 * 
 * @author AMARROQUIN
 * 
 */
public class TAExtraordinariosDetalleTest extends AbstractDependencyInjectionSpringContextTests {

	 private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	 private MensualidadService mensualidadManejador = (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	 private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	 private AmortizacionDetalleService amortizacionDetalleManejador = (AmortizacionDetalleService) getApplicationContext().getBean("amortizacionDetalleManejador");
	 private AmortizacionProporcionesService amortizacionProporcionesManejador = (AmortizacionProporcionesService) getApplicationContext().getBean("amortizacionProporcionesManejador");
	 private AmortizacionService amortizacionManejador = (AmortizacionService)  getApplicationContext().getBean("amortizacionManejador");
	
	@Test
	 public void testGuardarTablaMetodoProporcional() {
			try {
				Long idOper = 27472L;
				Long reciboInicial = 1L;
				Date fechaInicio = Parser.mkDate("28/11/2016", "dd/mm/yyyy");		
				Double tasaInteresAnual = 0.129;
				Double tasaIva = 0.16;
				Long plazo = 54L;
				Double importeFinanciado = 78478.86;
				
				Long numeroRecibo = 1L;
				Double mensualidad = 0.0;
				
//		 		amortizacionDetalleManejador.guardarTablasAmortizacion(idOper, reciboInicial, fechaInicio, tasaBaseInteres, tasaIva, importeFinanciado, plazo);
				Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
				List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, mensualidad, tasaInteresAnual, tasaIva, importeFinanciado, extraordinarios);
				amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(idOper, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
				
				
		 		@SuppressWarnings("unchecked")
				List<FmatfTAmortizacionesDetalle> recibosDetalleList = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ?", idOper);
				System.out.println("---------PROPORCIONAL----------");
				for (FmatfTAmortizacionesDetalle recibo : recibosDetalleList) {
					System.out.println(recibo.getId().getNumeroRecibo() + "\t" + Parser.redondear(recibo.getId().getIdAccesorio(), 4) + "\t" + Parser.redondear(recibo.getCapital(), 4) + "\t"
							+ Parser.redondear(recibo.getInteres(), 4) + "\t" + Parser.redondear(recibo.getIva(), 4) + "\t" + Parser.redondear(recibo.getExtraordinario(), 4));
				}
			} catch (Exception e) {
			e.printStackTrace();
		}
	 }
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
