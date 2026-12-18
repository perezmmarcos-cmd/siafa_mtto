package finanmadrid.dominio.cobranza;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.VisitadoresForm;
import finanmadrid.persistencia.filters.cobranza.VisitadoresSqlFilter;
import finanmadrid.persistencia.filters.cobranza.VisitadosSqlFilter;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatfTCatCobranza;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SqlVisitadores;
import finanmadrid.persistencia.pojo.SqlVisitados;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class VisitadoresManejador extends SiafaManejador implements VisitadoresService
{
	private static Log log = LogFactory.getLog(VisitadoresManejador.class);
	private FilterService filterService;

	@Override
	public void reloadCombos(VisitadoresForm visitadoresForm)
			throws FinanMadridException {
		// campos de visitados
		VisitadosSqlFilter  visitadoresSqlFilter =new VisitadosSqlFilter();
		List <SqlVisitados> listaVisitados = (List <SqlVisitados>) filterService.findBySqlFilter(visitadoresSqlFilter);
		visitadoresForm.setVisitadosList(listaVisitados);
		//combo de visitadores
		VisitadoresSqlFilter visitadoresFilter =new VisitadoresSqlFilter();
		List<NombreValor> listaVisitadorFormateado = new ArrayList<NombreValor>();
		List<SqlVisitadores> listVisitador = (List<SqlVisitadores>) filterService.findBySqlFilter(visitadoresFilter);
		visitadoresForm.setVisitadoresList(listVisitador);
		for(SqlVisitadores elemento :listVisitador )	
		{
			listaVisitadorFormateado.add(new NombreValor(elemento.getCatUsuarios().getUsuario(), elemento.getIdCobrador()+ ""));
			visitadoresForm.setVisitadorSelected(elemento.getIdCobrador());
			visitadoresForm.setVisitadoresListFormat(listaVisitadorFormateado);
		}
	}

	@Override
	public void guardarAsignacionVisitadores(VisitadoresForm visitadoresForm)
			throws FinanMadridException {
		log.debug("Guardando Asignacion Visitadores...");
		if(!visitadoresForm.getVisitadosList().isEmpty()){
			for(int i=0; i<visitadoresForm.getVisitadosList().size(); i++)
			{
				RelDetalleCartera relDetalleCartera = (RelDetalleCartera) findById(visitadoresForm.getVisitadosList().get(i).getDetalle().getIdRelDetalleCartera(), RelDetalleCartera.class); 
				Cobradores cobradores = (Cobradores) findById(visitadoresForm.getVisitadosList().get(i).getCobradores().getIdCobrador(), Cobradores.class);
				Short visitador = 2;
				relDetalleCartera.setCobradores(new Cobradores(visitadoresForm.getVisitadosList().get(i).getCobradores().getIdCobrador()));
				relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza(visitador));
				relDetalleCartera.setEmpresasCartera(new EmpresasCartera(cobradores.getEmpresasCartera().getIdEmpresaCartera()));
				guardar(relDetalleCartera);
			}
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
