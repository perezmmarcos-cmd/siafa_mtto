package finanmadrid.actions.pld;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.ReporteEfectivosForm;
import finanmadrid.persistencia.filters.pld.ReporteEfectivosSqlFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.SqlReporteEfectivos;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteEfectivosAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(ReporteEfectivosAction.class);
	protected FilterService filterService;
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ReporteEfectivosForm forma=(ReporteEfectivosForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Pld Reporte Efectivos  ...");		

		if (forma.getOp() != null){
			if("generarReporte".equals(forma.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("PLD_REPORTE_EFECTIVOS","CONSULTAR_CSV");
				tiempo.start();
				
				ReporteEfectivosSqlFilter filter = new ReporteEfectivosSqlFilter
				(forma.getNombre(),forma.getPaterno(),forma.getMaterno(),forma.getContrato(),forma.getFechaInicio(),forma.getFechaFin(),forma.getComboBancos(),forma.getImporte());
				List <SqlReporteEfectivos> listaPaso1 = (List <SqlReporteEfectivos>) filterService.findBySqlFilter(filter);
				
				response.setHeader("Content-Disposition", "attachment; filename=" + "pld_reporte_efectivos.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("Banco,Fecha Cobro,Cliente,Numero Contrato,Importe Cobro,Importe Efectivo,Propietario,Tipo Pago");				
				for (SqlReporteEfectivos conta : listaPaso1) {
						out.println(mkRegister(conta));
				}
				out.close();
				
				tiempo.detener();
				tiempo.imprimir();

			}else if("consultar".equals(forma.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("PLD_REPORTE_EFECTIVOS","CONSULTAR");
				tiempo.start();

				ReporteEfectivosSqlFilter filter = new ReporteEfectivosSqlFilter
				(forma.getNombre(),forma.getPaterno(),forma.getMaterno(),forma.getContrato(),forma.getFechaInicio(),forma.getFechaFin(),forma.getComboBancos(),forma.getImporte());
				List <SqlReporteEfectivos> listaPaso1 = (List <SqlReporteEfectivos>) filterService.findBySqlFilter(filter);
				forma.setListaReporteEfectivos(listaPaso1);
				
				tiempo.detener();
				tiempo.imprimir();

			}

		}
	}

	
	public String mkRegister(SqlReporteEfectivos conta) throws FinanMadridException {
		log.debug("Generar Reporte de Efectivos...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getBanco()!=null){
				contableTxt.append(conta.getBanco());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaCobro()!=null){
				contableTxt.append(Parser.shDate(conta.getFechaCobro()));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
		
			if(conta.getCliente()!=null){
				contableTxt.append(conta.getCliente());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImpCobro()!=null){
				contableTxt.append(conta.getImpCobro());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImpCobroEfectivo()!=null){
				contableTxt.append(conta.getImpCobroEfectivo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPropietario()!=null){
				contableTxt.append(conta.getPropietario());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTipoPago()!=null){
				contableTxt.append(conta.getTipoPago());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
	
	
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion contable");
		}
	}
	
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ReporteEfectivosForm forma=(ReporteEfectivosForm)baseForm;
		forma.setListaBancos(catalogosService.getCatalogoComoClaveDescripcion(CatBancos.class, "idBanco", "descripcion", 
				Order.asc("descripcion"), true, "idBanco",1L,2L,45L,67L,76L,78L,75L,83L,85L));

		
	}


}