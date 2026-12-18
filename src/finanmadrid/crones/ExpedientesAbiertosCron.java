package finanmadrid.crones;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.filters.operaciones.criteriosConsulta.ExpedientesAbiertosSqlFilter;
import finanmadrid.persistencia.pojo.SqlExpedientesAbiertos;
import finanmadrid.persistencia.servicios.FilterService;

public class ExpedientesAbiertosCron {
	private FilterService filterService;

	@SuppressWarnings("unchecked")
	public void leyendo() {
		try {
			String operaciones = "";
			Long tamanioTotalLista = 0L; 
			Long cont = 1L;
			List<SqlExpedientesAbiertos> lstExpAbierto = new ArrayList<SqlExpedientesAbiertos>();
			ExpedientesAbiertosSqlFilter sqlFilter = new ExpedientesAbiertosSqlFilter();
			lstExpAbierto = (List<SqlExpedientesAbiertos>) filterService.findBySqlFilter(sqlFilter);
			if(!lstExpAbierto.isEmpty()){
				tamanioTotalLista =new Long(lstExpAbierto.size());
				for (SqlExpedientesAbiertos element : lstExpAbierto) {
					if(new Long(tamanioTotalLista).equals(cont)){
						operaciones += element.getIdOper();
					}else{
						operaciones += element.getIdOper()+",";
						cont++;
					}
				}
				ExpedientesAbiertosSqlFilter sqlFilterUpdate = new ExpedientesAbiertosSqlFilter(operaciones);
				filterService.executeBySqlFilter(sqlFilterUpdate);
			}
				
			

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
}
