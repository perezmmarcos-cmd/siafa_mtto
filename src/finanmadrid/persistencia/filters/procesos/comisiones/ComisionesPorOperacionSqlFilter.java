package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;

public class ComisionesPorOperacionSqlFilter extends SqlFilter {
	private SqlComisionesOperacion parametros;
	private String fechaInicial;
	private String fechaFinal;
	
	
	public ComisionesPorOperacionSqlFilter(final SqlComisionesOperacion parametros,final String fechaInicial, final String fechaFinal) {
		super();
		this.parametros = parametros;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper, op.numero_contrato ");
		stringSqlQuery.append(", op.fecha_activacion ");
		stringSqlQuery.append(", po.CVE_STATUS ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", vcp.ID_PROS_OPER id_cliente ");
		stringSqlQuery.append(", ase.id_datos_per_nivel id_asesor ");
		stringSqlQuery.append(", dpnPre.Id_Datos_Per_Nivel id_prescriptor ");
		stringSqlQuery.append(", vmf.monto as importe_financiado ");
		stringSqlQuery.append(", op.comision_cedida comision_inicial ");
		stringSqlQuery.append(", vca.comision_actual ");
		stringSqlQuery.append(", cp.importe_pagado ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left outer join Prospecto_Operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left outer join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left outer join Vw_Clientes_Prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select dp.id_datos_per_nivel ");
			stringSqlQuery.append(", dp.id_nivel_1 ");
			stringSqlQuery.append(", dp.id_nivel_2 ");
			stringSqlQuery.append(", dp.rfc ");
			stringSqlQuery.append(", dp.nombre ");
			stringSqlQuery.append(", dp.paterno ");
			stringSqlQuery.append(", dp.materno ");
			stringSqlQuery.append("from Datos_Per_Niveles dp ");
			stringSqlQuery.append("where dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null "); 
		stringSqlQuery.append(") ase on ase.id_nivel_1 = dpnPre.id_nivel_1 and ase.id_nivel_2 = dpnPre.id_nivel_2 ");
		stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER ");     
		stringSqlQuery.append("left outer join Vw_Comision_Actual vca on op.id_oper = vca.id_oper ");
		stringSqlQuery.append("left outer join Vw_Comision_Pagado cp on op.id_oper = cp.id_oper ");
		stringSqlQuery.append(" where op.fecha_activacion is not null ");
	}	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (parametros != null){
			
			if (parametros.getNumeroContrato() != null){
				stringSqlQuery.append("and op.Numero_Contrato like :numeroContrato ");
				
			}
			
			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getRfc())){
				stringSqlQuery.append("and lower(vcp.rfc) like lower(:rfcCliente) ");
				
			}
			
			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getNombre())){
				stringSqlQuery.append("and lower(vcp.nombre) like lower(:nombreCliente) ");
				
			}

			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getPaterno())){
				stringSqlQuery.append("and lower(vcp.paterno) like lower(:paternoCliente) ");
				
			}

			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getMaterno())){
				stringSqlQuery.append("and lower(vcp.materno) like lower(:maternoCliente) ");
				
			}
			
			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getRfc())){
				stringSqlQuery.append("and lower(dpnPre.rfc) like lower(:rfcPrescriptor) ");
				
			}
			
			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getNombre())){
				stringSqlQuery.append("and lower(dpnPre.nombre) like lower(:nombrePrescriptor) ");
				
			}

			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getPaterno())){
				stringSqlQuery.append("and lower(dpnPre.paterno) like lower(:paternoPrescriptor) ");
				
			}

			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getMaterno())){
				stringSqlQuery.append("and lower(dpnPre.materno) like lower(:maternoPrescriptor) ");
				
			}
			if (parametros.getIdNivel1() != null && Str.tieneValor(parametros.getIdNivel1())){
				stringSqlQuery.append("and dpnPre.Id_Nivel_1 = :idNivel1 ");
			}
		}
		
		if (Str.tieneValor(fechaInicial)){
			stringSqlQuery.append("and trunc(op.fecha_activacion) >= trunc(to_date(:fechaInicial,'DD/MM/YYYY')) ");
			
		}
		
		if (Str.tieneValor(fechaFinal)){
			stringSqlQuery.append("and trunc(op.fecha_activacion) <= trunc(to_date(:fechaFinal,'DD/MM/YYYY')) ");
			
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		
		if (parametros != null){
			if (parametros.getNumeroContrato() != null){
				query.setParameter("numeroContrato","%" + parametros.getNumeroContrato() + "%");
			}
			
			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getRfc())){
				query.setParameter("rfcCliente", "%" + parametros.getCliente().getRfc() + "%" );
			}
			
			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getNombre())){
				query.setParameter("nombreCliente", "%" + parametros.getCliente().getNombre() + "%");
			}

			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getPaterno())){
				query.setParameter("paternoCliente", "%" + parametros.getCliente().getPaterno() + "%");
			}

			if (parametros.getCliente() != null && Str.tieneValor(parametros.getCliente().getMaterno())){
				query.setParameter("maternoCliente", "%" + parametros.getCliente().getMaterno() + "%");
			}
			
			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getRfc())){
				query.setParameter("rfcPrescriptor","%" + parametros.getPrescriptor().getRfc() + "%");
			}
			
			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getNombre())){
				query.setParameter("nombrePrescriptor", "%" + parametros.getPrescriptor().getNombre() + "%");
			}

			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getPaterno())){
				query.setParameter("paternoPrescriptor", "%" + parametros.getPrescriptor().getPaterno() + "%");
			}

			if (parametros.getPrescriptor() != null && Str.tieneValor(parametros.getPrescriptor().getMaterno())){
				query.setParameter("maternoPrescriptor", "%" + parametros.getPrescriptor().getMaterno() + "%");
			}
			if (parametros.getIdNivel1() != null && Str.tieneValor(parametros.getIdNivel1())){
				query.setParameter("idNivel1",  parametros.getIdNivel1() );
			}
		}
		
		if (Str.tieneValor(fechaInicial)){
			query.setParameter("fechaInicial", fechaInicial);
		}
		
		if (Str.tieneValor(fechaFinal)){
			query.setParameter("fechaFinal", fechaFinal);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionesOperacion.class);
	}
	
}
