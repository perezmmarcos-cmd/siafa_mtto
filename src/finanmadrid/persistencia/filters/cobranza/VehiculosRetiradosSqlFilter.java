package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlVehiculosRetirados;

public class VehiculosRetiradosSqlFilter extends SqlFilter {
	
	private VehiculosRetiradosBean parametroPersona;
	
	public VehiculosRetiradosSqlFilter(final VehiculosRetiradosBean parametroPersona) {
		this.parametroPersona = parametroPersona;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlVehiculosRetirados.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (parametroPersona != null){
			 if (StringUtils.isNotEmpty(parametroPersona.getNombre())){
				 query.setParameter("nombre","%" + parametroPersona.getNombre() + "%");
			 }
			 if (StringUtils.isNotEmpty(parametroPersona.getPaterno())){
				 query.setParameter("paterno","%" + parametroPersona.getPaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(parametroPersona.getMaterno())){
				 query.setParameter("materno","%" + parametroPersona.getMaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(parametroPersona.getContrato())){
				 query.setParameter("contrato","%" + parametroPersona.getContrato() + "%");
			 }
		 }
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String prefix = " and ";
		if (StringUtils.isNotEmpty(parametroPersona.getNombre()) ){
			stringSqlQuery.append(prefix + "gt.NOMBRE like  :nombre ");
		}
		if (StringUtils.isNotEmpty(parametroPersona.getPaterno()) ){
			stringSqlQuery.append(prefix + "gt.PATERNO like :paterno ");
		}
		if (StringUtils.isNotEmpty(parametroPersona.getMaterno()) ){
			stringSqlQuery.append(prefix + "gt.MATERNO like :materno ");
		}	
		if (StringUtils.isNotEmpty(parametroPersona.getContrato()) ){
			stringSqlQuery.append(prefix + "op.NUMERO_CONTRATO like :contrato ");
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select     ");
		stringSqlQuery.append("	op.NUMERO_CONTRATO as NUMERO_CONTRATO   ");
		stringSqlQuery.append("	, rr.DESCRIPCION as DESCRIPCION_ESTATUS_RETIRO   ");
		stringSqlQuery.append("	, op.ID_OPER as ID_OPER   ");
		stringSqlQuery.append("	, case when se.MONTO_VENTA is null then 0 else se.MONTO_VENTA end as MONTO_VENTA    ");
		stringSqlQuery.append("	, pr.ID_PROS_OPER as ID_PROS_OPER   ");
		stringSqlQuery.append("	, gt.NOMBRE NOMBRE   ");
		stringSqlQuery.append("	, gt.PATERNO as PATERNO   ");
		stringSqlQuery.append("	, gt.MATERNO as MATERNO   ");
		stringSqlQuery.append("	, rd.DESCRIPCION as DESCRIPCION_ESTATUS_DEFINITIVO   ");
		stringSqlQuery.append("	, rd.ID_STATUS_DEFINITIVO as ID_STATUS_DEFINITIVO   ");
		stringSqlQuery.append("	, se.ID_STATUS_RETIRADO AS ID_STATUS_RETIRADO   ");
		stringSqlQuery.append("	, se.FECHA_VENTA as FECHA_VENTA   ");
		stringSqlQuery.append("	, marc.DESCRIPCION as MARCA   ");
		stringSqlQuery.append("	, mo.DESCRIPCION as MODELO   ");
		stringSqlQuery.append("	, mo.ANIO as ANIO    ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op  ");
		stringSqlQuery.append("	inner join prospecto_operaciones pr ON op.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vw ON op.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("	inner join vehiculos ve ON vw.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append("	inner join cat_marcas marc ON ve.CVE_MARCA = marc.CVE_MARCA ");
		stringSqlQuery.append("	inner join cat_modelos mo ON ve.cve_modelo = mo.cve_modelo and ve.cve_marca=mo.cve_marca and ve.anio=mo.anio ");
		stringSqlQuery.append("	left join seguimientos_vehiculo se ON op.id_oper = se.id_oper  ");
		stringSqlQuery.append("	left  join cat_retirados rr ON  se.id_status_retirado = rr.id_status_retirado ");
		stringSqlQuery.append("	left  join cat_retirados_definitivo rd ON se.id_status_definitivo = rd.id_status_definitivo  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto gt ON gt.ID_PROS_OPER = op.id_pros_oper   ");
		stringSqlQuery.append("	where pr.cve_status in (25) ");

	}

	
}
