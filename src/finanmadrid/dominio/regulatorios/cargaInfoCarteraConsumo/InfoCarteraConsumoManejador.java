package finanmadrid.dominio.regulatorios.cargaInfoCarteraConsumo;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.regulatorios.CalificaBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCalificaBuroConsumo;
import finanmadrid.persistencia.pojo.FmatfTCalificaBuroConsumoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.servicios.FilterService;

public class InfoCarteraConsumoManejador extends SiafaManejador implements InfoCarteraConsumoService {

	private static Log log = LogFactory.getLog(InfoCarteraConsumoManejador.class);
	private FilterService filterService;
	
	@Override
	public void guardarCalificaBuro(Long idPeriodo, Long idUsuario,	CalificaBean calificaBuroBean) throws FinanMadridException {
		log.debug("Guardando califica buro..."); 
		try {
			FmatfTCalificaBuroConsumo calificaBuro = new FmatfTCalificaBuroConsumo();
			BeanUtils.copyProperties(calificaBuro, calificaBuroBean);
			String idOper = calificaBuro.getCuenta().substring(calificaBuro.getCuenta().length()-5);
			calificaBuro.setId(new FmatfTCalificaBuroConsumoId(Integer.valueOf(idOper), idPeriodo.intValue()));
			calificaBuro.setFechaCreacion(new Date());
			calificaBuro.setCatUsuarios(new CatUsuarios(idUsuario));
			calificaBuro.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			Operaciones oper = (Operaciones) findById(Long.valueOf(idOper), Operaciones.class);
			Prospecto pros = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id_rol = 1 and status_activo = 'S' and tipo_accesorio = 4" , oper.getProspectoOperaciones().getIdProsOper());
			calificaBuro.setIdPersona(pros.getId().getIdPersona());
			
			if(calificaBuro.getMesesUltimoAtrasoBancos().equals(-1L)) {
				calificaBuro.setInformacionSic("NO");	
			}else{
				calificaBuro.setInformacionSic("SI");
			}
			
			guardar(calificaBuro);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar Califica Buro");
		}
		
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
