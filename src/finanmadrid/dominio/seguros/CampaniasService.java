package finanmadrid.dominio.seguros;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.consulta.ResultadosCampaniaTelefonicaForm;
import finanmadrid.persistencia.pojo.FmatfTCatTipoContacto;
import finanmadrid.persistencia.pojo.SQLConsultaRenovaSeguimiento;
import finanmadrid.persistencia.pojo.SqlResultadoCampaniaTelefonica;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;

public interface CampaniasService {	
	
	List<FmatfTCatTipoContacto> consultaTipoContacto(String id)
			throws FinanMadridException;

	List<ClaveDescripcion> consultarCatalogoContactado()
			throws FinanMadridException;

	List<ClaveDescripcion> consultarCatalogoTipoContacto(Long id)
			throws FinanMadridException;

	List<ClaveDescripcion> consultarCatalogoEstatus()
			throws FinanMadridException;

	List<ClaveDescripcion> consultarCatalogoMotivos(Long id)
			throws FinanMadridException;
	
	public int guardaDetalle(FmatfTSeguimientoRenSeg reg ) throws FinanMadridException ;

	public FmatfTSeguimientoRenSeg consultaDetalle(String idPoliza) throws FinanMadridException ;
	
	public List<SqlResultadoCampaniaTelefonica> consultarResultadoCampania(ResultadosCampaniaTelefonicaForm form) throws FinanMadridException ;

	public List<SQLConsultaRenovaSeguimiento> consultaNuevos(String paterno, String materno, String nombre, String rfc,String contrato, String razonSocial)throws FinanMadridException;
}
