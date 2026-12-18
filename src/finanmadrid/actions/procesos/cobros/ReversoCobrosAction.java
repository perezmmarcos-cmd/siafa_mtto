package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.dominio.operaciones.ConsultasOperacionesService;
import finanmadrid.dominio.procesos.cobros.ReversoCobrosManejador;
import finanmadrid.dominio.procesos.cobros.ReversoDetalleCobrosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ReversoCobrosForm;
import finanmadrid.persistencia.ext.dao.SqlCriteriosConsultaExtDAO;
import finanmadrid.persistencia.filters.cobranza.ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter;
import finanmadrid.persistencia.filters.cobranza.ConsultaPendienteNominalCovidSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;
import finanmadrid.persistencia.pojo.SqlCriteriosConsulta;
import finanmadrid.persistencia.pojo.cobranza.SqlPendienteNominalCovid;
import finanmadrid.persistencia.servicios.FilterService;

public class ReversoCobrosAction extends SiafaBaseAction {
		
	private ReversoCobrosManejador reversoCobrosManejador;
	private ReversoDetalleCobrosService reversoDetalleCobrosManejador;
	private ConsultasOperacionesService consultasOperacionesManejador;
	private CobranzaConsultasService cobranzaConsultasManejador;
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.SiafaBaseAction#preOperacion(finanmadrid.forms.BaseForm, javax.servlet.http.HttpSession, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ReversoCobrosForm forma = (ReversoCobrosForm) baseForm;
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));		
		request.removeAttribute("lstContratos");
		request.removeAttribute("lstDatosRever");
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ReversoCobrosForm forma = (ReversoCobrosForm) baseForm;
		
		if (Parser.isCad(forma.getOp())) 
		{
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUser().getUsuario() + " op: "+ forma.getOp());
			if (forma.getOp().equals("consulta"))
			{
				consultar(forma);
			} else if (forma.getOp().equals("reversar")){
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_REVERSOS","GUARDAR");
				
				List<CobrosAmortizacion> cobrosDepuradaList = consultarReversosEnCalculoMoratorio(Parser.mkLong(forma.getIdReverso()));
				if(!cobrosDepuradaList.isEmpty()){
					guardarReversosEnCalculoMoratorio(cobrosDepuradaList, forma.getUser().getIdUsuario());
				}
				reversoDetalleCobrosManejador.ejecutarReverso(forma.getIdOper(), Parser.mkLong(forma.getIdReverso()), forma.getUser(), forma.getRadTemporal());
				
				mostrarPagos(forma);
				tiempo.imprimir();
			} else if (forma.getOp().equals("limpiar")){
				limpiar(forma, true);
			} else if (forma.getOp().equals("CargaCliente")){
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_REVERSOS","CARGAR CLIENTE");
				cargar(forma);
				tiempo.imprimir();
			} else if (forma.getOp().equals("pagos")){
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_REVERSOS","CONSULTAR PAGOS");
				mostrarPagos(forma);
				tiempo.imprimir();
			} else if (forma.getOp().equals("consultar")){
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_REVERSOS","CONSULTAR");
				mostrarConsultar(forma);
				tiempo.imprimir();
			}
		}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ReversoCobrosForm forma = (ReversoCobrosForm) baseForm;
		request.setAttribute("lstContratos", forma.getLstContratos());
		request.setAttribute("lstDatosRever", forma.getLstDatosRever());
		
	}

	
	private void mostrarPagos(ReversoCobrosForm forma) {
		forma.setMuestraConsultar("N");
		forma.setMuestraPagos("S");
		reversoCobrosManejador.cargarLstCobros(forma);
	}
	
	private void limpiar(ReversoCobrosForm forma, boolean full) {
		forma.setTxtContrato("");
		forma.setTxtNombre("");
		forma.setTxtPaterno("");
		forma.setTxtMaterno("");
		forma.setTxtEstatus("");
		forma.setOp("");
		if (full) {
			forma.setLstContratos(null);
			forma.setIdOper(null);
		}
	}
	
	public void cargar(ReversoCobrosForm form) {
		SqlCriteriosConsultaExtDAO vwCriteConsExtDAO = new SqlCriteriosConsultaExtDAO();
		SqlCriteriosConsulta oper = vwCriteConsExtDAO.findOper(form.getIdOper());		
		vaciaOperacion(form, oper);
		form.setLstContratos(null);
		form.setMuestraConsultar("N");
	}
	
	private void vaciaOperacion(ReversoCobrosForm forma, SqlCriteriosConsulta vwCriteCons) {
		forma.setTxtNombre(vwCriteCons.getNombre());
		forma.setTxtPaterno(vwCriteCons.getPaterno());
		forma.setTxtMaterno(vwCriteCons.getMaterno());
		forma.setTxtEstatus(vwCriteCons.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
		forma.setTxtFechaActivacion(Parser.shDate(vwCriteCons.getId().getOperaciones().getFechaActivacion()));
		forma.setTxtImpFinanciado(Parser.toFmtMoneda(vwCriteCons.getMontoFinanciado()));
		forma.setTxtContrato(vwCriteCons.getId().getOperaciones().getNumeroContrato());
	}
	
	public void mostrarConsultar(ReversoCobrosForm forma) {
		forma.setMuestraConsultar("S");
		forma.setMuestraPagos("N");
		limpiar(forma, true);
	}
	
	public void consultar(ReversoCobrosForm forma) throws FinanMadridException {
		forma.setLstContratos(consultasOperacionesManejador.consultarOperacionesDatosCliente(forma.getTxtContrato(), forma.getTxtNombre(), forma.getTxtPaterno(), forma.getTxtMaterno()));
		limpiar(forma, false);
	}
	
	/**
	 * 
	 * @param idReverso
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private List<CobrosAmortizacion> consultarReversosEnCalculoMoratorio(Long idReverso) throws ValidationException, FinanMadridException{
		
		List<CobrosAmortizacion> cobrosDepuradaList = new ArrayList<CobrosAmortizacion>();
		List<CobrosAmortizacion> cobrosList = (List<CobrosAmortizacion>) siafaManejador.findByProperties(CobrosAmortizacion.class
				, "id.detCobros.idDetCobro = ? order by id.amortizaciones.id.numeroRecibo desc", idReverso);
		if(!cobrosList.isEmpty()){
			for (CobrosAmortizacion element : cobrosList) {
				if(element.getId().getDetCobros().getFechaAplicacion()!= null){
					ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter  filter =new ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter(element.getId().getAmortizaciones().getIdOper(),element.getId().getAmortizaciones().getNumeroRecibo());
					List <FmatfTimpagoMoraCalculado> calculadoList = (List <FmatfTimpagoMoraCalculado>) filterService.findBySqlFilter(filter);
					if(!calculadoList.isEmpty()){
						for (FmatfTimpagoMoraCalculado element_calcula : calculadoList) {
							if(element_calcula != null){
								if(element.getId().getDetCobros().getFechaAplicacion().before(element_calcula.getFecha())){
									cobrosDepuradaList.add(element);
								}
							}
						}
					}	
				}
			}
		}
		
		return cobrosDepuradaList;
	}
	
	/**
	 * 
	 * @param cobrosList
	 * @param idUsuario
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void  guardarReversosEnCalculoMoratorio(List<CobrosAmortizacion> cobrosList, Long idUsuario) throws ValidationException, FinanMadridException{
		if(!cobrosList.isEmpty()){
			for (CobrosAmortizacion element : cobrosList) {
				ConsultaPendienteNominalCovidSqlFilter filter =new ConsultaPendienteNominalCovidSqlFilter(element.getIdOper(),element.getNumeroRecibo());
				List <SqlPendienteNominalCovid> lista = (List <SqlPendienteNominalCovid>) filterService.findBySqlFilter(filter);
				if(!lista.isEmpty()){
					for (SqlPendienteNominalCovid element_pendiente_real : lista) {
						if(element_pendiente_real != null){
							cobranzaConsultasManejador.guardarIndicadorReversosMoratorios(element.getIdOper(),element.getNumeroRecibo(),idUsuario, (element_pendiente_real.getPendienteTotal()==null?0.0:Parser.round2(element_pendiente_real.getPendienteTotal())),(element_pendiente_real.getPagadoTotalConMoratorio()==null?0.0:Parser.round2(element_pendiente_real.getPagadoTotalConMoratorio()) ));
						}
					}
				}
			}
		}
	}
	
	public void setReversoCobrosManejador(ReversoCobrosManejador reversoCobrosManejador) {
		this.reversoCobrosManejador = reversoCobrosManejador;
	}

	public void setReversoDetalleCobrosManejador(ReversoDetalleCobrosService reversoDetalleCobrosManejador) {
		this.reversoDetalleCobrosManejador = reversoDetalleCobrosManejador;
	}

	public void setConsultasOperacionesManejador(ConsultasOperacionesService consultasOperacionesManejador) {
		this.consultasOperacionesManejador = consultasOperacionesManejador;
	}
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}



