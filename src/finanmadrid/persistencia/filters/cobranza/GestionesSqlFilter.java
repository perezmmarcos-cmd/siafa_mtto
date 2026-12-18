package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;

public class GestionesSqlFilter  extends SqlFilter {

	private Long idOper;
	private String valor;
	
	public GestionesSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	public GestionesSqlFilter(Long idOper,String valor) {
		this.idOper = idOper;
		this.valor = valor;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select ac.id_acccion_cobranza id ");
		stringSqlQuery.append(", dc.id_oper ");
		stringSqlQuery.append(", c.usuario ");
		stringSqlQuery.append(", ac.fecha fecha_gestion ");
		stringSqlQuery.append(", cac.descripcion accion ");
		stringSqlQuery.append(", crc.descripcion respuesta ");
		stringSqlQuery.append(", csc.descripcion seguimiento ");
		stringSqlQuery.append(", ac.comentario observacion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from detalle_cartera dc ");
		stringSqlQuery.append("inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper ");   
		stringSqlQuery.append("inner join ACCIONES_COBRANZA ac on  rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA ");
	
		if("welcome".equals(valor)){
			stringSqlQuery.append("and ac.id_resp_cliente = 30  ");
		}else{
			stringSqlQuery.append("and ac.id_resp_cliente <> 30  ");
		}
		
		stringSqlQuery.append("left outer join cat_actividad_cobranza cac on ac.Id_Actividad_Cobranza= cac.id_actividad ");
		stringSqlQuery.append("left outer join cat_respuesta_cliente crc on ac.id_resp_cliente = crc.id_resp_cliente ");
		stringSqlQuery.append("left outer join cat_seguimiento_cobranza csc on ac.id_seguimiento = csc.id_seguimiento ");
		stringSqlQuery.append("left outer join CAT_USUARIOS c on  ac.id_usuario = c.ID_USUARIO ");
		stringSqlQuery.append("where ac.id_actividad_cobranza != 1  ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("and dc.id_oper = :idOper ");
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlGestionesAutomaticas.class);
		
	}

	

}