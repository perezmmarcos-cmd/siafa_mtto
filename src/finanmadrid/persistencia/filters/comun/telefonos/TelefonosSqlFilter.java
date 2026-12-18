package finanmadrid.persistencia.filters.comun.telefonos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlTelefonos;


/**
 *  Regresa un teléfono del titular de una solicitud según el tipo especificado en el constructor
 *  
 * @author amarroqu
 *
 */
public class TelefonosSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	private TipoPersona tipoPersona;
	private Rol rol;
	private TipoTelefono tipoTelefono;
	
	

	public TelefonosSqlFilter(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona,final Rol rol, final TipoTelefono tipoTelefono) {
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.rol = rol;
		this.tipoTelefono = tipoTelefono;
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select t.ID_TELEFONO ");
		stringSqlQuery.append(", t.CVE_TIPO_TELEFONO ");
		stringSqlQuery.append(", t.LADA ");
		stringSqlQuery.append(", t.TELEFONO ");
		stringSqlQuery.append(", t.EXTENSION ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from telefonos t ");		
		stringSqlQuery.append("inner join prospecto p on t.id_telefono = p.id_accesorio and p.tipo_accesorio = :tipoAccesorio and p.id_rol = :rol ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where p.id_pros_oper = :idProsOper ");
		stringSqlQuery.append("and p.id_persona = :idPersona ");
		stringSqlQuery.append("and p.tipo_persona = :tipoPersona ");
		stringSqlQuery.append("and p.status_activo = 'S' ");
		if (TipoTelefono.OTRO.equals(tipoTelefono)) {
			//Si no es Casa o Fax puede ser cualquer otro
			stringSqlQuery.append("and t.cve_tipo_telefono not in (3,5) ");
		} else {
			stringSqlQuery.append("and t.cve_tipo_telefono = :tipoTelefono ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("idPersona", idPersona);
		query.setParameter("tipoPersona", tipoPersona.getId());
		
		query.setParameter("tipoAccesorio", TipoAccesorio.TELEFONO.getIdLong());
		query.setParameter("rol", rol.getIdLong());
		if (!TipoTelefono.OTRO.equals(tipoTelefono)){
			query.setParameter("tipoTelefono", tipoTelefono.getIdLong());
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTelefonos.class);		
	}

}
