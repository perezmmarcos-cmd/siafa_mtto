package finanmadrid.dominio.cobranza;

import finanmadrid.persistencia.servicios.CatalogosService;


public interface RulesCobranzaService extends CobranzaService 
{
	public CatalogosService getCatalogosService();
}
