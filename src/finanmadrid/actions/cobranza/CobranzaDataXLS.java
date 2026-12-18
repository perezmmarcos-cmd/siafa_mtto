package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.cobranza.CobranzaRptService;
import finanmadrid.dominio.cobranza.CobranzaRptManejador.DatosRpt;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.CobranzaReporteForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.xls.comun.ComunItems;

@SuppressWarnings("unchecked")
public class CobranzaDataXLS extends SiafaBaseAction {
	private CobranzaRptService cobranzaRptManejador;
	private FacultadesService facultadesManejador;
	private static String facultad = "REP_COBRANZA";
	
	
	
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		CobranzaReporteForm forma=(CobranzaReporteForm)form;

		if("generarArchivo".equals(forma.getOp())){
			try {
				CobranzaReporteForm cobranzaReporteForm = (CobranzaReporteForm) form;
				Logger.log(Logger.INFO, getClass().getName() + " generaRelacion");
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition", "attachment; filename=EstadisticaCobranza.xls");
				HSSFWorkbook wb = new HSSFWorkbook();
				CatUsuarios catUsuarios =   cobranzaReporteForm.getUser();
				ServletOutputStream soStream = response.getOutputStream();
				int irow = 1;
				HSSFSheet sheet = null;
				short idEmpresa = cobranzaReporteForm.getIdEmpresa() == null || cobranzaReporteForm.getIdEmpresa().equals("") ? 0 : Short.valueOf(cobranzaReporteForm.getIdEmpresa());
				short idCobrador = cobranzaReporteForm.getIdCobrador() == null || cobranzaReporteForm.getIdCobrador().equals("") ? 0 : Short.valueOf(cobranzaReporteForm.getIdCobrador());
				HashMap<String, Long> sheetMap = new HashMap<String, Long>();
				List<Cartera> carteras;
				if (cobranzaReporteForm.getTipoCartera() != null && cobranzaReporteForm.getTipoCartera() != 0) {
					carteras = (List<Cartera>) siafaManejador.findByProperty("idCartera", cobranzaReporteForm.getTipoCartera(), Cartera.class);
				} else {
					carteras = (List<Cartera>) getCarteras(catUsuarios,facultad);
				}
				for (Cartera carte : carteras) {
					irow = 1;
					sheet = null;
					if (sheetMap.containsKey(carte.getDescripcion())) {
						sheet = wb.getSheet(carte.getDescripcion());
						irow = sheetMap.get(carte.getDescripcion()).intValue();
					} else {
						sheet = wb.createSheet(carte.getDescripcion());
						if (cobranzaReporteForm.getTipoReporte()) {
							tilereporteConcentrado(wb, sheet, cobranzaReporteForm, carte);
						} else {
							tilerReporte(wb, sheet, cobranzaReporteForm, carte);
						}
					}
					if(cobranzaReporteForm.getTipoReporte()){
						irow=bodyReporteConcentrado( wb, sheet, cobranzaReporteForm, carte, irow, request,idEmpresa,idCobrador,cobranzaReporteForm.getPeriodo()) ;
					}
					else{
						irow=bodyReporte( wb, sheet, cobranzaReporteForm, carte, irow, request,idEmpresa,idCobrador,cobranzaReporteForm.getPeriodo() );
					}	
					sheetMap.put(carte.getDescripcion(), new Long(irow));
				}
				wb.write(soStream);
				soStream.close();
			} catch (Exception e) {
				Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacion " + e.getMessage());
				e.printStackTrace();
			}
			
			
		}
		
		
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CobranzaReporteForm forma=(CobranzaReporteForm)baseForm;
		CatUsuarios catUsuarios= forma.getUser();
//		catUsuarios.getRelUsuarioPerfileses();
		List<Cartera> list=
		getCarteras(catUsuarios,facultad);			
		request.setAttribute("carteras", list);
		forma.setListaHistorico(getHistorico());
		forma.setForward("exito");
	}


	/**
	 * 
	 * @param catUsuarios
	 * @return
	 * @throws FinanMadridException
	 */
	private List<Cartera> getCarteras(CatUsuarios catUsuarios, String facultad) throws FinanMadridException {
		List<Cartera> list = null;
		if(facultadesManejador.validaFacultades(catUsuarios, facultad)){
			list = (List<Cartera>) catalogosService.findCatalog(Cartera.class);
		} else {
			list = cobranzaRptManejador.getCartera(catUsuarios);
		}
		return list;
	}

	private List<FmatfTHistoricoCartera> getHistorico(){

		String cond = "activa like 'S' or activa like 'N' order by idCobranza desc ";
		return (List<FmatfTHistoricoCartera>)siafaManejador.findByWhere(cond, FmatfTHistoricoCartera.class);
	}

	/**
	 * 
	 * Regresa el id_cobranza que se encuentra en el rango de fecha de entrada y
	 * salida del FmatfTHistoricoCartera
	 */
	public String getIdCobranza(CobranzaReporteForm cobranzaReporteForm) {
		String cond = " fechaEntrada < '" + cobranzaReporteForm.getTxtFechaReporte1() + "' and fechaSalida > '" + cobranzaReporteForm.getTxtFechaReporte1() + "'  ", idCobranza = "";
		Long maxID = 0L, maxID2 = 0L;
		List<FmatfTHistoricoCartera> list = (List<FmatfTHistoricoCartera>) siafaManejador.findByWhere(cond, FmatfTHistoricoCartera.class);
		try {
			maxID = siafaManejador.getMaxID(FmatfTHistoricoCartera.class, "idCobranza");
			maxID2 = maxID - 1;
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		for (FmatfTHistoricoCartera hc : list) {
			idCobranza = hc.getIdCobranza() + "";
		}
		if (idCobranza.equals("") || idCobranza == "") {
			idCobranza = maxID2.toString();
		}

		return idCobranza;
	}

	/**
	 * 
	 */
	private void tilereporteConcentrado(HSSFWorkbook wb, HSSFSheet sheet, CobranzaReporteForm cobranzaReporteForm, Cartera carte) {
		if (cobranzaReporteForm.isInfoReporte()) {
			ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesCobraCon(carte.getIdCartera() == null ? DatosRpt.DATA_ALL : DatosRpt.DATA, true), 0);
		} else {
			ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesCobraCon(carte.getIdCartera() == null ? DatosRpt.DATA_ALL : DatosRpt.DATA, false), 0);
		}
	}

	/**
	 * 
	 * @param wb
	 * @param sheet
	 * @param cobranzaReporteForm
	 * @param carte
	 */
	private void tilerReporte(HSSFWorkbook wb, HSSFSheet sheet, CobranzaReporteForm cobranzaReporteForm, Cartera carte) {
		if (cobranzaReporteForm.isInfoReporte()) {
			ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesCobra(carte.getIdCartera() == null ? DatosRpt.DATA_ALL : DatosRpt.DATA), 0);
		} else if (!cobranzaReporteForm.isInfoReporte()) {
			ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesCobra(carte.getIdCartera() == null ? DatosRpt.SHORT_ALL : DatosRpt.SHORT), 0);
		}
	}

	/**
	 * 
	 * @param wb
	 * @param sheet
	 * @param cobranzaReporteForm
	 * @param carte
	 * @param irow
	 * @param request
	 * @return
	 * @throws FinanMadridException
	 * @throws UserException
	 */
	private int bodyReporteConcentrado(HSSFWorkbook wb,HSSFSheet sheet,CobranzaReporteForm cobranzaReporteForm,Cartera carte,int irow,HttpServletRequest request,short idEmpresa,short idCobrador, String periodo ) throws FinanMadridException, UserException{				
		return 	 cobranzaRptManejador.mkRptCobranzaConData( irow,  wb,cobranzaReporteForm.getUser() ,    carte,  sheet, idEmpresa, idCobrador,cobranzaReporteForm.isInfoReporte(),periodo);			
	}

	/**
	 * 
	 * @param wb
	 * @param sheet
	 * @param cobranzaReporteForm
	 * @param carte
	 * @param irow
	 * @param request
	 * @return
	 * @throws FinanMadridException
	 * @throws UserException
	 */

	private int bodyReporte(HSSFWorkbook wb, HSSFSheet sheet, CobranzaReporteForm cobranzaReporteForm, Cartera carte, int irow, HttpServletRequest request, short idEmpresa, short idCobrador, String idCobranza) throws FinanMadridException, UserException {

		if (cobranzaReporteForm.isInfoReporte()) {
			irow = cobranzaRptManejador.mkRptCobranzaData(irow, wb, cobranzaReporteForm.getUser(), carte, sheet, idEmpresa, idCobrador, idCobranza);
		} else if (!cobranzaReporteForm.isInfoReporte()) {
			irow = cobranzaRptManejador.mkRptCobranzaStat(irow, cobranzaReporteForm.getUser(), carte, wb, sheet, idEmpresa, idCobrador);
		}
		return irow;
	}

	/**
	 * 
	 * @return
	 */
	public CobranzaRptService getCobranzaRptManejador() {
		return cobranzaRptManejador;
	}

	/**
	 * 
	 * @param cobranzaRptManejador
	 */
	public void setCobranzaRptManejador(CobranzaRptService cobranzaRptManejador) {
		this.cobranzaRptManejador = cobranzaRptManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}
	
	
}