package finanmadrid.test.expediente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;
import org.springframework.ws.soap.client.SoapFaultClientException;

import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class EliminadorExpedientesTest extends AbstractDependencyInjectionSpringContextTests {

	private static Log log = LogFactory.getLog(EliminadorExpedientesTest.class);
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private ExpedientesService expedientesManejador = (ExpedientesService) getApplicationContext().getBean("expedientesManejador");
	
	
	@SuppressWarnings("unchecked")
	@Test
	public void testTraspaso()throws org.fmm.sc.ServerClientException {
		try {
			
			List<ProspectoOperaciones> prospectoOperacioneslist = (List<ProspectoOperaciones>) siafaManejador.findByProperties(ProspectoOperaciones.class, "catStatusOperacion.cveStatus = 16 and idProsOper = ? ",88754,88752);
			
			List<DocumentumBean> listaID = new ArrayList<DocumentumBean>();
			String contratoDato = "";
			try {
				for (ProspectoOperaciones element : prospectoOperacioneslist) {
					 RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_LORANT","WS");
					 
					 listaID = getListDocumentos(element.getIdProsOper(),element.getRfc());
					 
					 tiempo.imprimirConTiempos();
				}
				
			} catch (SoapFaultClientException e) {
				System.out.println("VIVO: "+contratoDato);
			}
			
			try {
				for (DocumentumBean element : listaID) {
					RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_LORANT","WS");
					
					//expedientesManejador.eliminarExpediente(element.getId());
					contratoDato = "se elimino expediente de contrato: "+element.getContrato();
					System.out.println("ELIMINADO: "+contratoDato);
					
					tiempo.imprimirConTiempos();
				}
				
			} catch (SoapFaultClientException e) {
				System.out.println("VIVO: "+contratoDato);
			}


			log.info("fin....");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private List<DocumentumBean> getListDocumentos(Long idProsOper, String rfc) throws Exception {
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ?  ", "DOCUMENTUM_SOLICITUD_ACTIVO");
		String contrato = idProsOper.toString().trim(); 
		if (SiafaConstantes.ACTIVO.equals(catParametros.getValor())) {
			contrato =  idProsOper.toString().trim();	
			
		}
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
		
		List<DocumentumBean> lstDocum = expedientesManejador.consultarExpedientes(contrato,vwClientesProspecto.getRfc(),new CatUsuarios(SiafaConstantes.ID_SOPORTEPRO, "SOPORTEPRO"));
		
		Collections.sort(lstDocum);
		
		return lstDocum;
	}
	
	
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { 
				 "/applicationContext-business-test.xml"
				,"/applicationContext-logger.xml"
				,"/applicationContext-business.xml"
				,"/applicationContext-db.xml" };
	}
}
