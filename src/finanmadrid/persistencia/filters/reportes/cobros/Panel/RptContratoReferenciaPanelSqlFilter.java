package finanmadrid.persistencia.filters.reportes.cobros.Panel;
/***
 * @author mpm
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.cobros.panel.RptContratoReferenciaPanel;
import finanmadrid.persistencia.pojo.reportes.cobros.referenciaStp.RptContratoReferenciaStp;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptContratoReferenciaPanelSqlFilter extends SqlFilter {
	
	
	public RptContratoReferenciaPanelSqlFilter(){
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cp.descripcion propietario,autop.producto, to_char(op.id_pros_oper) id_pros_oper,op.numero_contrato, to_char(op.fecha_activacion,'dd/mm/RRRR') fecha_activacion, tcat.descripcion tipo_cartera, ");
		stringSqlQuery.append("	 vw.nombre || vw.paterno ||vw.materno titular, stp.cta_clabe CLABE, nvl(pan.ld_vinculado, nvl(autop.ld_vinculado,'')) contrato_panel ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on op.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" left join FMATF_T_REFS_PAGOS_PANEL stp on op.id_oper = stp.id_oper ");
		stringSqlQuery.append(" left  join Fmatf_t_Panel_Control pan on pro.id_pros_oper = pan.id_pros_oper ");
		stringSqlQuery.append(" left join Fmatf_t_Ld_Auto_Control autop    on pro.id_pros_oper = autop.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on op.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipos_cartera tcat on op.id_tipo_cartera = tcat.id_tipo_cartera  ");
		stringSqlQuery.append(" where pro.cve_status in (7,8,11,19,20,23,25)"
				+ " and op.id_oper  not in  ( select bnc.id_oper  from FMATF_T_REFERENCIAS_PAGOS_STP_Bncppl bnc ) ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by to_number(op.numero_contrato)  desc");

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptContratoReferenciaPanel.class);
	}

}
