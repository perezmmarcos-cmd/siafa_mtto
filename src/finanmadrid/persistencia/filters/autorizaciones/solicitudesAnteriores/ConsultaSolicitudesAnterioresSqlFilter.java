package finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaSolicitudesAnteriores;

/**
 * 
 * @author flagunas
 *
 */
public class ConsultaSolicitudesAnterioresSqlFilter extends SqlFilter{

	private Long idProsOper;
	private Long idCliente;
	private TipoPersona tipoPersona;
	
	public ConsultaSolicitudesAnterioresSqlFilter(Long idProsOper, Long idTitular, TipoPersona tipoPersona){
		super();
		this.idProsOper = idProsOper;
		this.idCliente = idTitular;
		this.tipoPersona = tipoPersona;
	}
	
	
	protected void addCountProjection(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select p.id_pros_oper as ID_PROS_OPER ");
		stringSqlQuery.append(",po.cve_status as CVE_STATUS ");
		stringSqlQuery.append(",p.id_rol as ID_ROL ");
		stringSqlQuery.append(",ops.id_oper as ID_OPER ");
		stringSqlQuery.append(",po.fecha_entrada as FECHA_ENTRADA ");
		stringSqlQuery.append(",vmf.monto as IMPORTE_OPERACION ");
		stringSqlQuery.append(",vi.insoluto as SALDO_INSOLUTO ");
		stringSqlQuery.append(",si.saldos_impagados as IMPORTE_IMPAGADOS ");
		stringSqlQuery.append(",si.recibos_impagados as NUMERO_IMPAGADOS ");
		stringSqlQuery.append(",p.tipo_persona as TIPO_PERSONA ");
		stringSqlQuery.append(",decode(p.tipo_persona,1,p.id_persona,null) as ID_PERSONA_FISICA ");
		stringSqlQuery.append(",decode(p.tipo_persona,2,p.id_persona,null) as ID_PERSONA_MORAL ");
	}
	
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto p ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on p.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left outer join operaciones ops on ops.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left outer join vw_monto_financiado vmf on po.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("left outer join VW_INSOLVENCIAS vi on ops.id_oper = vi.id_oper ");
		stringSqlQuery.append("left outer join saldos_impagados si on ops.id_oper = si.id_oper ");
		stringSqlQuery.append("where p.id_rol in ("+Rol.TITULAR.getIdLong()+","+Rol.AVAL.getIdLong()+") ");
		stringSqlQuery.append("and p.tipo_accesorio in ("+TipoAccesorio.PROSPECTO_FISICO.getIdLong()+","+TipoAccesorio.PROSPECTOS_MORALES.getIdLong()+") ");
		stringSqlQuery.append("and p.status_activo like 'S' ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("and p.id_persona = :idCliente ");
		stringSqlQuery.append("and p.id_pros_oper != :idProsOper ");
		stringSqlQuery.append("and p.tipo_persona = :tipoPersona ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("idCliente", idCliente);
		query.setParameter("tipoPersona", tipoPersona.getId());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaSolicitudesAnteriores.class);
		
	}
	
}
