package hildebrando.framework.util.remote;

import java.util.List;

import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.persistencia.ext.dao.FmatfTRefPolizasExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;



public class RPoliza {
	
	/**
	 * Valida si la poliza ya  existe 
	 * 
	 * @param  
	 * @return
	 */	
	public String[] existePolizaSegurosVida(String idProsOper){
		RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_VIDA","WS");
		tiempo.start();
		String existe[] = {"","",DataHard.ADDWS_SEG_VIDA_IMPRE};
		VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();
		FmatfTRefPolizasExtDAO rpdao = new FmatfTRefPolizasExtDAO();
		FmatfTRefPolizas poliza=new FmatfTRefPolizas();
		VwProsVehiculoCotizacion vpcv = vpvcDAO.findByPOper(Long.valueOf(idProsOper));
		List<FmatfTRefPolizas> list=null;
		if (vpcv == null)
			vpcv = new VwProsVehiculoCotizacion();
		if(vpcv.getCotizaciones() != null && vpcv.getCotizaciones().getIdCotizacion() != null){
			list=rpdao.findByCotiza(vpcv.getCotizaciones().getIdCotizacion());
		}
		if(list.size()>0)
		{
			poliza=list.get(0);
			existe[0] = poliza.getRefPoliza();
			OperacionesExtDAO odao = new OperacionesExtDAO();
			Operaciones oper = odao.findByIdProsOper(vpcv.getIdProsOper());
			existe[1] = oper.getIdOper() + ""; 
			
		}		
		tiempo.detener();
		tiempo.imprimir();
		return existe;
	}

}
