package finanmadrid.test.seguros;

import java.util.List;

import org.fmm.dao.SiafaDAO;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService;
import finanmadrid.persistencia.filters.procesos.renovaciones.VencimientoCampaniaSqlFilter;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author MCHAVEZ
 * 
 */
public class VencimientoCampaniaTest extends AbstractDependencyInjectionSpringContextTests {

	private RenovacionesSegurosService renovacionesSegurosManejador = (RenovacionesSegurosService) getApplicationContext().getBean("renovacionesSegurosManejador");
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private SiafaDAO siafaDAO = (SiafaDAO) getApplicationContext().getBean("siafaDAO");
	
	
	@SuppressWarnings("unchecked")
	@Test
	public void testVencimientoCampania() {
		try {
			VencimientoCampaniaSqlFilter filter = new VencimientoCampaniaSqlFilter(Long.parseLong("15"));
			List <FmatfTSeguimientoRenSeg> list = (List<FmatfTSeguimientoRenSeg>) filterService.findBySqlFilter(filter);
			
			for(FmatfTSeguimientoRenSeg elemento : list){
				FmatfTSeguimientoRenSeg renSeg = new FmatfTSeguimientoRenSeg();
				renSeg = elemento;
				
				if(elemento.getIdContactado() != null){
					if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento().equals(1L)){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento().equals(2L)){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento().equals(1L)){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento().equals(2L)){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento() == null){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento() == null){
						renSeg.setIdStatusEfectivo(2L);
					}else if(elemento.getIdContactado().equals(1L) && elemento.getIdEstatusSeguimiento().equals(2L)){
						renSeg.setIdStatusEfectivo(1L);
					}
					siafaDAO.guardar(renSeg);
				}else{
					// Cuando no tiene registro en Contactado 
					renSeg.setIdStatusEfectivo(2L);
					siafaDAO.guardar(renSeg);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] {"/applicationContext-business-test.xml", "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}


}
