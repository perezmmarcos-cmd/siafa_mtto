package finanmadrid.persistencia.filters.solicitud.scoring;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.ScoringBuro;
import finanmadrid.persistencia.pojo.ScoringBuroId;

/**
 * 
 * @author amarroqu
 */
public class ScoringBuroSqlFilter extends SqlFilter {
	private ScoringBuroId id;
	private String rfc;

	public ScoringBuroSqlFilter() {
		super();
	}
	public ScoringBuroSqlFilter(final ScoringBuroId id) {
		super();
		this.id = id;
	}
	public ScoringBuroSqlFilter(final Long idProsOper, final String cveProducto ,final String tipoPersona) {
		super();
		id = new ScoringBuroId(idProsOper,cveProducto,tipoPersona,null);
	}
	public ScoringBuroSqlFilter(final Long idProsOper, final String cveProducto,final String tipoPersona, final String rfc) {
		super();
		id = new ScoringBuroId(idProsOper,cveProducto,tipoPersona,null);
		this.rfc = rfc;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select sb.cve_producto, sb.tipopersona, sb.fecha_evaluacion, sb.rfc, sb.peso_dictamen, sb.dictamen_buro, sb.idprosoper ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("from scoring_buro sb ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String prefix = "where ";
		if(id != null) {     
			if(id.getCveProducto() != null) {
				stringSqlQuery.append(prefix + "sb.cve_producto like :cveProducto ");
				prefix = "and ";
			}
//			if(id.getFechaEvaluacion() != null) {
//				stringSqlQuery.append(prefix + "sb.fecha_evaluacion = to_date(:fechaEvaluacion,'MM/dd/yyyy') ");
//				prefix = "and ";
//			}
			if(id.getTipopersona() != null) {
				stringSqlQuery.append(prefix + "sb.tipopersona like :tipoPersona ");
				prefix = "and ";
			}
			if(id.getIdprosoper() != null) {
				stringSqlQuery.append(prefix + "sb.idprosoper = :idProsOper ");
				prefix = "and ";
			}
		}
		if (StringUtils.isNotEmpty(rfc)){
			stringSqlQuery.append(prefix + "sb.rfc like :rfc ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(id != null) {     
			if(id.getCveProducto() != null) {
				query.setParameter("cveProducto",id.getCveProducto()+"%");
			}
//			if(id.getFechaEvaluacion() != null) {
//				query.setParameter("fechaEvaluacion",FechaUtil.formateaFechas(id.getFechaEvaluacion(),"MM/dd/yyyy"));
//			}
			if(id.getTipopersona()!= null) {
				query.setParameter("tipoPersona",id.getTipopersona()+"%");
			}
			if(id.getIdprosoper() != null) {
				query.setParameter("idProsOper",id.getIdprosoper());
			}
		}
		if (StringUtils.isNotEmpty(rfc)){
			query.setParameter("rfc",rfc+"%");
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ScoringBuro.class);
	}
	
}
