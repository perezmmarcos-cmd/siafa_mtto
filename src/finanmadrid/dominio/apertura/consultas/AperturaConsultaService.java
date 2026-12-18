package finanmadrid.dominio.apertura.consultas;

import java.util.List;

import finanmadrid.beans.apertura.panelSolar.DatosAccionistasMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosCPersBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosExtranjeroPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesDosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesUnoPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosVehiculoPanelBean;
import finanmadrid.beans.apertura.subprime.DatosDocumentosAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosDocumentosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosEconomicosAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosEconomicosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosExtranjeroSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosGeneralesAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosGeneralesSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosLaboralesAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosLaboralesSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosRefPersonalesDosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosRefPersonalesUnoSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosVehiculoSubprimeBean;
import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AperturaConsultaService {

	
	/**
	 * 
	 * @param solicitudBean
	 * @param prescriptorBean
	 * @param clienteBean
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	 public List<SqlAperturaConsulta> consultarSolicitudes ( final SolicitudBean solicitudBean, final PrescriptorBean prescriptorBean, final ClienteBean clienteBean, final Long idUsuario,final boolean restringeOficina, int currentIndex, Integer pageSize) throws FinanMadridException;
	 
	 /**
	  * 
	  * @param solicitudBean
	  * @param prescriptorBean
	  * @param clienteBean
	  * @param idUsuario
	  * @param restringeOficina
	  * @return
	  * @throws FinanMadridException
	  */
	 public Integer contarConsultaSolicitudes ( final SolicitudBean solicitudBean, final PrescriptorBean prescriptorBean, final ClienteBean clienteBean, final Long idUsuario, final boolean restringeOficina) throws FinanMadridException;

	 /**
	  * 
	  * @param idProsOper
	  * @param idProveedor
	  * @throws FinanMadridException
	  */
	 public void guardarProveedorVehiculo(Long idProsOper, Long idProveedor) throws FinanMadridException;
	 
	 /**
	  * 
	  * @param idProsOper
	  * @param comboSituacionVivienda
	  * @param idRol
	  * @throws FinanMadridException
	  */
	 public void guardarSituacionVivienda(Long idProsOper, Long comboSituacionVivienda, Long idRol) throws FinanMadridException;

	 /**
	  * 
	  * @param idProsOper
	  * @param AntiguedadViviendaAnios
	  * @param antiguedadViviendaMeses
	  * @throws FinanMadridException
	  */
	 public void guardarAntiguedadViviendaTitular(Long idProsOper, Long AntiguedadViviendaAnios, Long antiguedadViviendaMeses) throws FinanMadridException;	
	 
	 /**
	  * 
	  * @param idProsOper
	  * @param AntiguedadViviendaAniosAval
	  * @param antiguedadViviendaMesesAval
	  * @throws FinanMadridException
	  */
	 public void guardarAntiguedadViviendaAval(Long idProsOper, Long AntiguedadViviendaAniosAval, Long antiguedadViviendaMesesAval) throws FinanMadridException;		
	 
	 /**
	  * 
	  * @param idProsOper
	  * @param comboRegimenFiscal
	  * @throws FinanMadridException
	  */
	 public void guardarRegimenFiscalFisicas(Long idProsOper, Long comboRegimenFiscal) throws FinanMadridException;
	
	 /**
	  * 
	  * @param idProsOper
	  * @param comboRegimenFiscal
	  * @throws FinanMadridException
	  */
	 public void guardarRegimenFiscalMorales(Long idProsOper, Long comboRegimenFiscal) throws FinanMadridException;

	 /**
	  * 
	  * @param idProsOper
	  * @param nombreCorto
	  * @throws FinanMadridException
	  */
	 public void guardarRazonSocialCorta(Long idProsOper, String nombreCorto) throws FinanMadridException;	
	 
	 /**
	  * 
	  * @param idProsOper
	  * @param txtCalleDomiFiscal
	  * @param cboCalleDomiFiscal
	  * @param cboColoniaDomiFiscal
	  * @param txtCPDomiFiscal
	  * @param cboCiudadDomiFiscal
	  * @param cboEstadoDomiFiscal
	  * @param txtNoExtDomiFiscal
	  * @param txtNoIntDomiFiscal
	  * @throws FinanMadridException
	  */
	 public void guardarDireccionFiscal(Long idProsOper, String txtCalleDomiFiscal, String cboCalleDomiFiscal, String cboColoniaDomiFiscal, String txtCPDomiFiscal,
				String cboCiudadDomiFiscal, String cboEstadoDomiFiscal,String txtNoExtDomiFiscal, String txtNoIntDomiFiscal) throws FinanMadridException;		

	 /**
	  * 
	  * @param idProsOper
	  * @param txtCalleDomiAval
	  * @param cboCalleDomiAval
	  * @param cboColoniaDomiAval
	  * @param txtCPDomiAval
	  * @param cboCiudadDomiAval
	  * @param cboEstadoDomiAval
	  * @param txtNoExtDomiAval
	  * @param txtNoIntDomiAval
	  * @throws FinanMadridException
	  */
	 public void guardarDireccionParticularAval(Long idProsOper, String txtCalleDomiAval, String cboCalleDomiAval, String cboColoniaDomiAval, String txtCPDomiAval,
				String cboCiudadDomiAval, String cboEstadoDomiAval,String txtNoExtDomiAval, String txtNoIntDomiAval) throws FinanMadridException;		

	 /**
	  * 
	  * @param idProsOper
	  * @param facturado
	  * @throws FinanMadridException
	  */
	 public void guardarAceptarFacturacion(Long idProsOper, String facturado) throws FinanMadridException;
	 
	 /**
	  * 
	  * @param idProsOper
	  * @throws FinanMadridException
	  */
	 public void eliminarAceptarFacturacion(Long idProsOper) throws FinanMadridException;

	 /**
	  * 
	  * @param idProsOper
	  * @param genero
	  * @throws FinanMadridException
	  */
	 public void guardarGeneroFisicasTitular(Long idProsOper, String genero) throws FinanMadridException;	

	 /**
	  * 
	  * @param idProsOper
	  * @param genero
	  * @throws FinanMadridException
	  */
	 public void guardarGeneroFisicasAval(Long idProsOper, String genero) throws FinanMadridException;	
	 
	 /**
	  * 
	  * @param idProsOper
	  * @param idNacimiento
	  * @param idRol
	  * @throws FinanMadridException
	  */
	 public void guardarLugarNacimiento(Long idProsOper, Long idNacimiento, Long idRol) throws FinanMadridException;	
	 
	/**
	 * 
	 * @param generales
	 * @param laborales
	 * @param economicos
	 * @param personalesUno
	 * @param personalesDos
	 * @param documentos
	 * @param vehiculo
	 * @param extranjero
	 * @param generalesAval
	 * @param laboralesAval
	 * @param economicosAval
	 * @param documentosAval
	 * @param activarAval
	 * @param activarExtranjero
	 * @return
	 * @throws FinanMadridException
	 */
	 public String[] guardarSolicitudParcialSubprime(final DatosGeneralesSubprimeBean generales, final DatosLaboralesSubprimeBean laborales
				, final DatosEconomicosSubprimeBean economicos, final DatosRefPersonalesUnoSubprimeBean personalesUno, final DatosRefPersonalesDosSubprimeBean personalesDos
				, final DatosDocumentosSubprimeBean documentos, final DatosVehiculoSubprimeBean vehiculo, final DatosExtranjeroSubprimeBean extranjero
				, final DatosGeneralesAvalSubprimeBean generalesAval, final DatosLaboralesAvalSubprimeBean laboralesAval
				, final DatosEconomicosAvalSubprimeBean economicosAval,final DatosDocumentosAvalSubprimeBean documentosAval,final Boolean activarAval,final Boolean activarExtranjero) throws FinanMadridException;
	 
	 /**
	  * 
	  * @param idProsOper
	  * @return
	  * @throws FinanMadridException
	  */
	 public Boolean consultarSolicitudSubprime(final Long idProsOper) throws FinanMadridException;
	 
	 /**
	  * 
	  * @param idProsOper
	  * @return
	  * @throws FinanMadridException
	  */
	 public Long consultarExistenciaSolicitudSubprime(final Long idProsOper) throws FinanMadridException;
	 
	 /**
	  * 
	  * @return
	  * @throws FinanMadridException
	  */
	 public Boolean consultarSubprimeEncendido() throws FinanMadridException;

	 /**
	  * 
	  * @param generales
	  * @param laborales
	  * @param economicos
	  * @param personalesUno
	  * @param personalesDos
	  * @param documentos
	  * @param vehiculo
	  * @param extranjero
	  * @param generalesAval
	  * @param laboralesAval
	  * @param economicosAval
	  * @param documentosAval
	  * @param activarAval
	  * @param activarExtranjero
	  * @return
	  * @throws FinanMadridException
	  */
	 public String[] guardarSolicitudPanelSolar(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
				, final DatosEconomicosPanelBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno, final DatosRefPersonalesDosPanelBean personalesDos
				, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
				, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval,final DatosDocumentosAvalPanelBean documentosAval,final Boolean activarAval,final Boolean activarExtranjero) throws FinanMadridException;
	 
	 
	/**
	 * 
	 * @param generales
	 * @param accionistas
	 * @param economicos
	 * @param documentos
	 * @param vehiculo
	 * @param generalesAval
	 * @param laboralesAval
	 * @param economicosAval
	 * @param documentosAval
	 * @param activarAval
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] guardarSolicitudPanelSolarMorales(
				  final DatosGeneralesMoralesPanelBean generales
				, final DatosAccionistasMoralesPanelBean accionistas
				, final DatosEconomicosMoralesPanelBean economicos
				, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo
				, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval, final DatosDocumentosAvalPanelBean documentosAval
				, final Boolean activarAval) 
						throws FinanMadridException ;
	
	
	
	
	/**
	 * 
	 * @param generales
	 * @param laborales
	 * @param economicos
	 * @param personalesUno
	 * @param personalesDos
	 * @param documentos
	 * @param vehiculo
	 * @param extranjero
	 * @param generalesAval
	 * @param laboralesAval
	 * @param economicosAval
	 * @param documentosAval
	 * @param activarAval
	 * @param activarExtranjero
	 * @return
	 * @throws FinanMadridException
	 */
	 public String[] guardarSolicitudLdAutoFisicas(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
				, final DatosEconomicosPanelBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno, final DatosRefPersonalesDosPanelBean personalesDos
				, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
				, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval,final DatosDocumentosAvalPanelBean documentosAval,final Boolean activarAval,final Boolean activarExtranjero) throws FinanMadridException;
	 
	 /**
		 * 
		 * @param generales
		 * @param laborales
		 * @param economicos
		 * @param personalesUno
		 * @param personalesDos
		 * @param documentos
		 * @param vehiculo
		 * @param extranjero
		 * @param generalesAval
		 * @param laboralesAval
		 * @param economicosAval
		 * @param documentosAval
		 * @param activarAval
		 * @param activarExtranjero
		 * @return
		 * @throws FinanMadridException
		 */
		 public String[] guardarSolicitudLdCpersFisicas(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
					, final DatosEconomicosCPersBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno, final DatosRefPersonalesDosPanelBean personalesDos
					, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
					, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
					, final DatosEconomicosAvalPanelBean economicosAval,final DatosDocumentosAvalPanelBean documentosAval,final Boolean activarAval,final Boolean activarExtranjero) throws FinanMadridException;
		 
		 
	/**
	 * 
	 * @param generales
	 * @param accionistas
	 * @param economicos
	 * @param documentos
	 * @param vehiculo
	 * @param generalesAval
	 * @param laboralesAval
	 * @param economicosAval
	 * @param documentosAval
	 * @param activarAval
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] guardarSolicitudLdAutoMorales(
				  final DatosGeneralesMoralesPanelBean generales
				, final DatosAccionistasMoralesPanelBean accionistas
				, final DatosEconomicosMoralesPanelBean economicos
				, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo
				, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval, final DatosDocumentosAvalPanelBean documentosAval
				, final Boolean activarAval) 
						throws FinanMadridException ;
	 
}

