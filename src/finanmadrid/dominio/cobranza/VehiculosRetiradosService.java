package finanmadrid.dominio.cobranza;

import java.util.List;

import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.VehiculosRetiradosForm;
import finanmadrid.persistencia.pojo.SqlVehiculosRetirados;

public interface VehiculosRetiradosService extends SiafaService 
{	
	//public void cargarBean(VehiculosRetiradosForm vehiculosRetiradosForm)throws FinanMadridException;
	//public void cargarDetalle(VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException;
	public void loadFields(VehiculosRetiradosForm vehiculosRetiradosForm)throws FinanMadridException;
	public void cargaDato(final Long idOper,VehiculosRetiradosForm vehiculosRetiradosForm )throws FinanMadridException;
	public void chLsts(VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException;
	public List<SqlVehiculosRetirados> consultarVehiculosRetirados(VehiculosRetiradosBean operadorBean, VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException;
	public void guardarEstatusRetirados(final Long idOper, VehiculosRetiradosForm vehiculosRetiradosForm ) throws FinanMadridException;
	public void deleteGara(Long idOper) throws FinanMadridException;
	
}
