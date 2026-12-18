package finanmadrid.persistencia.filters.operaciones;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.HqlFilter;

public class OperacionesMvosContaHqlFilter extends HqlFilter {

	private Long periodo;
	private Long[] estatusArray;
	private Propietario propietario;
	private Date inicio;
	private Date fin;
	
	public OperacionesMvosContaHqlFilter(Long idPeriodo, Long... estatusArray){
		super();
		this.periodo = idPeriodo;
		this.estatusArray = estatusArray;
	}
	
	public OperacionesMvosContaHqlFilter(Propietario propietario, Long idPeriodo, Long... estatusArray){
		super();
		this.periodo = idPeriodo;
		this.estatusArray = estatusArray;
		this.propietario = propietario;
	}
	
	public OperacionesMvosContaHqlFilter(Propietario propietario, Date inicio, Date fin, Long... estatusArray){
		super();
		this.estatusArray = estatusArray;
		this.propietario = propietario;
		this.inicio = inicio;
		this.fin = fin;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct(op.idOper) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from AsientosContables as ac ");
		stringHqlQuery.append("inner join ac.contabilidad as c ");		
		stringHqlQuery.append("inner join ac.operaciones as op ");
		stringHqlQuery.append("inner join op.prospectoOperaciones as po ");
		stringHqlQuery.append("inner join op.fmatfTCatPropietario pr ");
		
		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String clausula = "where ";
		
		if (periodo != null ) {
			stringHqlQuery.append(clausula+" c.catPeriodosContables.idPeriodo = :periodo ");
			clausula = "and ";
		}
		
		if (inicio != null && fin != null) {
			stringHqlQuery.append(clausula+" trunc(c.fechaContable) between trunc(:inicio) and trunc(:fin) ");
			clausula = "and ";
		}
		
		
		if (estatusArray  != null && estatusArray.length > 0) {
			stringHqlQuery.append(clausula+" po.catStatusOperacion.cveStatus in (:estatus) ");
			clausula = "and ";
		}
		if(propietario != null) {
			stringHqlQuery.append(clausula+" pr.idPropietario in (:propietario) ");
			clausula = "and ";
		}
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (inicio != null && fin != null) {
			query.setParameter("inicio", inicio);
			query.setParameter("fin", fin);
		}
		
		if (periodo != null ) {
			query.setParameter("periodo", periodo);	
		}
		
		if (estatusArray  != null && estatusArray.length > 0){
			query.setParameterList("estatus", estatusArray);
		}

		if(propietario != null) {
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
		
		
	}
}
