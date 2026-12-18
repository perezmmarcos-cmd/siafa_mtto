package finanmadrid.persistencia.filters.cliente;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosMorales;


/**
 *  Regresa un teléfono del titular de una solicitud según el tipo especificado en el constructor
 *  
 * @author amarroqu
 *
 */
public class ProspectoMoralSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	private Rol rol;
	
	

	public ProspectoMoralSqlFilter(final Long idProsOper, final Long idPersona,final Rol rol) {
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.rol = rol;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select t.ID_PROS_MORAL ");
		stringSqlQuery.append(", t.PAGINA_WEB ");
		stringSqlQuery.append(", t.CORREO ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospectos_morales t ");		
		stringSqlQuery.append("inner join prospecto p on t.ID_PROS_MORAL = p.id_accesorio and p.tipo_accesorio = :tipoAccesorio and p.id_rol = :rol and p.tipo_persona = :tipoPersona ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where p.id_pros_oper = :idProsOper ");
		stringSqlQuery.append("and p.id_persona = :idPersona ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("idPersona", idPersona);
		query.setParameter("tipoPersona", TipoPersona.MORAL.getId());
		query.setParameter("tipoAccesorio", TipoAccesorio.PROSPECTOS_MORALES.getIdLong());
		query.setParameter("rol", rol.getIdLong());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProspectosMorales.class);		
	}

}
