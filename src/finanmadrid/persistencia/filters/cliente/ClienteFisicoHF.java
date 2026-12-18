package finanmadrid.persistencia.filters.cliente;

import org.hibernate.Query;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.HqlFilter;


/**
 *  Regresa un teléfono del titular de una solicitud según el tipo especificado en el constructor
 *  
 * @author amarroqu
 *
 */
public class ClienteFisicoHF extends HqlFilter {
	private Long idPersona;
	private String rfc;
	
	public ClienteFisicoHF(Long idPersona) {
		this.idPersona = idPersona;
	}
	
	public ClienteFisicoHF(String rfc) {
		this.rfc = rfc;
	}



	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" select new finanmadrid.persistencia.pojo.cliente.SqlFisicas(" );
			stringHqlQuery.append("f.idPersona ");
			stringHqlQuery.append(",f.rfc ");
			stringHqlQuery.append(",f.nombre ");
			stringHqlQuery.append(",f.paterno ");
			stringHqlQuery.append(",f.materno ");
			stringHqlQuery.append(",f.fechaNacimiento ");
			stringHqlQuery.append(",f.actividad ");
			stringHqlQuery.append(",cb.cveClaveBanxico ");
		stringHqlQuery.append(" ) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Fisicas f ");
		stringHqlQuery.append("left join f.catClavesBanxico cb ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (idPersona != null){
			stringHqlQuery.append("where f.idPersona = :idPersona ");
		}
		if (Str.tieneValor(rfc)) {
			stringHqlQuery.append("where f.rfc = :rfc ");
		}		
		
	}
	@Override
	protected void addOptionalParameters(Query query) {
		if (idPersona != null){
			query.setParameter("idPersona", idPersona);
		}
		if (Str.tieneValor(rfc)){
			query.setParameter("rfc", rfc);
		}
		
	}







}
