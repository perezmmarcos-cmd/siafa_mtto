package finanmadrid.actions.comision;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.comision.ConsultaComisionBean;
import finanmadrid.beans.comision.ConsultaComisionistasBean;
import finanmadrid.comun.dominio.catalogos.CatalogosJSON;
import finanmadrid.dominio.comisionistas.ConsultaComisionistasService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.comision.ConsultaComisionistaForm;
import finanmadrid.persistencia.pojo.SqlConsultaComisionistas;
import finanmadrid.xls.procesos.comisiones.cedida.ConsultaComisionistasXLS;

public class ConsultaComisionistasAction extends SiafaAction {
	private static Log log = LogFactory.getLog(ConsultaComisionistasAction.class);

	ConsultaComisionistasService consultaComisionistasService;

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ConsultaComisionistaForm consultaComisionistaForm = (ConsultaComisionistaForm) form;
		try {
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionistaForm);
		}
		return mapping.findForward("EXITO");
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public void fillGrid(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Consultando a Consulta Comisionistas");
		ConsultaComisionistaForm consultaComisionistaForm = (ConsultaComisionistaForm) form;
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CONSULTA_COMISIONISTAS","CONSULTAR");
			tiempo.start();
			final int start = (request.getParameter("start") == null) ? 0 : Integer.parseInt(request.getParameter("start"));
			SqlConsultaComisionistas sqlConsultaComisionistas = new SqlConsultaComisionistas();
			sqlConsultaComisionistas.setStart(new Long(start));
			sqlConsultaComisionistas.setPaginado(false);
			List<SqlConsultaComisionistas> list;
			Integer cont = new Integer(0);

			if (start == 0) {
				
				cont = consultaComisionistasService.contarComisionistas(cargarBeanComisionistas(consultaComisionistaForm));
				request.getSession().setAttribute("count", cont);

			} else {

				cont = (Integer) request.getSession().getAttribute("count");
			}
			sqlConsultaComisionistas.setPaginado(true);
			list = (List<SqlConsultaComisionistas>) consultaComisionistasService.consultarComisionistas(cargarBeanComisionistas(consultaComisionistaForm), sqlConsultaComisionistas.getStart(), sqlConsultaComisionistas.isPaginado());
			List <ConsultaComisionBean> listPlana=setBeanGridEXT(list);

			CatalogosJSON ct = new CatalogosJSON();
			Integer size = cont.intValue() == -1 ? listPlana.size() : cont.intValue();
			ct.convert(response, listPlana, size);
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionistaForm);
		}

	}
	

	public void generaXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Consultando a Consulta Comisionistas XLS");
		RegistroTiempos tiempo = new RegistroTiempos("COMISION_CONSULTA_COMISIONISTAS_XLS","CONSULTAR");
		tiempo.start();
		
		ConsultaComisionistaForm consultaComisionistaForm = (ConsultaComisionistaForm) form;
		List<SqlConsultaComisionistas> list;
		SqlConsultaComisionistas sqlConsultaComisionistas = new SqlConsultaComisionistas();
		try {
			sqlConsultaComisionistas.setStart(new Long(0L));
			sqlConsultaComisionistas.setPaginado(false);
			list = (List<SqlConsultaComisionistas>) consultaComisionistasService.consultarComisionistas(cargarBeanComisionistas(consultaComisionistaForm), sqlConsultaComisionistas.getStart(), sqlConsultaComisionistas.isPaginado());
			List <ConsultaComisionBean> listPlana=setBeanGridEXT(list);
			ConsultaComisionistasXLS consultaComisionistasXLS = new ConsultaComisionistasXLS(listPlana);
			consultaComisionistasXLS.setSubirRespons(true);
			consultaComisionistasXLS.setContCol(22);
			consultaComisionistasXLS.generarExcel(request, response, "", "", "Consulta Comisionistas XLS");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionistaForm);
		}

		tiempo.detener();
		tiempo.imprimir();
	}

	private ConsultaComisionistasBean cargarBeanComisionistas(ConsultaComisionistaForm consultaComisionistaForm) {
		try {
			ConsultaComisionistasBean consultaComisionistasBean = new ConsultaComisionistasBean();
			consultaComisionistasBean.setContrato(consultaComisionistaForm.getContrato());
			consultaComisionistasBean.setFechaF(consultaComisionistaForm.getFechaFin());
			consultaComisionistasBean.setFechaI(consultaComisionistaForm.getFechaInicio());
			consultaComisionistasBean.setMaternoComi(consultaComisionistaForm.getMaternoComisionista());
			consultaComisionistasBean.setMaternoPres(consultaComisionistaForm.getMaternoPrescriptor());
			consultaComisionistasBean.setNombreComi(consultaComisionistaForm.getNombreComisionista());
			consultaComisionistasBean.setNombrePres(consultaComisionistaForm.getNombrePrescriptor());
			consultaComisionistasBean.setPaternoComi(consultaComisionistaForm.getPaternoComisionista());
			consultaComisionistasBean.setPaternoPres(consultaComisionistaForm.getPaternoPrescriptor());
			return consultaComisionistasBean;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public List <ConsultaComisionBean>  setBeanGridEXT(List<SqlConsultaComisionistas> list) {
		
		List <ConsultaComisionBean> listPlana=new ArrayList<ConsultaComisionBean>();
		try {
			for (SqlConsultaComisionistas elemento : list) {
				ConsultaComisionBean bean = new ConsultaComisionBean();
					bean.setAsesor(elemento.getAsesor());
					bean.setCliente(elemento.getCliente());
					bean.setComisionCedida(elemento.getComisionCedida());
					bean.setComisionista(elemento.getId().getComisionista());
					bean.setComisionPrescriptor(elemento.getComisionPrescriptor());
					bean.setDescripcionAuto(elemento.getDescripcionAuto());
					bean.setDescripcionComiApe(elemento.getDescripcionComiApe());
					bean.setDescripcionSegAuto(elemento.getDescripcionSegAuto());
					bean.setDescripcionSegVida(elemento.getDescripcionSegVida());
					bean.setFechaActivacion(elemento.getFechaActivacion());
					bean.setIdOper(elemento.getId().getIdOper());
					bean.setMontoAuto(elemento.getMontoAuto());
					bean.setMontoComiApe(elemento.getMontoComiApe());
					bean.setMontoFinanciado(elemento.getMontoFinanciado());
					bean.setMontoSegAuto(elemento.getMontoSegAuto());
					bean.setMontoSegVida(elemento.getMontoSegVida());
					bean.setNumeroContrato(elemento.getNumeroContrato());
					bean.setOficina(elemento.getOficina());
					bean.setPlazoFinal(elemento.getPlazoFinal());
					bean.setPrescriptor(elemento.getPrescriptor());
					bean.setTarifa(elemento.getTarifa());
					bean.setTasa(elemento.getTasa());
					bean.setFechaPago(elemento.getFechaPago());
					bean.setImportePago(elemento.getId().getImportePago());
					bean.setPorcentaje(elemento.getId().getPorcentaje());
					bean.setMontoAccesorios(elemento.getMontoAccesorios());
					bean.setMontoGaraExt(elemento.getMontoGaraExt());
				listPlana.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listPlana;
	}
	
	public void setConsultaComisionistasService(ConsultaComisionistasService consultaComisionistasService) {
		this.consultaComisionistasService = consultaComisionistasService;
	}


}
