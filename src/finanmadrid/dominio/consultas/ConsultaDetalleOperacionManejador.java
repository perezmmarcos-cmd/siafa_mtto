package finanmadrid.dominio.consultas;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;
import finanmadrid.beans.apertura.panelSolar.DatosAccionistasMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosCPersBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesDosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesUnoPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosVehiculoPanelBean;
import finanmadrid.beans.panelSolar.MasivoLdAutoFisicasBean;
import finanmadrid.beans.panelSolar.MasivoLdAutoMoralesBean;
import finanmadrid.beans.panelSolar.MasivoLdCpersFisicasBean;
import finanmadrid.beans.panelSolar.MasivoPanelSolarBean;
import finanmadrid.beans.panelSolar.MasivoPanelSolarMoralesBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.consultas.AperturaConsultaService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.panelSolar.MasivoLdAutoFisicasValidador;
import finanmadrid.dominio.panelSolar.MasivoLdAutoMoralesValidador;
import finanmadrid.dominio.panelSolar.MasivoLdCpersFisicasValidador;
import finanmadrid.dominio.panelSolar.MasivoPanelSolarMoralesValidador;
import finanmadrid.dominio.panelSolar.MasivoPanelSolarValidador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.consultas.DatosCobranzaSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosCotizacionSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionCATSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionCotizacionSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionDomicilioSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionFinanciamientoSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionIncidenciasSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionSaldoNoDevengadoSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionSaldosImpagadosSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionTablaAmortizacionSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosOperacionTipoPlanSqlFilter;
import finanmadrid.persistencia.filters.consultas.MontosAccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.Campana;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.SqlCobranza;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCAT;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.SqlDatosOperacionSaldosImpagados;
import finanmadrid.persistencia.pojo.SqlDetalle;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ConsultaDetalleOperacionManejador extends SiafaManejador implements ConsultaDetalleOperacionService {
	private static final Log log = LogFactory.getLog(ConsultaDetalleOperacionManejador.class);
	
	private FilterService filterService;
	private LectorExcel<MasivoPanelSolarBean> lectorExcelPanelSolar;	
	private ArchivosService archivosManejador;
	private AperturaConsultaService aperturaConsultaManejador;
	private LectorExcel<MasivoPanelSolarMoralesBean> lectorExcelPanelSolarMorales;
	private LectorExcel<MasivoLdAutoMoralesBean> lectorExcelLdAutoMorales;
	private LectorExcel<MasivoLdAutoFisicasBean> lectorExcelLdAutoFisicas;
	private LectorExcel<MasivoLdCpersFisicasBean> lectorExcelLdCpersoFisicas;
	
	public void guardarAutoMoralesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoLdAutoMoralesBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelLdAutoMorales.leerExcelCobranza(ArchivosExcelHoja.MASIVO_AUTO_LD_MORALES,nombreArchivo, contenido, MasivoLdAutoMoralesBean.class, idUsuario, bitacora, new MasivoLdAutoMoralesValidador<MasivoLdAutoMoralesBean>(getSiafaDAO(), filterService,"MASIVO_LD"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoLdAutoMoralesBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
						DatosGeneralesMoralesPanelBean datosGeneralesMoralesPanelBean = new DatosGeneralesMoralesPanelBean();
						DatosEconomicosMoralesPanelBean datosEconomicosMoralesPanelBean = new DatosEconomicosMoralesPanelBean();
						DatosAccionistasMoralesPanelBean datosAccionistasMoralesPanelBean = new DatosAccionistasMoralesPanelBean();
						DatosDocumentosPanelBean datosDocumentosPanelBean = new DatosDocumentosPanelBean();
						DatosVehiculoPanelBean datosVehiculoPanelBean = new DatosVehiculoPanelBean();
						
						DatosGeneralesAvalPanelBean datosGeneralesAvalPanelBean = new DatosGeneralesAvalPanelBean();
						DatosLaboralesAvalPanelBean datosLaboralesAvalPanelBean = new DatosLaboralesAvalPanelBean();
						DatosEconomicosAvalPanelBean datosEconomicosAvalPanelBean = new DatosEconomicosAvalPanelBean();
						DatosDocumentosAvalPanelBean datosDocumentosAvalPanelBean = new DatosDocumentosAvalPanelBean();
						

						// ================== DATOS GENERALES ==================
						datosGeneralesMoralesPanelBean.setRazonSocial(element.getRazonSocial());
						datosGeneralesMoralesPanelBean.setRfc(element.getRfc());
						datosGeneralesMoralesPanelBean.setIdDatosPerNivel(element.getIdDatosPerNivel());
						datosGeneralesMoralesPanelBean.setEmail(element.getEmail());
						datosGeneralesMoralesPanelBean.setPaginaWeb(element.getPaginaWeb());
						datosGeneralesMoralesPanelBean.setLd(element.getLd());
						datosGeneralesMoralesPanelBean.setCveTipoCalle(element.getCveTipoCalle());
						datosGeneralesMoralesPanelBean.setNombreCalle(element.getNombreCalle());
						datosGeneralesMoralesPanelBean.setNumExterno(element.getNumExterno());
						datosGeneralesMoralesPanelBean.setNumInterno(element.getNumInterno());
						datosGeneralesMoralesPanelBean.setIdTiposDomicilios(element.getIdTiposDomicilios());
						datosGeneralesMoralesPanelBean.setClaveCodigoPostal(element.getClaveCodigoPostal());
						datosGeneralesMoralesPanelBean.setClaveEstado(element.getClaveEstado());
						datosGeneralesMoralesPanelBean.setClaveCiudad(element.getClaveCiudad());
						datosGeneralesMoralesPanelBean.setClaveColonia(element.getClaveColonia());
						datosGeneralesMoralesPanelBean.setLadaCelular(element.getLadaCelular());
						datosGeneralesMoralesPanelBean.setCelularNumero(element.getCelularNumero());
						datosGeneralesMoralesPanelBean.setTarifa(element.getTasa());
						datosGeneralesMoralesPanelBean.setPlazoOriginal(element.getPlazoOriginal());
						datosGeneralesMoralesPanelBean.setPlazoNuevo(element.getPlazoNuevo());
						datosGeneralesMoralesPanelBean.setSeguroAuto(element.getSeguroAuto());
						datosGeneralesMoralesPanelBean.setImporteFinanciarOriginal(element.getImporteFinanciarOriginal());
						datosGeneralesMoralesPanelBean.setAseguradoraAuto(element.getAseguradoraAuto());
						datosGeneralesMoralesPanelBean.setCatOrigen(element.getCatOrigen());
						datosGeneralesMoralesPanelBean.setMensualidadOrigen(element.getMensualidadOrigen());
						datosGeneralesMoralesPanelBean.setValorVehiculo(element.getValorVehiculo());
						datosGeneralesMoralesPanelBean.setImporteFinanciarNuevo(element.getImporteFinanciarNuevo());
						datosGeneralesMoralesPanelBean.setFechaFirma(element.getFechaFirma());
						// ================== DATOS ECONOMICAS ==================
						datosEconomicosMoralesPanelBean.setRepresentanteLegal(element.getRepresentanteLegal());
						datosEconomicosMoralesPanelBean.setRfcRepresentanteLegal(element.getRfcRepresentanteLegal());
						datosEconomicosMoralesPanelBean.setEscrituraPublica(element.getEscrituraPublica());
						datosEconomicosMoralesPanelBean.setFechaEscrituraPublica(Parser.mkDate(element.getFechaEscrituraPublica()));
						datosEconomicosMoralesPanelBean.setNumNotario(element.getNumNotario());
						datosEconomicosMoralesPanelBean.setNombreNotario(element.getNombreNotario());
						datosEconomicosMoralesPanelBean.setFolioMercantil(element.getFolioMercantil());
						datosEconomicosMoralesPanelBean.setEscrituraPoderes(element.getEscrituraPoderes());
						datosEconomicosMoralesPanelBean.setFechaEscrituraPoderes(Parser.mkDate(element.getFechaEscrituraPoderes()));
						datosEconomicosMoralesPanelBean.setNumNotarioPoderes(element.getNumNotarioPoderes());
						datosEconomicosMoralesPanelBean.setNombreNotarioPoderes(element.getNombreNotarioPoderes());
						datosEconomicosMoralesPanelBean.setFolioPoderes(element.getFolioPoderes());
						datosEconomicosMoralesPanelBean.setRazonSocialCorta(element.getRazonSocialCorta());
						datosEconomicosMoralesPanelBean.setNumEmpleados(element.getNumEmpleados());
						datosEconomicosMoralesPanelBean.setActivo(element.getActivo());
						datosEconomicosMoralesPanelBean.setPasivo(element.getPasivo());
						datosEconomicosMoralesPanelBean.setDeudores(element.getDeudores());
						datosEconomicosMoralesPanelBean.setAcredores(element.getAcredores());
						datosEconomicosMoralesPanelBean.setCapitalSocial(element.getCapitalSocial());
						datosEconomicosMoralesPanelBean.setCapitalContable(element.getCapitalContable());
						datosEconomicosMoralesPanelBean.setFacturacionUltimoMes(element.getFacturacionUltimoMes());
						datosEconomicosMoralesPanelBean.setFacturacionUltimoEjercicio(element.getFacturacionUltimoEjercicio());
						datosEconomicosMoralesPanelBean.setUtilidadUltimoEjercicio(element.getUtilidadUltimoEjercicio());
						datosEconomicosMoralesPanelBean.setOtrosPasivos(element.getOtrosPasivos());
						datosEconomicosMoralesPanelBean.setProveedores(element.getProveedores());
						datosEconomicosMoralesPanelBean.setPasivoCortoPlazo(element.getPasivoCortoPlazo());
						datosEconomicosMoralesPanelBean.setPasivoLargoPlazo(element.getPasivoLargoPlazo());
						datosEconomicosMoralesPanelBean.setActivoFijo(element.getActivoFijo());
						datosEconomicosMoralesPanelBean.setActivoCirculante(element.getActivoCirculante());
						datosEconomicosMoralesPanelBean.setIdOrigenRecursos(element.getIdOrigenRecursos());
						datosEconomicosMoralesPanelBean.setDescripcionOrigenRecursos(element.getDescripcionOrigenRecursos());
						datosEconomicosMoralesPanelBean.setDetalleOrigenOtros(element.getDetalleOrigenOtros());
						datosEconomicosMoralesPanelBean.setUtilidadOperativaActual(element.getUtilidadOperativaActual());
						datosEconomicosMoralesPanelBean.setUtilidadOperativaAnterior(element.getUtilidadOperativaAnterior());
						datosEconomicosMoralesPanelBean.setEbitda(element.getEbitda());
						datosEconomicosMoralesPanelBean.setBancosCortoPlazo(element.getBancosCortoPlazo());
						datosEconomicosMoralesPanelBean.setFilialesCortoPlazo(element.getFilialesCortoPlazo());
						datosEconomicosMoralesPanelBean.setBancosLargoPlazo(element.getBancosLargoPlazo());
						datosEconomicosMoralesPanelBean.setFilialesLargoPlazo(element.getFilialesLargoPlazo());
						datosEconomicosMoralesPanelBean.setValorCapacidadPago(element.getValorCapacidadPago());

						// ================== DATOS ACCIONISTAS ==================
//						datosAccionistasMoralesPanelBean.setCveRelacionComercial(element.getCveRelacionComercial());
//						datosAccionistasMoralesPanelBean.setRazonSocialRefComercial(element.getRazonSocialRefComercial());
						datosAccionistasMoralesPanelBean.setPaternoAccionista(element.getPaternoAccionista());
						datosAccionistasMoralesPanelBean.setMaternoAccionista(element.getMaternoAccionista());
						datosAccionistasMoralesPanelBean.setFechaNacimientoAccionista(Parser.mkDate(element.getFechaNacimientoAccionista()));
						datosAccionistasMoralesPanelBean.setRfcAccionista(element.getRfcAccionista());
						datosAccionistasMoralesPanelBean.setNombreAccionista(element.getNombreAccionista());
						datosAccionistasMoralesPanelBean.setCargoPublico(element.getCargoPublico());
						datosAccionistasMoralesPanelBean.setParticipacionPorcentaje(element.getParticipacionPorcentaje());
						datosAccionistasMoralesPanelBean.setParticipacionMonto(element.getParticipacionMonto());

						// ================== DOCUMENTOS ==================
						datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDate(element.getFechaExpiracion()));
						datosDocumentosPanelBean.setIdDocumento(element.getIdDocumento());
						datosDocumentosPanelBean.setNumeroIdentificacion(element.getNumeroIdentificacion());

						// ================== DATOS DEL VEHÍCULO ==================
						datosVehiculoPanelBean.setNuevoUsado(element.getNuevoUsado());
						
						// ========================= GENERALES AVAL =========================
						datosGeneralesAvalPanelBean.setAntiguedadAniosAval(element.getAntiguedadAniosAval());
						datosGeneralesAvalPanelBean.setAntiguedadMesesAval(element.getAntiguedadMesesAval());
						datosGeneralesAvalPanelBean.setCargoAval(element.getCargoAval());
						datosGeneralesAvalPanelBean.setCelularNumeroAval(element.getCelularNumeroAval());
						datosGeneralesAvalPanelBean.setClaveCiudadAval(element.getClaveCiudadAval());
						datosGeneralesAvalPanelBean.setClaveCodigoPostalAval(element.getClaveCodigoPostalAval());
						datosGeneralesAvalPanelBean.setClaveColoniaAval(element.getClaveColoniaAval());
						datosGeneralesAvalPanelBean.setClaveEstadoAval(element.getClaveEstadoAval());
						datosGeneralesAvalPanelBean.setCurpAval(element.getCurpAval());
						datosGeneralesAvalPanelBean.setCveEdoCivilAval(element.getCveEdoCivilAval());
						datosGeneralesAvalPanelBean.setCveEstadoAval(element.getCveEstadoAval());
						datosGeneralesAvalPanelBean.setCveGradoEstudiosAval(element.getCveGradoEstudiosAval());
						datosGeneralesAvalPanelBean.setCveNacionalidadAval(element.getCveNacionalidadAval());
						datosGeneralesAvalPanelBean.setCveParentescoAval(element.getCveParentescoAval());
						datosGeneralesAvalPanelBean.setCveTipoCalleAval(element.getCveTipoCalleAval());
						datosGeneralesAvalPanelBean.setCveViviendaAval(element.getCveViviendaAval());
						datosGeneralesAvalPanelBean.setDependienteAval(element.getDependienteAval());
						datosGeneralesAvalPanelBean.setEmailAval(element.getEmailAval());
						datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));
						datosGeneralesAvalPanelBean.setIdTiposDomiciliosAval(element.getIdTiposDomiciliosAval());
						datosGeneralesAvalPanelBean.setLadaCelularAval(element.getLadaCelularAval());
						datosGeneralesAvalPanelBean.setMaternoAval(element.getMaternoAval());
						datosGeneralesAvalPanelBean.setNombreAval(element.getNombreAval());
						datosGeneralesAvalPanelBean.setNombreCalleAval(element.getNombreCalleAval());
						datosGeneralesAvalPanelBean.setNumExternoAval(element.getNumExternoAval());
						datosGeneralesAvalPanelBean.setNumInternoAval(element.getNumInternoAval());
						datosGeneralesAvalPanelBean.setOcupadoCargoSiNoAval(element.getOcupadoCargoSiNoAval());
						datosGeneralesAvalPanelBean.setPaternoAval(element.getPaternoAval());
						datosGeneralesAvalPanelBean.setRfcAval(element.getRfcAval());
						datosGeneralesAvalPanelBean.setSexoAval(element.getSexoAval());

						// ========================= LABORALES AVAL =========================
						datosLaboralesAvalPanelBean.setActividadPrincipalAval(element.getActividadPrincipalAval());
						datosLaboralesAvalPanelBean.setAntiguedadAniosLaboralesAval(element.getAntiguedadAniosLaboralesAval());
						datosLaboralesAvalPanelBean.setAntiguedadMesesLaboralesAval(element.getAntiguedadMesesLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveCiudadLaboralesAval(element.getClaveCiudadLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveCodigoPostalLaboralesAval(element.getClaveCodigoPostalLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveColoniaLaboralesAval(element.getClaveColoniaLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveEstadoLaboralesAval(element.getClaveEstadoLaboralesAval());
						datosLaboralesAvalPanelBean.setCveActividadAval(element.getCveActividadAval());
						datosLaboralesAvalPanelBean.setCveContratoAval(element.getCveContratoAval());
						datosLaboralesAvalPanelBean.setCveProfesionAval(element.getCveProfesionAval());
						datosLaboralesAvalPanelBean.setCveTipoCalleLaboralesAval(element.getCveTipoCalleLaboralesAval());
						datosLaboralesAvalPanelBean.setEmailAval(element.getEmailAval());
						datosLaboralesAvalPanelBean.setEmpresaAval(element.getEmpresaAval());
						datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));
						datosLaboralesAvalPanelBean.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbvAval());
						datosLaboralesAvalPanelBean.setIdCatSectorEmpresaAval(element.getIdCatSectorEmpresaAval());
						datosLaboralesAvalPanelBean.setIdClienteEmpleadoAval(element.getIdClienteEmpleadoAval());
						datosLaboralesAvalPanelBean.setIdEmpleoInegiAval(element.getIdEmpleoInegiAval());
						datosLaboralesAvalPanelBean.setIdRegimenFiscalAval(element.getIdRegimenFiscalAval());
						datosLaboralesAvalPanelBean.setInicioLaboralAval(Parser.mkDate(element.getInicioLaboralAval()));
						datosLaboralesAvalPanelBean.setLadaOficinaAval(element.getLadaOficinaAval());
						datosLaboralesAvalPanelBean.setNombreCalleLaboralesAval(element.getNombreCalleLaboralesAval());
						datosLaboralesAvalPanelBean.setNumExternoLaboralesAval(element.getNumExternoLaboralesAval());
						datosLaboralesAvalPanelBean.setNumInternoLaboralesAval(element.getNumInternoLaboralesAval());
						datosLaboralesAvalPanelBean.setOficinaExtAval(element.getOficinaExtAval());
						datosLaboralesAvalPanelBean.setOficinaNumeroAval(element.getOficinaNumeroAval());
						datosLaboralesAvalPanelBean.setPuestoAval(element.getPuestoAval());

						// ========================= ECONÓMICOS AVAL =========================
						datosEconomicosAvalPanelBean.setBrutoAval(element.getBrutoAval());
						datosEconomicosAvalPanelBean.setConceptoOtrosIngresosAval(element.getConceptoOtrosIngresosAval());
						datosEconomicosAvalPanelBean.setConceptoVariableAval(element.getConceptoVariableAval());
						datosEconomicosAvalPanelBean.setEfirmaAval(element.getEfirmaAval());
						datosEconomicosAvalPanelBean.setEgresoAlquilerHipotecaAval(element.getEgresoAlquilerHipotecaAval());
						datosEconomicosAvalPanelBean.setEgresoMensualFijoAval(element.getEgresoMensualFijoAval());
						datosEconomicosAvalPanelBean.setIdOrigenRecursosAval(element.getIdOrigenRecursosAval());
						datosEconomicosAvalPanelBean.setNetoAval(element.getNetoAval());
						datosEconomicosAvalPanelBean.setOtrosIngresosAval(element.getOtrosIngresosAval());
						datosEconomicosAvalPanelBean.setValorPatrimonioAval(element.getValorPatrimonioAval());
						datosEconomicosAvalPanelBean.setValorPatrimonioDescripcionAval(element.getValorPatrimonioDescripcionAval());
						datosEconomicosAvalPanelBean.setVariableAval(element.getVariableAval());
						datosEconomicosAvalPanelBean.setVehiculoPropioAval(element.getVehiculoPropioAval());
						datosEconomicosAvalPanelBean.setVehiculoPropioDescripcionAval(element.getVehiculoPropioDescripcionAval());

						// ========================= DOCUMENTOS AVAL =========================
						datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));
						datosDocumentosAvalPanelBean.setIdDocumentoAval(element.getIdDocumentoAval());
						datosDocumentosAvalPanelBean.setNumeroIdentificacionAval(element.getNumeroIdentificacionAval());
						
						
						Boolean determinaAval = false;
						if(datosGeneralesAvalPanelBean.getPaternoAval() != null) {
							if(!"".equals(datosGeneralesAvalPanelBean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						
						aperturaConsultaManejador.guardarSolicitudLdAutoMorales
						(
								  datosGeneralesMoralesPanelBean
								, datosAccionistasMoralesPanelBean
								, datosEconomicosMoralesPanelBean
								, datosDocumentosPanelBean
								, datosVehiculoPanelBean
								, datosGeneralesAvalPanelBean
								, datosLaboralesAvalPanelBean
								, datosEconomicosAvalPanelBean
								, datosDocumentosAvalPanelBean
								, determinaAval
								);
							
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	public void guardarCredPersonalesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoLdCpersFisicasBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
//				list = lectorExcelLdAutoMorales.leerExcelCobranza(ArchivosExcelHoja.MASIVO_AUTO_LD_MORALES,nombreArchivo, contenido, MasivoLdAutoMoralesBean.class, idUsuario, 
//						bitacora, new MasivoLdAutoMoralesValidador<MasivoLdAutoMoralesBean>(getSiafaDAO(), filterService,"MASIVO_LD"));
				
				list = lectorExcelLdCpersoFisicas.leerExcelCobranza(ArchivosExcelHoja.MASIVO_CPERS_LD_FISICAS,nombreArchivo, contenido, MasivoLdCpersFisicasBean.class, idUsuario, 
						bitacora, new MasivoLdCpersFisicasValidador<MasivoLdCpersFisicasBean>(getSiafaDAO(), filterService,"MASIVO_LD"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoLdCpersFisicasBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
						System.out.println("");
						
						DatosGeneralesPanelBean datosGeneralesPanelBean = new DatosGeneralesPanelBean();
						DatosLaboralesPanelBean datosLaboralesPanelBean = new DatosLaboralesPanelBean();
						DatosEconomicosCPersBean datosEconomicosCPersBean = new DatosEconomicosCPersBean();
						DatosDocumentosPanelBean datosDocumentosPanelBean = new DatosDocumentosPanelBean();
						DatosRefPersonalesUnoPanelBean datosRefPersonalesUnoPanelBean = new DatosRefPersonalesUnoPanelBean();
						DatosRefPersonalesDosPanelBean datosRefPersonalesDosPanelBean = new DatosRefPersonalesDosPanelBean();
						DatosVehiculoPanelBean datosVehiculoPanelBean = new DatosVehiculoPanelBean();
						
						
						DatosGeneralesAvalPanelBean datosGeneralesAvalPanelBean = new DatosGeneralesAvalPanelBean();
						DatosLaboralesAvalPanelBean datosLaboralesAvalPanelBean = new DatosLaboralesAvalPanelBean();
						DatosEconomicosAvalPanelBean datosEconomicosAvalPanelBean = new DatosEconomicosAvalPanelBean();
						DatosDocumentosAvalPanelBean datosDocumentosAvalPanelBean = new DatosDocumentosAvalPanelBean();
						

						// ========================= GENERALES AVAL =========================
											datosGeneralesAvalPanelBean.setAntiguedadAniosAval(element.getAntiguedadAniosAval());
											datosGeneralesAvalPanelBean.setAntiguedadMesesAval(element.getAntiguedadMesesAval());
											datosGeneralesAvalPanelBean.setCargoAval(element.getCargoAval());
											datosGeneralesAvalPanelBean.setCelularNumeroAval(element.getCelularNumeroAval());
											datosGeneralesAvalPanelBean.setClaveCiudadAval(element.getClaveCiudadAval());
											datosGeneralesAvalPanelBean.setClaveCodigoPostalAval(element.getClaveCodigoPostalAval());
											datosGeneralesAvalPanelBean.setClaveColoniaAval(element.getClaveColoniaAval());
											datosGeneralesAvalPanelBean.setClaveEstadoAval(element.getClaveEstadoAval());
											datosGeneralesAvalPanelBean.setCurpAval(element.getCurpAval());
											datosGeneralesAvalPanelBean.setCveEdoCivilAval(element.getCveEdoCivilAval());
											datosGeneralesAvalPanelBean.setCveEstadoAval(element.getCveEstadoAval());
											datosGeneralesAvalPanelBean.setCveGradoEstudiosAval(element.getCveGradoEstudiosAval());
											datosGeneralesAvalPanelBean.setCveNacionalidadAval(element.getCveNacionalidadAval());
											datosGeneralesAvalPanelBean.setCveParentescoAval(element.getCveParentescoAval());
											datosGeneralesAvalPanelBean.setCveTipoCalleAval(element.getCveTipoCalleAval());
											datosGeneralesAvalPanelBean.setCveViviendaAval(element.getCveViviendaAval());
											datosGeneralesAvalPanelBean.setDependienteAval(element.getDependienteAval());
											datosGeneralesAvalPanelBean.setEmailAval(element.getEmailAval());
											
											if(element.getFechaNacimientoAval().contains(":00:00")) {
												datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDateCompleto(element.getFechaNacimientoAval()));
											}else {
												datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));	
											}
											
//											datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));
											
											datosGeneralesAvalPanelBean.setIdTiposDomiciliosAval(element.getIdTiposDomiciliosAval());
											datosGeneralesAvalPanelBean.setLadaCelularAval(element.getLadaCelularAval());
											datosGeneralesAvalPanelBean.setMaternoAval(element.getMaternoAval());
											datosGeneralesAvalPanelBean.setNombreAval(element.getNombreAval());
											datosGeneralesAvalPanelBean.setNombreCalleAval(element.getNombreCalleAval());
											datosGeneralesAvalPanelBean.setNumExternoAval(element.getNumExternoAval());
											datosGeneralesAvalPanelBean.setNumInternoAval(element.getNumInternoAval());
											datosGeneralesAvalPanelBean.setOcupadoCargoSiNoAval(element.getOcupadoCargoSiNoAval());
											datosGeneralesAvalPanelBean.setPaternoAval(element.getPaternoAval());
											datosGeneralesAvalPanelBean.setRfcAval(element.getRfcAval());
											datosGeneralesAvalPanelBean.setSexoAval(element.getSexoAval());

											// ========================= LABORALES AVAL =========================
											datosLaboralesAvalPanelBean.setActividadPrincipalAval(element.getActividadPrincipalAval());
											datosLaboralesAvalPanelBean.setAntiguedadAniosLaboralesAval(element.getAntiguedadAniosLaboralesAval());
											datosLaboralesAvalPanelBean.setAntiguedadMesesLaboralesAval(element.getAntiguedadMesesLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCiudadLaboralesAval(element.getClaveCiudadLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCodigoPostalLaboralesAval(element.getClaveCodigoPostalLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveColoniaLaboralesAval(element.getClaveColoniaLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveEstadoLaboralesAval(element.getClaveEstadoLaboralesAval());
											datosLaboralesAvalPanelBean.setCveActividadAval(element.getCveActividadAval());
											datosLaboralesAvalPanelBean.setCveContratoAval(element.getCveContratoAval());
											datosLaboralesAvalPanelBean.setCveProfesionAval(element.getCveProfesionAval());
											datosLaboralesAvalPanelBean.setCveTipoCalleLaboralesAval(element.getCveTipoCalleLaboralesAval());
											// Nota: el setter es setEmailAval; uso el getter homónimo.
											datosLaboralesAvalPanelBean.setEmailAval(element.getEmailAval());
											datosLaboralesAvalPanelBean.setEmpresaAval(element.getEmpresaAval());
											
											if(element.getFechaContratoActualAval().contains(":00:00")) {
												datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDateCompleto(element.getFechaContratoActualAval()));
											}else {
												datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));	
											}
//											datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));
											
											datosLaboralesAvalPanelBean.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbvAval());
											datosLaboralesAvalPanelBean.setIdCatSectorEmpresaAval(element.getIdCatSectorEmpresaAval());
											datosLaboralesAvalPanelBean.setIdClienteEmpleadoAval(element.getIdClienteEmpleadoAval());
											datosLaboralesAvalPanelBean.setIdEmpleoInegiAval(element.getIdEmpleoInegiAval());
											datosLaboralesAvalPanelBean.setIdRegimenFiscalAval(element.getIdRegimenFiscalAval());
											datosLaboralesAvalPanelBean.setInicioLaboralAval(Parser.mkDate(element.getInicioLaboralAval()));
											datosLaboralesAvalPanelBean.setLadaOficinaAval(element.getLadaOficinaAval());
											datosLaboralesAvalPanelBean.setNombreCalleLaboralesAval(element.getNombreCalleLaboralesAval());
											datosLaboralesAvalPanelBean.setNumExternoLaboralesAval(element.getNumExternoLaboralesAval());
											datosLaboralesAvalPanelBean.setNumInternoLaboralesAval(element.getNumInternoLaboralesAval());
											datosLaboralesAvalPanelBean.setOficinaExtAval(element.getOficinaExtAval());
											datosLaboralesAvalPanelBean.setOficinaNumeroAval(element.getOficinaNumeroAval());
											datosLaboralesAvalPanelBean.setPuestoAval(element.getPuestoAval());

											// ========================= ECONÓMICOS AVAL =========================
											datosEconomicosAvalPanelBean.setBrutoAval(element.getBrutoAval());
											datosEconomicosAvalPanelBean.setConceptoOtrosIngresosAval(element.getConceptoOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setConceptoVariableAval(element.getConceptoVariableAval());
											datosEconomicosAvalPanelBean.setEfirmaAval(element.getEfirmaAval());
											datosEconomicosAvalPanelBean.setEgresoAlquilerHipotecaAval(element.getEgresoAlquilerHipotecaAval());
											datosEconomicosAvalPanelBean.setEgresoMensualFijoAval(element.getEgresoMensualFijoAval());
											datosEconomicosAvalPanelBean.setIdOrigenRecursosAval(element.getIdOrigenRecursosAval());
											datosEconomicosAvalPanelBean.setNetoAval(element.getNetoAval());
											datosEconomicosAvalPanelBean.setOtrosIngresosAval(element.getOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioAval(element.getValorPatrimonioAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioDescripcionAval(element.getValorPatrimonioDescripcionAval());
											datosEconomicosAvalPanelBean.setVariableAval(element.getVariableAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioAval(element.getVehiculoPropioAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioDescripcionAval(element.getVehiculoPropioDescripcionAval());

											// ========================= DOCUMENTOS AVAL =========================
											if(element.getFechaExpiracionAval().contains(":00:00")) {
												datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDateCompleto(element.getFechaExpiracionAval()));
											}else {
												datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));	
											}
//											datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));
											
											datosDocumentosAvalPanelBean.setIdDocumentoAval(element.getIdDocumentoAval());
											datosDocumentosAvalPanelBean.setNumeroIdentificacionAval(element.getNumeroIdentificacionAval());

						
						// ================== DATOS GENERALES ==================
						datosGeneralesPanelBean.setAntiguedadAnios(element.getAntiguedadAnios());
						datosGeneralesPanelBean.setAntiguedadMeses(element.getAntiguedadMeses());
						datosGeneralesPanelBean.setAseguradoraAuto(element.getAseguradoraAuto());
						//datosGeneralesPanelBean.setAsistenciaFuneraria(element.getAsistenciaFuneraria());
						//datosGeneralesPanelBean.setAsistenciaIntegral(element.getAsistenciaIntegral());
						//datosGeneralesPanelBean.setCarCover(element.getCarCover());
						datosGeneralesPanelBean.setCargo(element.getCargo());
						datosGeneralesPanelBean.setCatOrigen(element.getCatOrigen());
						datosGeneralesPanelBean.setCelularNumero(element.getCelularNumero());
						//datosGeneralesPanelBean.setCeroDeducible(element.getCeroDeducible());
						datosGeneralesPanelBean.setClaveCiudad(element.getClaveCiudad());
						datosGeneralesPanelBean.setClaveCodigoPostal(element.getClaveCodigoPostal());
						datosGeneralesPanelBean.setClaveColonia(element.getClaveColonia());
						datosGeneralesPanelBean.setClaveEstado(element.getClaveEstado());
						datosGeneralesPanelBean.setCurp(element.getCurp());
						datosGeneralesPanelBean.setCveEdoCivil(element.getCveEdoCivil());
						datosGeneralesPanelBean.setCveEstado(element.getCveEstado());
						datosGeneralesPanelBean.setCveGradoEstudios(element.getCveGradoEstudios());
						datosGeneralesPanelBean.setCveNacionalidad(element.getCveNacionalidad());
						datosGeneralesPanelBean.setCveTipoCalle(element.getCveTipoCalle());
						datosGeneralesPanelBean.setCveVivienda(element.getCveVivienda());
						datosGeneralesPanelBean.setDependiente(element.getDependiente());
						datosGeneralesPanelBean.setEmail(element.getEmail());
						datosGeneralesPanelBean.setFechaNacimiento(Parser.mkDate(element.getFechaNacimiento()));
						//datosGeneralesPanelBean.setGarantiaEstetica(element.getGarantiaEstetica());
						datosGeneralesPanelBean.setIdDatosPerNivel(element.getIdDatosPerNivel());
						datosGeneralesPanelBean.setIdTiposDomicilios(element.getIdTiposDomicilios());
						datosGeneralesPanelBean.setImporteFinanciarNuevo(element.getImporteFinanciarNuevo());
						datosGeneralesPanelBean.setLadaCelular(element.getLadaCelular());
						datosGeneralesPanelBean.setLd(element.getLd());
						//datosGeneralesPanelBean.setLlantaRinLlaves(element.getLlantaRinLlaves());
						//datosGeneralesPanelBean.setLocalizador(element.getLocalizador());
						datosGeneralesPanelBean.setMaterno(element.getMaterno());
						datosGeneralesPanelBean.setMensualidadOrigen(element.getMensualidadOrigen());
						datosGeneralesPanelBean.setNombre(element.getNombre());
						datosGeneralesPanelBean.setNombreCalle(element.getNombreCalle());
						datosGeneralesPanelBean.setNumExterno(element.getNumExterno());
						datosGeneralesPanelBean.setNumInterno(element.getNumInterno());
						datosGeneralesPanelBean.setOcupadoCargoSiNo(element.getOcupadoCargoSiNo());
						datosGeneralesPanelBean.setPaterno(element.getPaterno());
						datosGeneralesPanelBean.setPlazoNuevo(element.getPlazoNuevo());
						datosGeneralesPanelBean.setPlazoOriginal(element.getPlazoOriginal());
						datosGeneralesPanelBean.setRfc(element.getRfc());
						datosGeneralesPanelBean.setSeguroAuto(element.getSeguroAutoOriginal());
						datosGeneralesPanelBean.setSeguroVida(element.getSeguroVidaOriginal());
						datosGeneralesPanelBean.setSexo(element.getSexo());
						datosGeneralesPanelBean.setTarifa(element.getTasa());
						datosGeneralesPanelBean.setValorVehiculo(element.getValorVehiculo());
						datosGeneralesPanelBean.setImporteFinanciarOriginal(element.getImporteFinanciarOriginal());
						
						if(element.getFechaFirma().contains(":00:00")) {
							String fecha= element.getFechaFirma().substring(8,10)+"/"+element.getFechaFirma().substring(5,7)+"/"+element.getFechaFirma().substring(0,4);
							datosGeneralesPanelBean.setFechaFirma(fecha);
						}else {
							datosGeneralesPanelBean.setFechaFirma(element.getFechaFirma());
						}

						// ================== DATOS LABORALES ==================
						datosLaboralesPanelBean.setActividadPrincipal(element.getActividadPrincipal());
						datosLaboralesPanelBean.setAntiguedadAniosLaborales(element.getAntiguedadAniosLaborales());
						datosLaboralesPanelBean.setAntiguedadMesesLaborales(element.getAntiguedadMesesLaborales());
						datosLaboralesPanelBean.setClaveCiudadLaborales(element.getClaveCiudadLaborales());
						datosLaboralesPanelBean.setClaveCodigoPostalLaborales(element.getClaveCodigoPostalLaborales());
						datosLaboralesPanelBean.setClaveColoniaLaborales(element.getClaveColoniaLaborales());
						datosLaboralesPanelBean.setClaveEstadoLaborales(element.getClaveEstadoLaborales());
						datosLaboralesPanelBean.setCveActividad(element.getCveActividad());
						datosLaboralesPanelBean.setCveContrato(element.getCveContrato());
						datosLaboralesPanelBean.setCveProfesion(element.getCveProfesion());
						datosLaboralesPanelBean.setCveTipoCalleLaborales(element.getCveTipoCalleLaborales());
						datosLaboralesPanelBean.setEmailLaborales(element.getEmailLaborales());
						datosLaboralesPanelBean.setEmpresa(element.getEmpresa());
						datosLaboralesPanelBean.setFechaContratoActual(Parser.mkDate(element.getFechaContratoActual()));
						datosLaboralesPanelBean.setIdActividadEcoCnbv(element.getIdActividadEcoCnbv());
						datosLaboralesPanelBean.setIdCatSectorEmpresa(element.getIdCatSectorEmpresa());
						datosLaboralesPanelBean.setIdClienteEmpleado(element.getIdClienteEmpleado());
						datosLaboralesPanelBean.setIdEmpleoInegi(element.getIdEmpleoInegi());
						datosLaboralesPanelBean.setIdRegimenFiscal(element.getIdRegimenFiscal());
						datosLaboralesPanelBean.setInicioLaboral(Parser.mkDate(element.getInicioLaboral()));
						datosLaboralesPanelBean.setLadaOficina(element.getLadaOficina());
						datosLaboralesPanelBean.setNombreCalleLaborales(element.getNombreCalleLaborales());
						datosLaboralesPanelBean.setNumExternoLaborales(element.getNumExternoLaborales());
						datosLaboralesPanelBean.setNumInternoLaborales(element.getNumInternoLaborales());
						datosLaboralesPanelBean.setOficinaExt(element.getOficinaExt());
						datosLaboralesPanelBean.setOficinaNumero(element.getOficinaNumero());
						datosLaboralesPanelBean.setPuesto(element.getPuesto());

						// ================== DATOS ECONÓMICOS ==================
						datosEconomicosCPersBean.setBruto(element.getBruto());
						datosEconomicosCPersBean.setConceptoOtrosIngresos(element.getConceptoOtrosIngresos());
						datosEconomicosCPersBean.setConceptoVariable(element.getConceptoVariable());
						datosEconomicosCPersBean.setEfirma(element.getEfirma());
						datosEconomicosCPersBean.setEgresoAlquilerHipoteca(element.getEgresoAlquilerHipoteca());
						datosEconomicosCPersBean.setEgresoMensualFijo(element.getEgresoMensualFijo());
						datosEconomicosCPersBean.setIdOrigenRecursos(element.getIdOrigenRecursos());
						datosEconomicosCPersBean.setNeto(element.getNeto());
						datosEconomicosCPersBean.setOtrosIngresos(element.getOtrosIngresos());
						datosEconomicosCPersBean.setValorPatrimonio(element.getValorPatrimonio());
						datosEconomicosCPersBean.setValorPatrimonioDescripcion(element.getValorPatrimonioDescripcion());
						datosEconomicosCPersBean.setVariable(element.getVariable());
						datosEconomicosCPersBean.setVehiculoPropio(element.getVehiculoPropio());
						datosEconomicosCPersBean.setVehiculoPropioDescripcion(element.getVehiculoPropioDescripcion());
						
						datosEconomicosCPersBean.setCveTipoCalleFiscales(element.getCveTipoCalleFiscal());
						datosEconomicosCPersBean.setNombreCalleFiscales(element.getNombreCalleFiscal());
						datosEconomicosCPersBean.setNumExternoFiscales(element.getNumExternoFiscal());
						datosEconomicosCPersBean.setNumInternoFiscales(element.getNumInternoFiscal());
						datosEconomicosCPersBean.setClaveCodigoPostalFiscales(element.getClaveCodigoPostalFiscal());
						datosEconomicosCPersBean.setClaveEstadoFiscales(element.getClaveEstadoFiscal());
						datosEconomicosCPersBean.setClaveCiudadFiscales(element.getClaveCiudadFiscal());
						datosEconomicosCPersBean.setClaveColoniaFiscales(element.getClaveColoniaFiscal());
						

						// ============= REFERENCIAS PERSONALES (UNO) ============
						datosRefPersonalesUnoPanelBean.setAniosConocerloReferenciaUno(element.getAniosConocerloReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveParentescoReferenciaUno(element.getCveParentescoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveTipoTelefonoReferenciaUno(element.getCveTipoTelefonoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setExtensionReferenciaUno(element.getExtensionReferenciaUno());
						datosRefPersonalesUnoPanelBean.setLadaReferenciaUno(element.getLadaReferenciaUno());
						datosRefPersonalesUnoPanelBean.setMaternoReferenciaUno(element.getMaternoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNombreReferenciaUno(element.getNombreReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNumeroReferenciaUno(element.getNumeroReferenciaUno());
						datosRefPersonalesUnoPanelBean.setPaternoReferenciaUno(element.getPaternoReferenciaUno());

						// ============= REFERENCIAS PERSONALES (DOS) ============
						datosRefPersonalesDosPanelBean.setAniosConocerloReferenciaDos(element.getAniosConocerloReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveParentescoReferenciaDos(element.getCveParentescoReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveTipoTelefonoReferenciaDos(element.getCveTipoTelefonoReferenciaDos());
						datosRefPersonalesDosPanelBean.setExtensionReferenciaDos(element.getExtensionReferenciaDos());
						datosRefPersonalesDosPanelBean.setLadaReferenciaDos(element.getLadaReferenciaDos());
						datosRefPersonalesDosPanelBean.setMaternoReferenciaDos(element.getMaternoReferenciaDos());
						datosRefPersonalesDosPanelBean.setNombreReferenciaDos(element.getNombreReferenciaDos());
						datosRefPersonalesDosPanelBean.setNumeroReferenciaDos(element.getNumeroReferenciaDos());
						datosRefPersonalesDosPanelBean.setPaternoReferenciaDos(element.getPaternoReferenciaDos());

						// ================== DATOS DEL VEHÍCULO ==================
						//datosVehiculoPanelBean.setCveTipoVehiculo(element.getCveTipoVehiculo());
						datosVehiculoPanelBean.setCveUsoVehiculo(element.getCveUsoVehiculo());
						//datosVehiculoPanelBean.setDescripcionCompletaVehiculo(element.getDescripcionCompletaVehiculo());
						//datosVehiculoPanelBean.setIdDescripcion(element.getIdDescripcion());
						//datosVehiculoPanelBean.setIdTipoBroker(element.getIdTipoBroker());
						datosVehiculoPanelBean.setNuevoUsado(element.getNuevoUsado());

						// ================== DOCUMENTOS ==================
						if(element.getFechaExpiracion().contains(":00:00")) {
							datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDateCompleto(element.getFechaExpiracion()));
						}else {
							datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDate(element.getFechaExpiracion()));	
						}
						
						datosDocumentosPanelBean.setIdDocumento(element.getIdDocumento());
						datosDocumentosPanelBean.setNumeroIdentificacion(element.getNumeroIdentificacion());
						
						
						Boolean determinaAval = false;
						if(datosGeneralesAvalPanelBean.getPaternoAval() != null) {
							if(!"".equals(datosGeneralesAvalPanelBean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						System.out.println("Comienza analiss de datos");
						aperturaConsultaManejador.guardarSolicitudLdCpersFisicas
						(datosGeneralesPanelBean, datosLaboralesPanelBean, datosEconomicosCPersBean, datosRefPersonalesUnoPanelBean, datosRefPersonalesDosPanelBean, datosDocumentosPanelBean, datosVehiculoPanelBean, 
								
								null, datosGeneralesAvalPanelBean, datosLaboralesAvalPanelBean, datosEconomicosAvalPanelBean, datosDocumentosAvalPanelBean
								
								, determinaAval, false);
							
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	public void guardarAutoFisicasConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoLdAutoFisicasBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelLdAutoFisicas.leerExcelCobranza(ArchivosExcelHoja.MASIVO_AUTO_LD_FISICAS,nombreArchivo, contenido, MasivoLdAutoFisicasBean.class, idUsuario, bitacora, new MasivoLdAutoFisicasValidador<MasivoLdAutoFisicasBean>(getSiafaDAO(), filterService,"MASIVO_LD"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoLdAutoFisicasBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
						System.out.println("");
						
						DatosGeneralesPanelBean datosGeneralesPanelBean = new DatosGeneralesPanelBean();
						DatosLaboralesPanelBean datosLaboralesPanelBean = new DatosLaboralesPanelBean();
						DatosEconomicosPanelBean datosEconomicosPanelBean = new DatosEconomicosPanelBean();
						DatosDocumentosPanelBean datosDocumentosPanelBean = new DatosDocumentosPanelBean();
						DatosRefPersonalesUnoPanelBean datosRefPersonalesUnoPanelBean = new DatosRefPersonalesUnoPanelBean();
						DatosRefPersonalesDosPanelBean datosRefPersonalesDosPanelBean = new DatosRefPersonalesDosPanelBean();
						DatosVehiculoPanelBean datosVehiculoPanelBean = new DatosVehiculoPanelBean();
						
						
						DatosGeneralesAvalPanelBean datosGeneralesAvalPanelBean = new DatosGeneralesAvalPanelBean();
						DatosLaboralesAvalPanelBean datosLaboralesAvalPanelBean = new DatosLaboralesAvalPanelBean();
						DatosEconomicosAvalPanelBean datosEconomicosAvalPanelBean = new DatosEconomicosAvalPanelBean();
						DatosDocumentosAvalPanelBean datosDocumentosAvalPanelBean = new DatosDocumentosAvalPanelBean();
						

						// ========================= GENERALES AVAL =========================
											datosGeneralesAvalPanelBean.setAntiguedadAniosAval(element.getAntiguedadAniosAval());
											datosGeneralesAvalPanelBean.setAntiguedadMesesAval(element.getAntiguedadMesesAval());
											datosGeneralesAvalPanelBean.setCargoAval(element.getCargoAval());
											datosGeneralesAvalPanelBean.setCelularNumeroAval(element.getCelularNumeroAval());
											datosGeneralesAvalPanelBean.setClaveCiudadAval(element.getClaveCiudadAval());
											datosGeneralesAvalPanelBean.setClaveCodigoPostalAval(element.getClaveCodigoPostalAval());
											datosGeneralesAvalPanelBean.setClaveColoniaAval(element.getClaveColoniaAval());
											datosGeneralesAvalPanelBean.setClaveEstadoAval(element.getClaveEstadoAval());
											datosGeneralesAvalPanelBean.setCurpAval(element.getCurpAval());
											datosGeneralesAvalPanelBean.setCveEdoCivilAval(element.getCveEdoCivilAval());
											datosGeneralesAvalPanelBean.setCveEstadoAval(element.getCveEstadoAval());
											datosGeneralesAvalPanelBean.setCveGradoEstudiosAval(element.getCveGradoEstudiosAval());
											datosGeneralesAvalPanelBean.setCveNacionalidadAval(element.getCveNacionalidadAval());
											datosGeneralesAvalPanelBean.setCveParentescoAval(element.getCveParentescoAval());
											datosGeneralesAvalPanelBean.setCveTipoCalleAval(element.getCveTipoCalleAval());
											datosGeneralesAvalPanelBean.setCveViviendaAval(element.getCveViviendaAval());
											datosGeneralesAvalPanelBean.setDependienteAval(element.getDependienteAval());
											datosGeneralesAvalPanelBean.setEmailAval(element.getEmailAval());
											datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));
											datosGeneralesAvalPanelBean.setIdTiposDomiciliosAval(element.getIdTiposDomiciliosAval());
											datosGeneralesAvalPanelBean.setLadaCelularAval(element.getLadaCelularAval());
											datosGeneralesAvalPanelBean.setMaternoAval(element.getMaternoAval());
											datosGeneralesAvalPanelBean.setNombreAval(element.getNombreAval());
											datosGeneralesAvalPanelBean.setNombreCalleAval(element.getNombreCalleAval());
											datosGeneralesAvalPanelBean.setNumExternoAval(element.getNumExternoAval());
											datosGeneralesAvalPanelBean.setNumInternoAval(element.getNumInternoAval());
											datosGeneralesAvalPanelBean.setOcupadoCargoSiNoAval(element.getOcupadoCargoSiNoAval());
											datosGeneralesAvalPanelBean.setPaternoAval(element.getPaternoAval());
											datosGeneralesAvalPanelBean.setRfcAval(element.getRfcAval());
											datosGeneralesAvalPanelBean.setSexoAval(element.getSexoAval());

											// ========================= LABORALES AVAL =========================
											datosLaboralesAvalPanelBean.setActividadPrincipalAval(element.getActividadPrincipalAval());
											datosLaboralesAvalPanelBean.setAntiguedadAniosLaboralesAval(element.getAntiguedadAniosLaboralesAval());
											datosLaboralesAvalPanelBean.setAntiguedadMesesLaboralesAval(element.getAntiguedadMesesLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCiudadLaboralesAval(element.getClaveCiudadLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCodigoPostalLaboralesAval(element.getClaveCodigoPostalLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveColoniaLaboralesAval(element.getClaveColoniaLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveEstadoLaboralesAval(element.getClaveEstadoLaboralesAval());
											datosLaboralesAvalPanelBean.setCveActividadAval(element.getCveActividadAval());
											datosLaboralesAvalPanelBean.setCveContratoAval(element.getCveContratoAval());
											datosLaboralesAvalPanelBean.setCveProfesionAval(element.getCveProfesionAval());
											datosLaboralesAvalPanelBean.setCveTipoCalleLaboralesAval(element.getCveTipoCalleLaboralesAval());
											// Nota: el setter es setEmailAval; uso el getter homónimo.
											datosLaboralesAvalPanelBean.setEmailAval(element.getEmailAval());
											datosLaboralesAvalPanelBean.setEmpresaAval(element.getEmpresaAval());
											datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));
											datosLaboralesAvalPanelBean.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbvAval());
											datosLaboralesAvalPanelBean.setIdCatSectorEmpresaAval(element.getIdCatSectorEmpresaAval());
											datosLaboralesAvalPanelBean.setIdClienteEmpleadoAval(element.getIdClienteEmpleadoAval());
											datosLaboralesAvalPanelBean.setIdEmpleoInegiAval(element.getIdEmpleoInegiAval());
											datosLaboralesAvalPanelBean.setIdRegimenFiscalAval(element.getIdRegimenFiscalAval());
											datosLaboralesAvalPanelBean.setInicioLaboralAval(Parser.mkDate(element.getInicioLaboralAval()));
											datosLaboralesAvalPanelBean.setLadaOficinaAval(element.getLadaOficinaAval());
											datosLaboralesAvalPanelBean.setNombreCalleLaboralesAval(element.getNombreCalleLaboralesAval());
											datosLaboralesAvalPanelBean.setNumExternoLaboralesAval(element.getNumExternoLaboralesAval());
											datosLaboralesAvalPanelBean.setNumInternoLaboralesAval(element.getNumInternoLaboralesAval());
											datosLaboralesAvalPanelBean.setOficinaExtAval(element.getOficinaExtAval());
											datosLaboralesAvalPanelBean.setOficinaNumeroAval(element.getOficinaNumeroAval());
											datosLaboralesAvalPanelBean.setPuestoAval(element.getPuestoAval());

											// ========================= ECONÓMICOS AVAL =========================
											datosEconomicosAvalPanelBean.setBrutoAval(element.getBrutoAval());
											datosEconomicosAvalPanelBean.setConceptoOtrosIngresosAval(element.getConceptoOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setConceptoVariableAval(element.getConceptoVariableAval());
											datosEconomicosAvalPanelBean.setEfirmaAval(element.getEfirmaAval());
											datosEconomicosAvalPanelBean.setEgresoAlquilerHipotecaAval(element.getEgresoAlquilerHipotecaAval());
											datosEconomicosAvalPanelBean.setEgresoMensualFijoAval(element.getEgresoMensualFijoAval());
											datosEconomicosAvalPanelBean.setIdOrigenRecursosAval(element.getIdOrigenRecursosAval());
											datosEconomicosAvalPanelBean.setNetoAval(element.getNetoAval());
											datosEconomicosAvalPanelBean.setOtrosIngresosAval(element.getOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioAval(element.getValorPatrimonioAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioDescripcionAval(element.getValorPatrimonioDescripcionAval());
											datosEconomicosAvalPanelBean.setVariableAval(element.getVariableAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioAval(element.getVehiculoPropioAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioDescripcionAval(element.getVehiculoPropioDescripcionAval());

											// ========================= DOCUMENTOS AVAL =========================
											datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));
											datosDocumentosAvalPanelBean.setIdDocumentoAval(element.getIdDocumentoAval());
											datosDocumentosAvalPanelBean.setNumeroIdentificacionAval(element.getNumeroIdentificacionAval());

						
						// ================== DATOS GENERALES ==================
						datosGeneralesPanelBean.setAntiguedadAnios(element.getAntiguedadAnios());
						datosGeneralesPanelBean.setAntiguedadMeses(element.getAntiguedadMeses());
						datosGeneralesPanelBean.setAseguradoraAuto(element.getAseguradoraAuto());
						//datosGeneralesPanelBean.setAsistenciaFuneraria(element.getAsistenciaFuneraria());
						//datosGeneralesPanelBean.setAsistenciaIntegral(element.getAsistenciaIntegral());
						//datosGeneralesPanelBean.setCarCover(element.getCarCover());
						datosGeneralesPanelBean.setCargo(element.getCargo());
						datosGeneralesPanelBean.setCatOrigen(element.getCatOrigen());
						datosGeneralesPanelBean.setCelularNumero(element.getCelularNumero());
						//datosGeneralesPanelBean.setCeroDeducible(element.getCeroDeducible());
						datosGeneralesPanelBean.setClaveCiudad(element.getClaveCiudad());
						datosGeneralesPanelBean.setClaveCodigoPostal(element.getClaveCodigoPostal());
						datosGeneralesPanelBean.setClaveColonia(element.getClaveColonia());
						datosGeneralesPanelBean.setClaveEstado(element.getClaveEstado());
						datosGeneralesPanelBean.setCurp(element.getCurp());
						datosGeneralesPanelBean.setCveEdoCivil(element.getCveEdoCivil());
						datosGeneralesPanelBean.setCveEstado(element.getCveEstado());
						datosGeneralesPanelBean.setCveGradoEstudios(element.getCveGradoEstudios());
						datosGeneralesPanelBean.setCveNacionalidad(element.getCveNacionalidad());
						datosGeneralesPanelBean.setCveTipoCalle(element.getCveTipoCalle());
						datosGeneralesPanelBean.setCveVivienda(element.getCveVivienda());
						datosGeneralesPanelBean.setDependiente(element.getDependiente());
						datosGeneralesPanelBean.setEmail(element.getEmail());
						datosGeneralesPanelBean.setFechaNacimiento(Parser.mkDate(element.getFechaNacimiento()));
						//datosGeneralesPanelBean.setGarantiaEstetica(element.getGarantiaEstetica());
						datosGeneralesPanelBean.setIdDatosPerNivel(element.getIdDatosPerNivel());
						datosGeneralesPanelBean.setIdTiposDomicilios(element.getIdTiposDomicilios());
						datosGeneralesPanelBean.setImporteFinanciarNuevo(element.getImporteFinanciarNuevo());
						datosGeneralesPanelBean.setLadaCelular(element.getLadaCelular());
						datosGeneralesPanelBean.setLd(element.getLd());
						//datosGeneralesPanelBean.setLlantaRinLlaves(element.getLlantaRinLlaves());
						//datosGeneralesPanelBean.setLocalizador(element.getLocalizador());
						datosGeneralesPanelBean.setMaterno(element.getMaterno());
						datosGeneralesPanelBean.setMensualidadOrigen(element.getMensualidadOrigen());
						datosGeneralesPanelBean.setNombre(element.getNombre());
						datosGeneralesPanelBean.setNombreCalle(element.getNombreCalle());
						datosGeneralesPanelBean.setNumExterno(element.getNumExterno());
						datosGeneralesPanelBean.setNumInterno(element.getNumInterno());
						datosGeneralesPanelBean.setOcupadoCargoSiNo(element.getOcupadoCargoSiNo());
						datosGeneralesPanelBean.setPaterno(element.getPaterno());
						datosGeneralesPanelBean.setPlazoNuevo(element.getPlazoNuevo());
						datosGeneralesPanelBean.setPlazoOriginal(element.getPlazoOriginal());
						datosGeneralesPanelBean.setRfc(element.getRfc());
						datosGeneralesPanelBean.setSeguroAuto(element.getSeguroAutoOriginal());
						datosGeneralesPanelBean.setSeguroVida(element.getSeguroVidaOriginal());
						datosGeneralesPanelBean.setSexo(element.getSexo());
						datosGeneralesPanelBean.setTarifa(element.getTasa());
						datosGeneralesPanelBean.setValorVehiculo(element.getValorVehiculo());
						datosGeneralesPanelBean.setImporteFinanciarOriginal(element.getImporteFinanciarOriginal());
						datosGeneralesPanelBean.setFechaFirma(element.getFechaFirma());

						// ================== DATOS LABORALES ==================
						datosLaboralesPanelBean.setActividadPrincipal(element.getActividadPrincipal());
						datosLaboralesPanelBean.setAntiguedadAniosLaborales(element.getAntiguedadAniosLaborales());
						datosLaboralesPanelBean.setAntiguedadMesesLaborales(element.getAntiguedadMesesLaborales());
						datosLaboralesPanelBean.setClaveCiudadLaborales(element.getClaveCiudadLaborales());
						datosLaboralesPanelBean.setClaveCodigoPostalLaborales(element.getClaveCodigoPostalLaborales());
						datosLaboralesPanelBean.setClaveColoniaLaborales(element.getClaveColoniaLaborales());
						datosLaboralesPanelBean.setClaveEstadoLaborales(element.getClaveEstadoLaborales());
						datosLaboralesPanelBean.setCveActividad(element.getCveActividad());
						datosLaboralesPanelBean.setCveContrato(element.getCveContrato());
						datosLaboralesPanelBean.setCveProfesion(element.getCveProfesion());
						datosLaboralesPanelBean.setCveTipoCalleLaborales(element.getCveTipoCalleLaborales());
						datosLaboralesPanelBean.setEmailLaborales(element.getEmailLaborales());
						datosLaboralesPanelBean.setEmpresa(element.getEmpresa());
						datosLaboralesPanelBean.setFechaContratoActual(Parser.mkDate(element.getFechaContratoActual()));
						datosLaboralesPanelBean.setIdActividadEcoCnbv(element.getIdActividadEcoCnbv());
						datosLaboralesPanelBean.setIdCatSectorEmpresa(element.getIdCatSectorEmpresa());
						datosLaboralesPanelBean.setIdClienteEmpleado(element.getIdClienteEmpleado());
						datosLaboralesPanelBean.setIdEmpleoInegi(element.getIdEmpleoInegi());
						datosLaboralesPanelBean.setIdRegimenFiscal(element.getIdRegimenFiscal());
						datosLaboralesPanelBean.setInicioLaboral(Parser.mkDate(element.getInicioLaboral()));
						datosLaboralesPanelBean.setLadaOficina(element.getLadaOficina());
						datosLaboralesPanelBean.setNombreCalleLaborales(element.getNombreCalleLaborales());
						datosLaboralesPanelBean.setNumExternoLaborales(element.getNumExternoLaborales());
						datosLaboralesPanelBean.setNumInternoLaborales(element.getNumInternoLaborales());
						datosLaboralesPanelBean.setOficinaExt(element.getOficinaExt());
						datosLaboralesPanelBean.setOficinaNumero(element.getOficinaNumero());
						datosLaboralesPanelBean.setPuesto(element.getPuesto());

						// ================== DATOS ECONÓMICOS ==================
						datosEconomicosPanelBean.setBruto(element.getBruto());
						datosEconomicosPanelBean.setConceptoOtrosIngresos(element.getConceptoOtrosIngresos());
						datosEconomicosPanelBean.setConceptoVariable(element.getConceptoVariable());
						datosEconomicosPanelBean.setEfirma(element.getEfirma());
						datosEconomicosPanelBean.setEgresoAlquilerHipoteca(element.getEgresoAlquilerHipoteca());
						datosEconomicosPanelBean.setEgresoMensualFijo(element.getEgresoMensualFijo());
						datosEconomicosPanelBean.setIdOrigenRecursos(element.getIdOrigenRecursos());
						datosEconomicosPanelBean.setNeto(element.getNeto());
						datosEconomicosPanelBean.setOtrosIngresos(element.getOtrosIngresos());
						datosEconomicosPanelBean.setValorPatrimonio(element.getValorPatrimonio());
						datosEconomicosPanelBean.setValorPatrimonioDescripcion(element.getValorPatrimonioDescripcion());
						datosEconomicosPanelBean.setVariable(element.getVariable());
						datosEconomicosPanelBean.setVehiculoPropio(element.getVehiculoPropio());
						datosEconomicosPanelBean.setVehiculoPropioDescripcion(element.getVehiculoPropioDescripcion());

						// ============= REFERENCIAS PERSONALES (UNO) ============
						datosRefPersonalesUnoPanelBean.setAniosConocerloReferenciaUno(element.getAniosConocerloReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveParentescoReferenciaUno(element.getCveParentescoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveTipoTelefonoReferenciaUno(element.getCveTipoTelefonoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setExtensionReferenciaUno(element.getExtensionReferenciaUno());
						datosRefPersonalesUnoPanelBean.setLadaReferenciaUno(element.getLadaReferenciaUno());
						datosRefPersonalesUnoPanelBean.setMaternoReferenciaUno(element.getMaternoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNombreReferenciaUno(element.getNombreReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNumeroReferenciaUno(element.getNumeroReferenciaUno());
						datosRefPersonalesUnoPanelBean.setPaternoReferenciaUno(element.getPaternoReferenciaUno());

						// ============= REFERENCIAS PERSONALES (DOS) ============
						datosRefPersonalesDosPanelBean.setAniosConocerloReferenciaDos(element.getAniosConocerloReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveParentescoReferenciaDos(element.getCveParentescoReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveTipoTelefonoReferenciaDos(element.getCveTipoTelefonoReferenciaDos());
						datosRefPersonalesDosPanelBean.setExtensionReferenciaDos(element.getExtensionReferenciaDos());
						datosRefPersonalesDosPanelBean.setLadaReferenciaDos(element.getLadaReferenciaDos());
						datosRefPersonalesDosPanelBean.setMaternoReferenciaDos(element.getMaternoReferenciaDos());
						datosRefPersonalesDosPanelBean.setNombreReferenciaDos(element.getNombreReferenciaDos());
						datosRefPersonalesDosPanelBean.setNumeroReferenciaDos(element.getNumeroReferenciaDos());
						datosRefPersonalesDosPanelBean.setPaternoReferenciaDos(element.getPaternoReferenciaDos());

						// ================== DATOS DEL VEHÍCULO ==================
						//datosVehiculoPanelBean.setCveTipoVehiculo(element.getCveTipoVehiculo());
						//datosVehiculoPanelBean.setCveUsoVehiculo(element.getCveUsoVehiculo());
						//datosVehiculoPanelBean.setDescripcionCompletaVehiculo(element.getDescripcionCompletaVehiculo());
						//datosVehiculoPanelBean.setIdDescripcion(element.getIdDescripcion());
						//datosVehiculoPanelBean.setIdTipoBroker(element.getIdTipoBroker());
						datosVehiculoPanelBean.setNuevoUsado(element.getNuevoUsado());

						// ================== DOCUMENTOS ==================
						datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDate(element.getFechaExpiracion()));
						datosDocumentosPanelBean.setIdDocumento(element.getIdDocumento());
						datosDocumentosPanelBean.setNumeroIdentificacion(element.getNumeroIdentificacion());
						
						
						Boolean determinaAval = false;
						if(datosGeneralesAvalPanelBean.getPaternoAval() != null) {
							if(!"".equals(datosGeneralesAvalPanelBean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						
						aperturaConsultaManejador.guardarSolicitudLdAutoFisicas
						(datosGeneralesPanelBean, datosLaboralesPanelBean, datosEconomicosPanelBean, datosRefPersonalesUnoPanelBean, datosRefPersonalesDosPanelBean, datosDocumentosPanelBean, datosVehiculoPanelBean, 
								
								null, datosGeneralesAvalPanelBean, datosLaboralesAvalPanelBean, datosEconomicosAvalPanelBean, datosDocumentosAvalPanelBean
								
								, determinaAval, false);
							
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerOperacionesCliente(java.lang.Long)
	 */
	public Operaciones obtenerOperacionesCliente(Long idProsOper)throws FinanMadridException{
		try {
			Operaciones operaciones = (Operaciones)findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			return operaciones;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerOperacionesCliente.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosVehiculo(java.lang.Long)
	 */
	public Vehiculos obtenerDatosVehiculo(Long idProsOper) throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos)findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			return vehiculos;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosVehiculo.");
		}	
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerAccesoriosFinanciados(java.lang.Long)
	 */
	
	public List<ResidenciaMovtosCotizacion> obtenerAccesoriosFinanciados(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>)findByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion = 1 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return residenciaMovtosCotizacionList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerAccesoriosFinanciados.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerTelefonoTitularCasaOficina(java.lang.Long)
	 */
	
	public List<Telefonos> obtenerTelefonoTitularCasaOficina(Long idProsOper) throws FinanMadridException {
		try {
			List<Telefonos> telefonoList = new ArrayList<Telefonos>();
			List<Prospecto> prospectoList = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol in (1,6) and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'S' ", idProsOper);
			for (Prospecto element : prospectoList) {
				telefonoList.add((Telefonos) findById(element.getId().getIdAccesorio(), Telefonos.class));
			}
			return telefonoList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTelefonoTitularCasaOficina.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerNombreCompletoCliente(java.lang.Long)
	 */
	public String obtenerNombreCompletoCliente(Long idProsOper)throws FinanMadridException{
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto)findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			return vwClientesProspecto.getNombreCompletoN();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerNombreCompletoCliente.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerMontoFinanciado(java.lang.Long)
	 */
	public Double obtenerMontoFinanciado(Long idProsOper)throws FinanMadridException{
		try {
			VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado)findUniqueByProperties(VwMontoFinanciado.class, "idProsOper = ? ", idProsOper);
			return vwMontoFinanciado.getMonto();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerMontoFinanciado.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosCotizacion(java.lang.Long)
	 */
	
	public SqlDatosOperacionCotizacion obtenerDatosCotizacion(Long idProsOper)throws FinanMadridException {
		try {
			SqlFilter filter = new DatosOperacionCotizacionSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.singleProjection());
			SqlDatosOperacionCotizacion listaCotizacion = (SqlDatosOperacionCotizacion) filterService.findBySqlFilter(filter);
			return listaCotizacion;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosCotizacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosGeneralesCotizacion(java.lang.Long)
	 */
	@Override
	public List<SqlAccesorioFinanciadoGenerico>obtenerDatosAccesoriosFinan(Long idProsOper)throws FinanMadridException{
		try {
			SqlFilter filter = new MontosAccesoriosFinanciadosSqlFilter(idProsOper);
			List<SqlAccesorioFinanciadoGenerico> datos = (List<SqlAccesorioFinanciadoGenerico>) filterService.findBySqlFilter(filter);
			return datos;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosCotizacion.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosGeneralesCotizacion(java.lang.Long)
	 */
	@Override
	public SqlDatosCotizacion obtenerDatosGeneralesCotizacion(Long idProsOper)throws FinanMadridException {
		try {
			SqlFilter filter = new DatosCotizacionSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.singleProjection());
			SqlDatosCotizacion datosCotizacion = (SqlDatosCotizacion) filterService.getUniqueResultBySqlFilter(filter);
			return datosCotizacion;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosCotizacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosDomicilio(java.lang.Long)
	 */
	
	public SqlDatosOperacionDomicilio obtenerDatosDomicilio(Long idProsOper)throws FinanMadridException{
		try {
			SqlFilter filter = new DatosOperacionDomicilioSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.singleProjection());
			
			SqlDatosOperacionDomicilio domicilio = (SqlDatosOperacionDomicilio) filterService.getUniqueResultBySqlFilter(filter);
			return domicilio;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosDomicilio.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerTablaAmortizacion(java.lang.Long)
	 */
	
	public List<SqlAmortizaciones> obtenerTablaAmortizacion(Long idOper)throws FinanMadridException{
		try {
			DatosOperacionTablaAmortizacionSqlFilter filter = new DatosOperacionTablaAmortizacionSqlFilter(idOper);
			List<SqlAmortizaciones> listaTabla = (List<SqlAmortizaciones>)filterService.findBySqlFilter(filter);
			return listaTabla;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTablaAmortizacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerTipoPlan(java.lang.Long)
	 */
	
	public List<Campana> obtenerTipoPlan(Long idProsOper)throws FinanMadridException{
		try {
			DatosOperacionTipoPlanSqlFilter filter = new DatosOperacionTipoPlanSqlFilter(idProsOper);
			List<Campana> listaTipoPlan = (List<Campana>)filterService.findBySqlFilter(filter);
			return listaTipoPlan;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTipoPlan.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerAccesoriosAuto(java.lang.Long)
	 */
	public Double obtenerAccesoriosAuto(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion)findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion != 2 and id.catOpcionesAccesorios.idOpcionAccesorio = 1 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return residenciaMovtosCotizacion.getMonto();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerAccesoriosAuto.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerCorreoElectronico(java.lang.Long)
	 */
	public String obtenerCorreoElectronico(Long idProsOper)throws FinanMadridException{
		try {
			String correoElectronico = "";
			Prospecto prospecto = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in (4,9) ", idProsOper);
			if(TipoAccesorio.PROSPECTO_FISICO.getIdLong().equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				ProspectosFisicos prospectoF = (ProspectosFisicos)findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				correoElectronico = prospectoF.getCorreo();
			}else if(TipoAccesorio.PROSPECTOS_MORALES.getIdLong().equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				ProspectosMorales prospectoM = (ProspectosMorales)findUniqueByProperties(ProspectosMorales.class, "idProsMoral = ? ", prospecto.getId().getIdAccesorio());
				correoElectronico = prospectoM.getCorreo();
			}
			return correoElectronico;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCorreoElectronico.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosXImpagos(java.lang.Long)
	 */
	
	public List<SqlDatosOperacionSaldosImpagados> obtenerDatosXImpagos(Long idOper)throws FinanMadridException{
		try {
			DatosOperacionSaldosImpagadosSqlFilter filter = new DatosOperacionSaldosImpagadosSqlFilter(idOper);
			List<SqlDatosOperacionSaldosImpagados> listaImpagados = (List<SqlDatosOperacionSaldosImpagados>)filterService.findBySqlFilter(filter);
			return listaImpagados;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosXImpagos.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosXIncidencias(java.lang.Long)
	 */
	public Long obtenerDatosXIncidencias(Long idOper)throws FinanMadridException{
		try {
			BigDecimal totalIncidencias = new BigDecimal(0);
			DatosOperacionIncidenciasSqlFilter filter = new DatosOperacionIncidenciasSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.count());
			totalIncidencias = totalIncidencias.add((BigDecimal) filterService.getUniqueResultBySqlFilter(filter));
			return totalIncidencias.longValue();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosXIncidencias.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosXfinanciamiento(java.lang.Long)
	 */
	
	public List<SqlDetalle> obtenerDatosXfinanciamiento(Long idOper)throws FinanMadridException{
		try {
			DatosOperacionFinanciamientoSqlFilter filter = new DatosOperacionFinanciamientoSqlFilter(idOper);
			List<SqlDetalle> listaFinanciamiento = (List<SqlDetalle>)filterService.findBySqlFilter(filter);
			return listaFinanciamiento;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosXfinanciamiento.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosXnoDevengar(java.lang.Long)
	 */
	
	public SqlSaldosAmortiza obtenerDatosXnoDevengar(Long idOper)throws FinanMadridException {
		try {
			DatosOperacionSaldoNoDevengadoSqlFilter filter = new DatosOperacionSaldoNoDevengadoSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlSaldosAmortiza listaNoDevengar = (SqlSaldosAmortiza)filterService.getUniqueResultBySqlFilter(filter);
			return listaNoDevengar;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosXnoDevengar.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerImporteImpagadoIndividual(java.lang.Long)
	 */
	@Override
	public SqlCobranza obtenerDatosCobranza(Long idOper)throws FinanMadridException {
		log.debug("Consultando importe impagado individual...");
		try {
			SqlFilter sqlfilter = new DatosCobranzaSqlFilter(idOper);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlCobranza cobranza = (SqlCobranza) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return cobranza;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener importe impagado invididual");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerDatosOperacionCAT(java.lang.Long)
	 */
	@Override
	public SqlDatosOperacionCAT obtenerDatosOperacionCAT(Long idOper) throws FinanMadridException {
		log.debug("Consultando datos de operacion para calculo de CAT...");
		try {
			SqlFilter sqlfilter = new DatosOperacionCATSqlFilter(idOper);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlDatosOperacionCAT sqlDatosOperacionCAT = (SqlDatosOperacionCAT) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return sqlDatosOperacionCAT;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al obtener datos de operacion para calculo de CAT");
		}
	}
	
	public void guardarPanelSolarMoralesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoPanelSolarMoralesBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelPanelSolarMorales.leerExcelCobranza(ArchivosExcelHoja.MASIVO_PANEL_SOLAR_MORAL_INICIAL,nombreArchivo, contenido, MasivoPanelSolarMoralesBean.class, idUsuario, bitacora, new MasivoPanelSolarMoralesValidador<MasivoPanelSolarMoralesBean>(getSiafaDAO(), filterService,"MASIVO_PANEL_SOLAR"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoPanelSolarMoralesBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
						DatosGeneralesMoralesPanelBean datosGeneralesMoralesPanelBean = new DatosGeneralesMoralesPanelBean();
						DatosEconomicosMoralesPanelBean datosEconomicosMoralesPanelBean = new DatosEconomicosMoralesPanelBean();
						DatosAccionistasMoralesPanelBean datosAccionistasMoralesPanelBean = new DatosAccionistasMoralesPanelBean();
						DatosDocumentosPanelBean datosDocumentosPanelBean = new DatosDocumentosPanelBean();
						DatosVehiculoPanelBean datosVehiculoPanelBean = new DatosVehiculoPanelBean();
						
						DatosGeneralesAvalPanelBean datosGeneralesAvalPanelBean = new DatosGeneralesAvalPanelBean();
						DatosLaboralesAvalPanelBean datosLaboralesAvalPanelBean = new DatosLaboralesAvalPanelBean();
						DatosEconomicosAvalPanelBean datosEconomicosAvalPanelBean = new DatosEconomicosAvalPanelBean();
						DatosDocumentosAvalPanelBean datosDocumentosAvalPanelBean = new DatosDocumentosAvalPanelBean();
						

						// ================== DATOS GENERALES ==================
						datosGeneralesMoralesPanelBean.setRazonSocial(element.getRazonSocial());
						datosGeneralesMoralesPanelBean.setRfc(element.getRfc());
						datosGeneralesMoralesPanelBean.setIdDatosPerNivel(element.getIdDatosPerNivel());
						datosGeneralesMoralesPanelBean.setEmail(element.getEmail());
						datosGeneralesMoralesPanelBean.setPaginaWeb(element.getPaginaWeb());
						datosGeneralesMoralesPanelBean.setLd(element.getLd());
						datosGeneralesMoralesPanelBean.setCveTipoCalle(element.getCveTipoCalle());
						datosGeneralesMoralesPanelBean.setNombreCalle(element.getNombreCalle());
						datosGeneralesMoralesPanelBean.setNumExterno(element.getNumExterno());
						datosGeneralesMoralesPanelBean.setNumInterno(element.getNumInterno());
						datosGeneralesMoralesPanelBean.setIdTiposDomicilios(element.getIdTiposDomicilios());
						datosGeneralesMoralesPanelBean.setClaveCodigoPostal(element.getClaveCodigoPostal());
						datosGeneralesMoralesPanelBean.setClaveEstado(element.getClaveEstado());
						datosGeneralesMoralesPanelBean.setClaveCiudad(element.getClaveCiudad());
						datosGeneralesMoralesPanelBean.setClaveColonia(element.getClaveColonia());
						datosGeneralesMoralesPanelBean.setLadaCelular(element.getLadaCelular());
						datosGeneralesMoralesPanelBean.setCelularNumero(element.getCelularNumero());
						datosGeneralesMoralesPanelBean.setTarifa(element.getTasa());
						datosGeneralesMoralesPanelBean.setPlazoOriginal(element.getPlazoOriginal());
						datosGeneralesMoralesPanelBean.setPlazoNuevo(element.getPlazoNuevo());
						datosGeneralesMoralesPanelBean.setSeguroAuto(element.getSeguroAuto());
						datosGeneralesMoralesPanelBean.setImporteFinanciarOriginal(element.getImporteFinanciarOriginal());
						datosGeneralesMoralesPanelBean.setAseguradoraAuto(element.getAseguradoraAuto());
						datosGeneralesMoralesPanelBean.setCatOrigen(element.getCatOrigen());
						datosGeneralesMoralesPanelBean.setMensualidadOrigen(element.getMensualidadOrigen());
						datosGeneralesMoralesPanelBean.setValorVehiculo(element.getValorVehiculo());
						datosGeneralesMoralesPanelBean.setImporteFinanciarNuevo(element.getImporteFinanciarNuevo());
						datosGeneralesMoralesPanelBean.setFechaFirma(element.getFechaFirma());
						// ================== DATOS ECONOMICAS ==================
						datosEconomicosMoralesPanelBean.setRepresentanteLegal(element.getRepresentanteLegal());
						datosEconomicosMoralesPanelBean.setRfcRepresentanteLegal(element.getRfcRepresentanteLegal());
						datosEconomicosMoralesPanelBean.setEscrituraPublica(element.getEscrituraPublica());
						datosEconomicosMoralesPanelBean.setFechaEscrituraPublica(Parser.mkDate(element.getFechaEscrituraPublica()));
						datosEconomicosMoralesPanelBean.setNumNotario(element.getNumNotario());
						datosEconomicosMoralesPanelBean.setNombreNotario(element.getNombreNotario());
						datosEconomicosMoralesPanelBean.setFolioMercantil(element.getFolioMercantil());
						datosEconomicosMoralesPanelBean.setEscrituraPoderes(element.getEscrituraPoderes());
						datosEconomicosMoralesPanelBean.setFechaEscrituraPoderes(Parser.mkDate(element.getFechaEscrituraPoderes()));
						datosEconomicosMoralesPanelBean.setNumNotarioPoderes(element.getNumNotarioPoderes());
						datosEconomicosMoralesPanelBean.setNombreNotarioPoderes(element.getNombreNotarioPoderes());
						datosEconomicosMoralesPanelBean.setFolioPoderes(element.getFolioPoderes());
						datosEconomicosMoralesPanelBean.setRazonSocialCorta(element.getRazonSocialCorta());
						datosEconomicosMoralesPanelBean.setNumEmpleados(element.getNumEmpleados());
						datosEconomicosMoralesPanelBean.setActivo(element.getActivo());
						datosEconomicosMoralesPanelBean.setPasivo(element.getPasivo());
						datosEconomicosMoralesPanelBean.setDeudores(element.getDeudores());
						datosEconomicosMoralesPanelBean.setAcredores(element.getAcredores());
						datosEconomicosMoralesPanelBean.setCapitalSocial(element.getCapitalSocial());
						datosEconomicosMoralesPanelBean.setCapitalContable(element.getCapitalContable());
						datosEconomicosMoralesPanelBean.setFacturacionUltimoMes(element.getFacturacionUltimoMes());
						datosEconomicosMoralesPanelBean.setFacturacionUltimoEjercicio(element.getFacturacionUltimoEjercicio());
						datosEconomicosMoralesPanelBean.setUtilidadUltimoEjercicio(element.getUtilidadUltimoEjercicio());
						datosEconomicosMoralesPanelBean.setOtrosPasivos(element.getOtrosPasivos());
						datosEconomicosMoralesPanelBean.setProveedores(element.getProveedores());
						datosEconomicosMoralesPanelBean.setPasivoCortoPlazo(element.getPasivoCortoPlazo());
						datosEconomicosMoralesPanelBean.setPasivoLargoPlazo(element.getPasivoLargoPlazo());
						datosEconomicosMoralesPanelBean.setActivoFijo(element.getActivoFijo());
						datosEconomicosMoralesPanelBean.setActivoCirculante(element.getActivoCirculante());
						datosEconomicosMoralesPanelBean.setIdOrigenRecursos(element.getIdOrigenRecursos());
						datosEconomicosMoralesPanelBean.setDescripcionOrigenRecursos(element.getDescripcionOrigenRecursos());
						datosEconomicosMoralesPanelBean.setDetalleOrigenOtros(element.getDetalleOrigenOtros());
						datosEconomicosMoralesPanelBean.setUtilidadOperativaActual(element.getUtilidadOperativaActual());
						datosEconomicosMoralesPanelBean.setUtilidadOperativaAnterior(element.getUtilidadOperativaAnterior());
						datosEconomicosMoralesPanelBean.setEbitda(element.getEbitda());
						datosEconomicosMoralesPanelBean.setBancosCortoPlazo(element.getBancosCortoPlazo());
						datosEconomicosMoralesPanelBean.setFilialesCortoPlazo(element.getFilialesCortoPlazo());
						datosEconomicosMoralesPanelBean.setBancosLargoPlazo(element.getBancosLargoPlazo());
						datosEconomicosMoralesPanelBean.setFilialesLargoPlazo(element.getFilialesLargoPlazo());
						datosEconomicosMoralesPanelBean.setValorCapacidadPago(element.getValorCapacidadPago());

						// ================== DATOS ACCIONISTAS ==================
//						datosAccionistasMoralesPanelBean.setCveRelacionComercial(element.getCveRelacionComercial());
//						datosAccionistasMoralesPanelBean.setRazonSocialRefComercial(element.getRazonSocialRefComercial());
						datosAccionistasMoralesPanelBean.setPaternoAccionista(element.getPaternoAccionista());
						datosAccionistasMoralesPanelBean.setMaternoAccionista(element.getMaternoAccionista());
						datosAccionistasMoralesPanelBean.setFechaNacimientoAccionista(Parser.mkDate(element.getFechaNacimientoAccionista()));
						datosAccionistasMoralesPanelBean.setRfcAccionista(element.getRfcAccionista());
						datosAccionistasMoralesPanelBean.setNombreAccionista(element.getNombreAccionista());
						datosAccionistasMoralesPanelBean.setCargoPublico(element.getCargoPublico());
						datosAccionistasMoralesPanelBean.setParticipacionPorcentaje(element.getParticipacionPorcentaje());
						datosAccionistasMoralesPanelBean.setParticipacionMonto(element.getParticipacionMonto());

						// ================== DOCUMENTOS ==================
						datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDate(element.getFechaExpiracion()));
						datosDocumentosPanelBean.setIdDocumento(element.getIdDocumento());
						datosDocumentosPanelBean.setNumeroIdentificacion(element.getNumeroIdentificacion());

						// ================== DATOS DEL VEHÍCULO ==================
						datosVehiculoPanelBean.setNuevoUsado(element.getNuevoUsado());
						
						// ========================= GENERALES AVAL =========================
						datosGeneralesAvalPanelBean.setAntiguedadAniosAval(element.getAntiguedadAniosAval());
						datosGeneralesAvalPanelBean.setAntiguedadMesesAval(element.getAntiguedadMesesAval());
						datosGeneralesAvalPanelBean.setCargoAval(element.getCargoAval());
						datosGeneralesAvalPanelBean.setCelularNumeroAval(element.getCelularNumeroAval());
						datosGeneralesAvalPanelBean.setClaveCiudadAval(element.getClaveCiudadAval());
						datosGeneralesAvalPanelBean.setClaveCodigoPostalAval(element.getClaveCodigoPostalAval());
						datosGeneralesAvalPanelBean.setClaveColoniaAval(element.getClaveColoniaAval());
						datosGeneralesAvalPanelBean.setClaveEstadoAval(element.getClaveEstadoAval());
						datosGeneralesAvalPanelBean.setCurpAval(element.getCurpAval());
						datosGeneralesAvalPanelBean.setCveEdoCivilAval(element.getCveEdoCivilAval());
						datosGeneralesAvalPanelBean.setCveEstadoAval(element.getCveEstadoAval());
						datosGeneralesAvalPanelBean.setCveGradoEstudiosAval(element.getCveGradoEstudiosAval());
						datosGeneralesAvalPanelBean.setCveNacionalidadAval(element.getCveNacionalidadAval());
						datosGeneralesAvalPanelBean.setCveParentescoAval(element.getCveParentescoAval());
						datosGeneralesAvalPanelBean.setCveTipoCalleAval(element.getCveTipoCalleAval());
						datosGeneralesAvalPanelBean.setCveViviendaAval(element.getCveViviendaAval());
						datosGeneralesAvalPanelBean.setDependienteAval(element.getDependienteAval());
						datosGeneralesAvalPanelBean.setEmailAval(element.getEmailAval());
						datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));
						datosGeneralesAvalPanelBean.setIdTiposDomiciliosAval(element.getIdTiposDomiciliosAval());
						datosGeneralesAvalPanelBean.setLadaCelularAval(element.getLadaCelularAval());
						datosGeneralesAvalPanelBean.setMaternoAval(element.getMaternoAval());
						datosGeneralesAvalPanelBean.setNombreAval(element.getNombreAval());
						datosGeneralesAvalPanelBean.setNombreCalleAval(element.getNombreCalleAval());
						datosGeneralesAvalPanelBean.setNumExternoAval(element.getNumExternoAval());
						datosGeneralesAvalPanelBean.setNumInternoAval(element.getNumInternoAval());
						datosGeneralesAvalPanelBean.setOcupadoCargoSiNoAval(element.getOcupadoCargoSiNoAval());
						datosGeneralesAvalPanelBean.setPaternoAval(element.getPaternoAval());
						datosGeneralesAvalPanelBean.setRfcAval(element.getRfcAval());
						datosGeneralesAvalPanelBean.setSexoAval(element.getSexoAval());

						// ========================= LABORALES AVAL =========================
						datosLaboralesAvalPanelBean.setActividadPrincipalAval(element.getActividadPrincipalAval());
						datosLaboralesAvalPanelBean.setAntiguedadAniosLaboralesAval(element.getAntiguedadAniosLaboralesAval());
						datosLaboralesAvalPanelBean.setAntiguedadMesesLaboralesAval(element.getAntiguedadMesesLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveCiudadLaboralesAval(element.getClaveCiudadLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveCodigoPostalLaboralesAval(element.getClaveCodigoPostalLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveColoniaLaboralesAval(element.getClaveColoniaLaboralesAval());
						datosLaboralesAvalPanelBean.setClaveEstadoLaboralesAval(element.getClaveEstadoLaboralesAval());
						datosLaboralesAvalPanelBean.setCveActividadAval(element.getCveActividadAval());
						datosLaboralesAvalPanelBean.setCveContratoAval(element.getCveContratoAval());
						datosLaboralesAvalPanelBean.setCveProfesionAval(element.getCveProfesionAval());
						datosLaboralesAvalPanelBean.setCveTipoCalleLaboralesAval(element.getCveTipoCalleLaboralesAval());
						datosLaboralesAvalPanelBean.setEmailAval(element.getEmailAval());
						datosLaboralesAvalPanelBean.setEmpresaAval(element.getEmpresaAval());
						datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));
						datosLaboralesAvalPanelBean.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbvAval());
						datosLaboralesAvalPanelBean.setIdCatSectorEmpresaAval(element.getIdCatSectorEmpresaAval());
						datosLaboralesAvalPanelBean.setIdClienteEmpleadoAval(element.getIdClienteEmpleadoAval());
						datosLaboralesAvalPanelBean.setIdEmpleoInegiAval(element.getIdEmpleoInegiAval());
						datosLaboralesAvalPanelBean.setIdRegimenFiscalAval(element.getIdRegimenFiscalAval());
						datosLaboralesAvalPanelBean.setInicioLaboralAval(Parser.mkDate(element.getInicioLaboralAval()));
						datosLaboralesAvalPanelBean.setLadaOficinaAval(element.getLadaOficinaAval());
						datosLaboralesAvalPanelBean.setNombreCalleLaboralesAval(element.getNombreCalleLaboralesAval());
						datosLaboralesAvalPanelBean.setNumExternoLaboralesAval(element.getNumExternoLaboralesAval());
						datosLaboralesAvalPanelBean.setNumInternoLaboralesAval(element.getNumInternoLaboralesAval());
						datosLaboralesAvalPanelBean.setOficinaExtAval(element.getOficinaExtAval());
						datosLaboralesAvalPanelBean.setOficinaNumeroAval(element.getOficinaNumeroAval());
						datosLaboralesAvalPanelBean.setPuestoAval(element.getPuestoAval());

						// ========================= ECONÓMICOS AVAL =========================
						datosEconomicosAvalPanelBean.setBrutoAval(element.getBrutoAval());
						datosEconomicosAvalPanelBean.setConceptoOtrosIngresosAval(element.getConceptoOtrosIngresosAval());
						datosEconomicosAvalPanelBean.setConceptoVariableAval(element.getConceptoVariableAval());
						datosEconomicosAvalPanelBean.setEfirmaAval(element.getEfirmaAval());
						datosEconomicosAvalPanelBean.setEgresoAlquilerHipotecaAval(element.getEgresoAlquilerHipotecaAval());
						datosEconomicosAvalPanelBean.setEgresoMensualFijoAval(element.getEgresoMensualFijoAval());
						datosEconomicosAvalPanelBean.setIdOrigenRecursosAval(element.getIdOrigenRecursosAval());
						datosEconomicosAvalPanelBean.setNetoAval(element.getNetoAval());
						datosEconomicosAvalPanelBean.setOtrosIngresosAval(element.getOtrosIngresosAval());
						datosEconomicosAvalPanelBean.setValorPatrimonioAval(element.getValorPatrimonioAval());
						datosEconomicosAvalPanelBean.setValorPatrimonioDescripcionAval(element.getValorPatrimonioDescripcionAval());
						datosEconomicosAvalPanelBean.setVariableAval(element.getVariableAval());
						datosEconomicosAvalPanelBean.setVehiculoPropioAval(element.getVehiculoPropioAval());
						datosEconomicosAvalPanelBean.setVehiculoPropioDescripcionAval(element.getVehiculoPropioDescripcionAval());

						// ========================= DOCUMENTOS AVAL =========================
						datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));
						datosDocumentosAvalPanelBean.setIdDocumentoAval(element.getIdDocumentoAval());
						datosDocumentosAvalPanelBean.setNumeroIdentificacionAval(element.getNumeroIdentificacionAval());
						
						
						Boolean determinaAval = false;
						if(datosGeneralesAvalPanelBean.getPaternoAval() != null) {
							if(!"".equals(datosGeneralesAvalPanelBean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						
						aperturaConsultaManejador.guardarSolicitudPanelSolarMorales
						(
								  datosGeneralesMoralesPanelBean
								, datosAccionistasMoralesPanelBean
								, datosEconomicosMoralesPanelBean
								, datosDocumentosPanelBean
								, datosVehiculoPanelBean
								, datosGeneralesAvalPanelBean
								, datosLaboralesAvalPanelBean
								, datosEconomicosAvalPanelBean
								, datosDocumentosAvalPanelBean
								, determinaAval
								);
							
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	
	public void guardarPanelSolarConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoPanelSolarBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelPanelSolar.leerExcelCobranza(ArchivosExcelHoja.MASIVO_PANEL_SOLAR_INICIAL,nombreArchivo, contenido, MasivoPanelSolarBean.class, idUsuario, bitacora, new MasivoPanelSolarValidador<MasivoPanelSolarBean>(getSiafaDAO(), filterService,"MASIVO_PANEL_SOLAR"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoPanelSolarBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
						System.out.println("");
						
						DatosGeneralesPanelBean datosGeneralesPanelBean = new DatosGeneralesPanelBean();
						DatosLaboralesPanelBean datosLaboralesPanelBean = new DatosLaboralesPanelBean();
						DatosEconomicosPanelBean datosEconomicosPanelBean = new DatosEconomicosPanelBean();
						DatosDocumentosPanelBean datosDocumentosPanelBean = new DatosDocumentosPanelBean();
						DatosRefPersonalesUnoPanelBean datosRefPersonalesUnoPanelBean = new DatosRefPersonalesUnoPanelBean();
						DatosRefPersonalesDosPanelBean datosRefPersonalesDosPanelBean = new DatosRefPersonalesDosPanelBean();
						DatosVehiculoPanelBean datosVehiculoPanelBean = new DatosVehiculoPanelBean();
						
						
						DatosGeneralesAvalPanelBean datosGeneralesAvalPanelBean = new DatosGeneralesAvalPanelBean();
						DatosLaboralesAvalPanelBean datosLaboralesAvalPanelBean = new DatosLaboralesAvalPanelBean();
						DatosEconomicosAvalPanelBean datosEconomicosAvalPanelBean = new DatosEconomicosAvalPanelBean();
						DatosDocumentosAvalPanelBean datosDocumentosAvalPanelBean = new DatosDocumentosAvalPanelBean();
						

						// ========================= GENERALES AVAL =========================
											datosGeneralesAvalPanelBean.setAntiguedadAniosAval(element.getAntiguedadAniosAval());
											datosGeneralesAvalPanelBean.setAntiguedadMesesAval(element.getAntiguedadMesesAval());
											datosGeneralesAvalPanelBean.setCargoAval(element.getCargoAval());
											datosGeneralesAvalPanelBean.setCelularNumeroAval(element.getCelularNumeroAval());
											datosGeneralesAvalPanelBean.setClaveCiudadAval(element.getClaveCiudadAval());
											datosGeneralesAvalPanelBean.setClaveCodigoPostalAval(element.getClaveCodigoPostalAval());
											datosGeneralesAvalPanelBean.setClaveColoniaAval(element.getClaveColoniaAval());
											datosGeneralesAvalPanelBean.setClaveEstadoAval(element.getClaveEstadoAval());
											datosGeneralesAvalPanelBean.setCurpAval(element.getCurpAval());
											datosGeneralesAvalPanelBean.setCveEdoCivilAval(element.getCveEdoCivilAval());
											datosGeneralesAvalPanelBean.setCveEstadoAval(element.getCveEstadoAval());
											datosGeneralesAvalPanelBean.setCveGradoEstudiosAval(element.getCveGradoEstudiosAval());
											datosGeneralesAvalPanelBean.setCveNacionalidadAval(element.getCveNacionalidadAval());
											datosGeneralesAvalPanelBean.setCveParentescoAval(element.getCveParentescoAval());
											datosGeneralesAvalPanelBean.setCveTipoCalleAval(element.getCveTipoCalleAval());
											datosGeneralesAvalPanelBean.setCveViviendaAval(element.getCveViviendaAval());
											datosGeneralesAvalPanelBean.setDependienteAval(element.getDependienteAval());
											datosGeneralesAvalPanelBean.setEmailAval(element.getEmailAval());
											datosGeneralesAvalPanelBean.setFechaNacimientoAval(Parser.mkDate(element.getFechaNacimientoAval()));
											datosGeneralesAvalPanelBean.setIdTiposDomiciliosAval(element.getIdTiposDomiciliosAval());
											datosGeneralesAvalPanelBean.setLadaCelularAval(element.getLadaCelularAval());
											datosGeneralesAvalPanelBean.setMaternoAval(element.getMaternoAval());
											datosGeneralesAvalPanelBean.setNombreAval(element.getNombreAval());
											datosGeneralesAvalPanelBean.setNombreCalleAval(element.getNombreCalleAval());
											datosGeneralesAvalPanelBean.setNumExternoAval(element.getNumExternoAval());
											datosGeneralesAvalPanelBean.setNumInternoAval(element.getNumInternoAval());
											datosGeneralesAvalPanelBean.setOcupadoCargoSiNoAval(element.getOcupadoCargoSiNoAval());
											datosGeneralesAvalPanelBean.setPaternoAval(element.getPaternoAval());
											datosGeneralesAvalPanelBean.setRfcAval(element.getRfcAval());
											datosGeneralesAvalPanelBean.setSexoAval(element.getSexoAval());

											// ========================= LABORALES AVAL =========================
											datosLaboralesAvalPanelBean.setActividadPrincipalAval(element.getActividadPrincipalAval());
											datosLaboralesAvalPanelBean.setAntiguedadAniosLaboralesAval(element.getAntiguedadAniosLaboralesAval());
											datosLaboralesAvalPanelBean.setAntiguedadMesesLaboralesAval(element.getAntiguedadMesesLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCiudadLaboralesAval(element.getClaveCiudadLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveCodigoPostalLaboralesAval(element.getClaveCodigoPostalLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveColoniaLaboralesAval(element.getClaveColoniaLaboralesAval());
											datosLaboralesAvalPanelBean.setClaveEstadoLaboralesAval(element.getClaveEstadoLaboralesAval());
											datosLaboralesAvalPanelBean.setCveActividadAval(element.getCveActividadAval());
											datosLaboralesAvalPanelBean.setCveContratoAval(element.getCveContratoAval());
											datosLaboralesAvalPanelBean.setCveProfesionAval(element.getCveProfesionAval());
											datosLaboralesAvalPanelBean.setCveTipoCalleLaboralesAval(element.getCveTipoCalleLaboralesAval());
											// Nota: el setter es setEmailAval; uso el getter homónimo.
											datosLaboralesAvalPanelBean.setEmailAval(element.getEmailAval());
											datosLaboralesAvalPanelBean.setEmpresaAval(element.getEmpresaAval());
											datosLaboralesAvalPanelBean.setFechaContratoActualAval(Parser.mkDate(element.getFechaContratoActualAval()));
											datosLaboralesAvalPanelBean.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbvAval());
											datosLaboralesAvalPanelBean.setIdCatSectorEmpresaAval(element.getIdCatSectorEmpresaAval());
											datosLaboralesAvalPanelBean.setIdClienteEmpleadoAval(element.getIdClienteEmpleadoAval());
											datosLaboralesAvalPanelBean.setIdEmpleoInegiAval(element.getIdEmpleoInegiAval());
											datosLaboralesAvalPanelBean.setIdRegimenFiscalAval(element.getIdRegimenFiscalAval());
											datosLaboralesAvalPanelBean.setInicioLaboralAval(Parser.mkDate(element.getInicioLaboralAval()));
											datosLaboralesAvalPanelBean.setLadaOficinaAval(element.getLadaOficinaAval());
											datosLaboralesAvalPanelBean.setNombreCalleLaboralesAval(element.getNombreCalleLaboralesAval());
											datosLaboralesAvalPanelBean.setNumExternoLaboralesAval(element.getNumExternoLaboralesAval());
											datosLaboralesAvalPanelBean.setNumInternoLaboralesAval(element.getNumInternoLaboralesAval());
											datosLaboralesAvalPanelBean.setOficinaExtAval(element.getOficinaExtAval());
											datosLaboralesAvalPanelBean.setOficinaNumeroAval(element.getOficinaNumeroAval());
											datosLaboralesAvalPanelBean.setPuestoAval(element.getPuestoAval());

											// ========================= ECONÓMICOS AVAL =========================
											datosEconomicosAvalPanelBean.setBrutoAval(element.getBrutoAval());
											datosEconomicosAvalPanelBean.setConceptoOtrosIngresosAval(element.getConceptoOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setConceptoVariableAval(element.getConceptoVariableAval());
											datosEconomicosAvalPanelBean.setEfirmaAval(element.getEfirmaAval());
											datosEconomicosAvalPanelBean.setEgresoAlquilerHipotecaAval(element.getEgresoAlquilerHipotecaAval());
											datosEconomicosAvalPanelBean.setEgresoMensualFijoAval(element.getEgresoMensualFijoAval());
											datosEconomicosAvalPanelBean.setIdOrigenRecursosAval(element.getIdOrigenRecursosAval());
											datosEconomicosAvalPanelBean.setNetoAval(element.getNetoAval());
											datosEconomicosAvalPanelBean.setOtrosIngresosAval(element.getOtrosIngresosAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioAval(element.getValorPatrimonioAval());
											datosEconomicosAvalPanelBean.setValorPatrimonioDescripcionAval(element.getValorPatrimonioDescripcionAval());
											datosEconomicosAvalPanelBean.setVariableAval(element.getVariableAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioAval(element.getVehiculoPropioAval());
											datosEconomicosAvalPanelBean.setVehiculoPropioDescripcionAval(element.getVehiculoPropioDescripcionAval());

											// ========================= DOCUMENTOS AVAL =========================
											datosDocumentosAvalPanelBean.setFechaExpiracionAval(Parser.mkDate(element.getFechaExpiracionAval()));
											datosDocumentosAvalPanelBean.setIdDocumentoAval(element.getIdDocumentoAval());
											datosDocumentosAvalPanelBean.setNumeroIdentificacionAval(element.getNumeroIdentificacionAval());

						
						// ================== DATOS GENERALES ==================
						datosGeneralesPanelBean.setAntiguedadAnios(element.getAntiguedadAnios());
						datosGeneralesPanelBean.setAntiguedadMeses(element.getAntiguedadMeses());
						datosGeneralesPanelBean.setAseguradoraAuto(element.getAseguradoraAuto());
						//datosGeneralesPanelBean.setAsistenciaFuneraria(element.getAsistenciaFuneraria());
						//datosGeneralesPanelBean.setAsistenciaIntegral(element.getAsistenciaIntegral());
						//datosGeneralesPanelBean.setCarCover(element.getCarCover());
						datosGeneralesPanelBean.setCargo(element.getCargo());
						datosGeneralesPanelBean.setCatOrigen(element.getCatOrigen());
						datosGeneralesPanelBean.setCelularNumero(element.getCelularNumero());
						//datosGeneralesPanelBean.setCeroDeducible(element.getCeroDeducible());
						datosGeneralesPanelBean.setClaveCiudad(element.getClaveCiudad());
						datosGeneralesPanelBean.setClaveCodigoPostal(element.getClaveCodigoPostal());
						datosGeneralesPanelBean.setClaveColonia(element.getClaveColonia());
						datosGeneralesPanelBean.setClaveEstado(element.getClaveEstado());
						datosGeneralesPanelBean.setCurp(element.getCurp());
						datosGeneralesPanelBean.setCveEdoCivil(element.getCveEdoCivil());
						datosGeneralesPanelBean.setCveEstado(element.getCveEstado());
						datosGeneralesPanelBean.setCveGradoEstudios(element.getCveGradoEstudios());
						datosGeneralesPanelBean.setCveNacionalidad(element.getCveNacionalidad());
						datosGeneralesPanelBean.setCveTipoCalle(element.getCveTipoCalle());
						datosGeneralesPanelBean.setCveVivienda(element.getCveVivienda());
						datosGeneralesPanelBean.setDependiente(element.getDependiente());
						datosGeneralesPanelBean.setEmail(element.getEmail());
						datosGeneralesPanelBean.setFechaNacimiento(Parser.mkDate(element.getFechaNacimiento()));
						//datosGeneralesPanelBean.setGarantiaEstetica(element.getGarantiaEstetica());
						datosGeneralesPanelBean.setIdDatosPerNivel(element.getIdDatosPerNivel());
						datosGeneralesPanelBean.setIdTiposDomicilios(element.getIdTiposDomicilios());
						datosGeneralesPanelBean.setImporteFinanciarNuevo(element.getImporteFinanciarNuevo());
						datosGeneralesPanelBean.setLadaCelular(element.getLadaCelular());
						datosGeneralesPanelBean.setLd(element.getLd());
						//datosGeneralesPanelBean.setLlantaRinLlaves(element.getLlantaRinLlaves());
						//datosGeneralesPanelBean.setLocalizador(element.getLocalizador());
						datosGeneralesPanelBean.setMaterno(element.getMaterno());
						datosGeneralesPanelBean.setMensualidadOrigen(element.getMensualidadOrigen());
						datosGeneralesPanelBean.setNombre(element.getNombre());
						datosGeneralesPanelBean.setNombreCalle(element.getNombreCalle());
						datosGeneralesPanelBean.setNumExterno(element.getNumExterno());
						datosGeneralesPanelBean.setNumInterno(element.getNumInterno());
						datosGeneralesPanelBean.setOcupadoCargoSiNo(element.getOcupadoCargoSiNo());
						datosGeneralesPanelBean.setPaterno(element.getPaterno());
						datosGeneralesPanelBean.setPlazoNuevo(element.getPlazoNuevo());
						datosGeneralesPanelBean.setPlazoOriginal(element.getPlazoOriginal());
						datosGeneralesPanelBean.setRfc(element.getRfc());
						datosGeneralesPanelBean.setSeguroAuto(element.getSeguroAutoOriginal());
						datosGeneralesPanelBean.setSeguroVida(element.getSeguroVidaOriginal());
						datosGeneralesPanelBean.setSexo(element.getSexo());
						datosGeneralesPanelBean.setTarifa(element.getTasa());
						datosGeneralesPanelBean.setValorVehiculo(element.getValorVehiculo());
						datosGeneralesPanelBean.setImporteFinanciarOriginal(element.getImporteFinanciarOriginal());
						datosGeneralesPanelBean.setFechaFirma(element.getFechaFirma());

						// ================== DATOS LABORALES ==================
						datosLaboralesPanelBean.setActividadPrincipal(element.getActividadPrincipal());
						datosLaboralesPanelBean.setAntiguedadAniosLaborales(element.getAntiguedadAniosLaborales());
						datosLaboralesPanelBean.setAntiguedadMesesLaborales(element.getAntiguedadMesesLaborales());
						datosLaboralesPanelBean.setClaveCiudadLaborales(element.getClaveCiudadLaborales());
						datosLaboralesPanelBean.setClaveCodigoPostalLaborales(element.getClaveCodigoPostalLaborales());
						datosLaboralesPanelBean.setClaveColoniaLaborales(element.getClaveColoniaLaborales());
						datosLaboralesPanelBean.setClaveEstadoLaborales(element.getClaveEstadoLaborales());
						datosLaboralesPanelBean.setCveActividad(element.getCveActividad());
						datosLaboralesPanelBean.setCveContrato(element.getCveContrato());
						datosLaboralesPanelBean.setCveProfesion(element.getCveProfesion());
						datosLaboralesPanelBean.setCveTipoCalleLaborales(element.getCveTipoCalleLaborales());
						datosLaboralesPanelBean.setEmailLaborales(element.getEmailLaborales());
						datosLaboralesPanelBean.setEmpresa(element.getEmpresa());
						datosLaboralesPanelBean.setFechaContratoActual(Parser.mkDate(element.getFechaContratoActual()));
						datosLaboralesPanelBean.setIdActividadEcoCnbv(element.getIdActividadEcoCnbv());
						datosLaboralesPanelBean.setIdCatSectorEmpresa(element.getIdCatSectorEmpresa());
						datosLaboralesPanelBean.setIdClienteEmpleado(element.getIdClienteEmpleado());
						datosLaboralesPanelBean.setIdEmpleoInegi(element.getIdEmpleoInegi());
						datosLaboralesPanelBean.setIdRegimenFiscal(element.getIdRegimenFiscal());
						datosLaboralesPanelBean.setInicioLaboral(Parser.mkDate(element.getInicioLaboral()));
						datosLaboralesPanelBean.setLadaOficina(element.getLadaOficina());
						datosLaboralesPanelBean.setNombreCalleLaborales(element.getNombreCalleLaborales());
						datosLaboralesPanelBean.setNumExternoLaborales(element.getNumExternoLaborales());
						datosLaboralesPanelBean.setNumInternoLaborales(element.getNumInternoLaborales());
						datosLaboralesPanelBean.setOficinaExt(element.getOficinaExt());
						datosLaboralesPanelBean.setOficinaNumero(element.getOficinaNumero());
						datosLaboralesPanelBean.setPuesto(element.getPuesto());

						// ================== DATOS ECONÓMICOS ==================
						datosEconomicosPanelBean.setBruto(element.getBruto());
						datosEconomicosPanelBean.setConceptoOtrosIngresos(element.getConceptoOtrosIngresos());
						datosEconomicosPanelBean.setConceptoVariable(element.getConceptoVariable());
						datosEconomicosPanelBean.setEfirma(element.getEfirma());
						datosEconomicosPanelBean.setEgresoAlquilerHipoteca(element.getEgresoAlquilerHipoteca());
						datosEconomicosPanelBean.setEgresoMensualFijo(element.getEgresoMensualFijo());
						datosEconomicosPanelBean.setIdOrigenRecursos(element.getIdOrigenRecursos());
						datosEconomicosPanelBean.setNeto(element.getNeto());
						datosEconomicosPanelBean.setOtrosIngresos(element.getOtrosIngresos());
						datosEconomicosPanelBean.setValorPatrimonio(element.getValorPatrimonio());
						datosEconomicosPanelBean.setValorPatrimonioDescripcion(element.getValorPatrimonioDescripcion());
						datosEconomicosPanelBean.setVariable(element.getVariable());
						datosEconomicosPanelBean.setVehiculoPropio(element.getVehiculoPropio());
						datosEconomicosPanelBean.setVehiculoPropioDescripcion(element.getVehiculoPropioDescripcion());

						// ============= REFERENCIAS PERSONALES (UNO) ============
						datosRefPersonalesUnoPanelBean.setAniosConocerloReferenciaUno(element.getAniosConocerloReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveParentescoReferenciaUno(element.getCveParentescoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setCveTipoTelefonoReferenciaUno(element.getCveTipoTelefonoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setExtensionReferenciaUno(element.getExtensionReferenciaUno());
						datosRefPersonalesUnoPanelBean.setLadaReferenciaUno(element.getLadaReferenciaUno());
						datosRefPersonalesUnoPanelBean.setMaternoReferenciaUno(element.getMaternoReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNombreReferenciaUno(element.getNombreReferenciaUno());
						datosRefPersonalesUnoPanelBean.setNumeroReferenciaUno(element.getNumeroReferenciaUno());
						datosRefPersonalesUnoPanelBean.setPaternoReferenciaUno(element.getPaternoReferenciaUno());

						// ============= REFERENCIAS PERSONALES (DOS) ============
						datosRefPersonalesDosPanelBean.setAniosConocerloReferenciaDos(element.getAniosConocerloReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveParentescoReferenciaDos(element.getCveParentescoReferenciaDos());
						datosRefPersonalesDosPanelBean.setCveTipoTelefonoReferenciaDos(element.getCveTipoTelefonoReferenciaDos());
						datosRefPersonalesDosPanelBean.setExtensionReferenciaDos(element.getExtensionReferenciaDos());
						datosRefPersonalesDosPanelBean.setLadaReferenciaDos(element.getLadaReferenciaDos());
						datosRefPersonalesDosPanelBean.setMaternoReferenciaDos(element.getMaternoReferenciaDos());
						datosRefPersonalesDosPanelBean.setNombreReferenciaDos(element.getNombreReferenciaDos());
						datosRefPersonalesDosPanelBean.setNumeroReferenciaDos(element.getNumeroReferenciaDos());
						datosRefPersonalesDosPanelBean.setPaternoReferenciaDos(element.getPaternoReferenciaDos());

						// ================== DATOS DEL VEHÍCULO ==================
						//datosVehiculoPanelBean.setCveTipoVehiculo(element.getCveTipoVehiculo());
						//datosVehiculoPanelBean.setCveUsoVehiculo(element.getCveUsoVehiculo());
						//datosVehiculoPanelBean.setDescripcionCompletaVehiculo(element.getDescripcionCompletaVehiculo());
						//datosVehiculoPanelBean.setIdDescripcion(element.getIdDescripcion());
						//datosVehiculoPanelBean.setIdTipoBroker(element.getIdTipoBroker());
						datosVehiculoPanelBean.setNuevoUsado(element.getNuevoUsado());

						// ================== DOCUMENTOS ==================
						datosDocumentosPanelBean.setFechaExpiracion(Parser.mkDate(element.getFechaExpiracion()));
						datosDocumentosPanelBean.setIdDocumento(element.getIdDocumento());
						datosDocumentosPanelBean.setNumeroIdentificacion(element.getNumeroIdentificacion());
						
						
						Boolean determinaAval = false;
						if(datosGeneralesAvalPanelBean.getPaternoAval() != null) {
							if(!"".equals(datosGeneralesAvalPanelBean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						
						aperturaConsultaManejador.guardarSolicitudPanelSolar
						(datosGeneralesPanelBean, datosLaboralesPanelBean, datosEconomicosPanelBean, datosRefPersonalesUnoPanelBean, datosRefPersonalesDosPanelBean, datosDocumentosPanelBean, datosVehiculoPanelBean, 
								
								null, datosGeneralesAvalPanelBean, datosLaboralesAvalPanelBean, datosEconomicosAvalPanelBean, datosDocumentosAvalPanelBean
								
								, determinaAval, false);
							
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setLectorExcelPanelSolar(LectorExcel<MasivoPanelSolarBean> lectorExcelPanelSolar) {
		this.lectorExcelPanelSolar = lectorExcelPanelSolar;
	}
	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	public void setAperturaConsultaManejador(AperturaConsultaService aperturaConsultaManejador) {
		this.aperturaConsultaManejador = aperturaConsultaManejador;
	}
	public void setLectorExcelPanelSolarMorales(LectorExcel<MasivoPanelSolarMoralesBean> lectorExcelPanelSolarMorales) {
		this.lectorExcelPanelSolarMorales = lectorExcelPanelSolarMorales;
	}


	public void setLectorExcelLdAutoMorales(LectorExcel<MasivoLdAutoMoralesBean> lectorExcelLdAutoMorales) {
		this.lectorExcelLdAutoMorales = lectorExcelLdAutoMorales;
	}


	public void setLectorExcelLdAutoFisicas(LectorExcel<MasivoLdAutoFisicasBean> lectorExcelLdAutoFisicas) {
		this.lectorExcelLdAutoFisicas = lectorExcelLdAutoFisicas;
	}
	public void setLectorExcelLdCpersoFisicas(LectorExcel<MasivoLdCpersFisicasBean> lectorExcelLdCpersoFisicas) {
		this.lectorExcelLdCpersoFisicas = lectorExcelLdCpersoFisicas;
	}
	
	
}
