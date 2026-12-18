package finanmadrid.persistencia.filters.cliente;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;


/**
 *  Regresa un teléfono del titular de una solicitud según el tipo especificado en el constructor
 *  
 * @author amarroqu
 *
 */
public class ProspectoFisicoSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	private Rol rol;
	
	

	public ProspectoFisicoSqlFilter(final Long idProsOper, final Long idPersona,final Rol rol) {
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.rol = rol;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select t.ID_PROS_FISICO ");
		stringSqlQuery.append(", t.CVE_VIVIENDA ");
		stringSqlQuery.append(", t.CVE_EDO_CIVIL ");
		stringSqlQuery.append(", t.CVE_LUGAR_NACIMIENTO ");
		stringSqlQuery.append(", t.CVE_NACIONALIDAD ");
		stringSqlQuery.append(", t.CVE_GRADO_ESTUDIOS ");
		stringSqlQuery.append(", t.CVE_PROFESION ");
		stringSqlQuery.append(", t.SEXO ");
		stringSqlQuery.append(", t.DEPENDIENTES ");
		stringSqlQuery.append(", t.CURP ");
		stringSqlQuery.append(", t.INICIO_LABORAL ");
		stringSqlQuery.append(", t.CONTRATO_ACTUAL ");
		stringSqlQuery.append(", t.CORREO ");
		stringSqlQuery.append(", t.CARGO_PUBLICO ");
		stringSqlQuery.append(", t.id_tipo_cartera ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospectos_fisicos t ");		
		stringSqlQuery.append("inner join prospecto p on t.ID_PROS_FISICO = p.id_accesorio and p.tipo_accesorio = :tipoAccesorio and p.id_rol = :rol and p.tipo_persona = :tipoPersona ");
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
		query.setParameter("tipoPersona", TipoPersona.FISICA.getId());
		query.setParameter("tipoAccesorio", TipoAccesorio.PROSPECTO_FISICO.getIdLong());
		query.setParameter("rol", rol.getIdLong());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProspectosFisicos.class);		
	}

}
