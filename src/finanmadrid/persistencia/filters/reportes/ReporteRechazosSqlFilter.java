package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteRechazos;

public class ReporteRechazosSqlFilter extends SqlFilter{

	private Date fechaIni = null;
	private Date fechaFin = null;
	private String consulta = ""; 
	
	public ReporteRechazosSqlFilter(){
		super();
	}
	
	public ReporteRechazosSqlFilter(Date fechaIni, Date fechaFin, String consulta){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.consulta = consulta;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteRechazos.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT fbf.id_bitacora_formatopago ");
		stringSqlQuery.append(", fbf.contrato contrato");
		stringSqlQuery.append(", fbf.cliente cliente");
		stringSqlQuery.append(", fbf.oficina oficina");
		stringSqlQuery.append(", to_char(fbf.fecha_inicial,'YYYY-MM-DD HH24:MI:SS') fecha_rechazo");
		stringSqlQuery.append(", to_char(fbf.fecha_final,'YYYY-MM-DD HH24:MI:SS') fecha_final ");
		stringSqlQuery.append(", fbf.duracion");
		stringSqlQuery.append(", fcr.descripcion motivo ");
		stringSqlQuery.append(", fbf.observacion observacion ");
		stringSqlQuery.append(", COMERCIAL.asesor ");
		stringSqlQuery.append(", datp.nombre||' '||datp.paterno||' '||datp.materno formalizador ");
		stringSqlQuery.append(", cu.usuario ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_bitacora_formatopago fbf  ");
		stringSqlQuery.append("inner join fmatf_t_cat_rechazos fcr on fcr.id_rechazo = fbf.id_rechazo  ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("select  ");
		stringSqlQuery.append("po.id_pros_oper ");
		stringSqlQuery.append(",dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor ");
		stringSqlQuery.append("from prospecto_operaciones po ");
		stringSqlQuery.append("inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel     ");
		stringSqlQuery.append("left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1     ");
		stringSqlQuery.append("and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null     ");
		stringSqlQuery.append("left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null     ");
		stringSqlQuery.append("and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null     ");
		stringSqlQuery.append("left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2     ");
		stringSqlQuery.append("and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null     ");
		stringSqlQuery.append("left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2     ");
		stringSqlQuery.append("and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null     ");
		stringSqlQuery.append("left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2     ");
		stringSqlQuery.append("and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5     ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)    ");
		stringSqlQuery.append(")COMERCIAL on fbf.id_pros_oper = COMERCIAL.id_pros_oper ");
		
		stringSqlQuery.append("  left join fmatf_t_bit_operaciones_pend opend on fbf.contrato = opend.numero_contrato ");
		stringSqlQuery.append("  left join cat_usuarios cu on cu.usuario = opend.usuario 	");
		stringSqlQuery.append("  left join rel_usuario_nivel rul on rul.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("  left join datos_per_niveles datp on datp.id_datos_per_nivel = rul.id_datos_per_nivel ");
			
		stringSqlQuery.append("where fbf.id_estatus_formatopago = 4 and fbf.id_rechazo is not null "+consulta+"  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(fechaIni != null && fechaFin != null){
			stringSqlQuery.append("and TRUNC(fbf.fecha_inicial) between :fechaIni and :fechaFin ");
			stringSqlQuery.append("order by fbf.contrato, fbf.fecha_inicial ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(fechaIni != null){
			query.setParameter("fechaIni", fechaIni);
		}
		if(fechaFin != null){
			query.setParameter("fechaFin", fechaFin);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
