package finanmadrid.persistencia.filters.reportes.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptGravadosExentos;

/**
 * 
 *  
 * @author amarroqu
 *
 */
public class RptGravadosExentosSqlFilter extends SqlFilter {
	
//	public enum ConceptoGravados {
//		INTERESES(28L),COM_APERTURA(29L), MORATORIOS(30L) ;
//		Long id;
//		private ConceptoGravados(Long clave) {
//			this.id = clave;
//		}
//		public static ConceptoGravados getById(Long id) {
//			for (ConceptoGravados dx : ConceptoGravados.values()) {
//				if (id.equals(dx.getId())){
//					return dx;
//				}
//			}
//			return null;
//		}
//		public Long getId() {
//			return id;
//		}
//		
//	}	
	
	
	private Date fechaFinPeriodo;
	private Long[] idPropietario;
	private Long[]  procesosContables;
	private Long[]  cuentasContables;
	private int meses;	

	public RptGravadosExentosSqlFilter(Date fechaFinPeriodo, int meses, Long[] idPropietario, ArchivosExcelHoja conceptoGravados) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.meses = meses;
		
		switch (conceptoGravados) {
		case GE_COM_APERTURA:
			procesosContables = new Long[1];
			procesosContables = new Long[] {ProcesosContables.PROVISION_DE_COMISION_APERTURA.getId()};

			cuentasContables = new Long[1];
			cuentasContables = new Long[] {53050002L};
			break;
		case GE_MORATORIOS:
			procesosContables = new Long[1];
			procesosContables = new Long[] {ProcesosContables.COBROS.getId()};
			
			cuentasContables = new Long[2];
			cuentasContables = new Long[] {51420000L,51460000L};
			break;
		case GE_INTERESES:		
			procesosContables = new Long[3];
			procesosContables = new Long[] {ProcesosContables.COBROS.getId(),ProcesosContables.SANEAMIENTO_DE_CARTERA.getId(),ProcesosContables.PROVISION_DE_INTERESES.getId()};

			cuentasContables = new Long[1];
			cuentasContables = new Long[] {51400000L};
			break;
		default:
			break;
			
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
			
		stringSqlQuery.append("select cp.descripcion propietario, to_number(o.numero_contrato) numero_contrato, o.fecha_activacion, ctc.descripcion tipo_cartera, cso.descripcion estatus ");

		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-11) = co.fecha_fin then add_months(:fechaFinPeriodo,-12)+1 else null end) T11_exigible ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-11) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T11_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-11) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T11_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-10) = co.fecha_fin then add_months(:fechaFinPeriodo,-11)+1 else null end) T10_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-10) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T10_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-10) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T10_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-9) = co.fecha_fin then add_months(:fechaFinPeriodo,-10)+1 else null end) T9_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-9) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T9_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-9) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T9_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-8) = co.fecha_fin then add_months(:fechaFinPeriodo,-9)+1 else null end) T8_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-8) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T8_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-8) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T8_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-7) = co.fecha_fin then add_months(:fechaFinPeriodo,-8)+1 else null end) T7_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-7) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T7_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-7) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T7_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-6) = co.fecha_fin then add_months(:fechaFinPeriodo,-7)+1 else null end) T6_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-6) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T6_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-6) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T6_gravable ");		
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-5) = co.fecha_fin then add_months(:fechaFinPeriodo,-6)+1 else null end) T5_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-5) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T5_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-5) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T5_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-4) = co.fecha_fin then add_months(:fechaFinPeriodo,-5)+1 else null end) T4_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-4) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T4_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-4) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T4_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-3) = co.fecha_fin then add_months(:fechaFinPeriodo,-4)+1 else null end) T3_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-3) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T3_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-3) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T3_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-2) = co.fecha_fin then add_months(:fechaFinPeriodo,-3)+1 else null end) T2_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-2) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T2_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-2) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T2_gravable ");
		
		stringSqlQuery.append(", max(case when add_months(:fechaFinPeriodo,-1) = co.fecha_fin then add_months(:fechaFinPeriodo,-2)+1 else null end) T1_exigible ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-1) = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T1_exento ");
		stringSqlQuery.append(", sum(case when add_months(:fechaFinPeriodo,-1) = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T1_gravable ");
		
		stringSqlQuery.append(", max(case when :fechaFinPeriodo = co.fecha_fin then add_months(:fechaFinPeriodo,-1) +1 else null end) T0_exigible ");
		stringSqlQuery.append(", sum(case when :fechaFinPeriodo = co.fecha_fin and f.cve_iva = 5 then co.importe else 0 end) T0_exento ");
		stringSqlQuery.append(", sum(case when :fechaFinPeriodo = co.fecha_fin and (f.cve_iva <> 5 or f.cve_iva is null) then co.importe else 0 end) T0_gravable ");
			
		stringSqlQuery.append(", sum(case when f.cve_iva = 5 then co.importe else 0 end) total_exento  ");
		stringSqlQuery.append(", sum(case when f.cve_iva <> 5 or f.cve_iva is null then co.importe else 0 end) total_gravable "); 
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones o ");
		stringSqlQuery.append("inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on o.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("inner join fmatf_t_cat_tipos_cartera ctc on o.id_tipo_cartera = ctc.id_tipo_cartera ");
		stringSqlQuery.append("inner join ( ");
		
		stringSqlQuery.append("        select op.id_oper , vfpc.Fecha_fin ");
		stringSqlQuery.append("        , sum(nvl(case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end,0)) importe ");
		stringSqlQuery.append("        from asientos_contables ac ");
		stringSqlQuery.append("        inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("        inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("        inner join vw_fecha_periodo_conta vfpc on c.id_periodo = vfpc.id_periodo and vfpc.fecha_fin between add_months(:fechaFinPeriodo,-:meses+1) and :fechaFinPeriodo ");
		stringSqlQuery.append("        inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (:procesoContable) ");
		stringSqlQuery.append("        where ac.id_cuenta in (:cuentasContables) ");
		stringSqlQuery.append("        group by op.id_oper, vfpc.Fecha_fin ");
		
		stringSqlQuery.append(") co on o.id_oper = co.id_oper ");
		stringSqlQuery.append("left join Fmatf_t_Bitacora_Iva f on o.id_oper = f.id_oper ");
		stringSqlQuery.append("where o.fecha_activacion is not null ");
		stringSqlQuery.append("and  co.fecha_fin between add_months(:fechaFinPeriodo,-:meses)  and :fechaFinPeriodo ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		

		stringSqlQuery.append("and o.id_propietario in (:propietario) ");		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);
		query.setParameterList("propietario", idPropietario);
		query.setParameterList("procesoContable",(Long[]) procesosContables);
		query.setParameterList("cuentasContables",(Long[]) cuentasContables);
		query.setParameter("meses", meses);
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cp.descripcion, to_number(o.numero_contrato), o.fecha_activacion, ctc.descripcion, cso.descripcion ");
		stringSqlQuery.append("order by o.fecha_activacion ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptGravadosExentos.class);
	}


	



}
