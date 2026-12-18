package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.HqlFilter;

public class AntiguedadPlazoHqlFilter extends HqlFilter{

	private String tp;
	
	public AntiguedadPlazoHqlFilter(){
		super();
	}
	
	public AntiguedadPlazoHqlFilter(String tp){
		super();
		this.tp = tp;
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		String reg = "nuevo";
		if(SiafaConstantes.ACTIVO.equals(tp))
			reg = "usado";
		
		query.setParameter("reg", reg);
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where :reg is not null and catPlazo.idAntiguedad = (select max(idAntiguedad) from CatAntiguedadPlazo)");
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select catPlazo ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatAntiguedadPlazo as catPlazo ");
	}

}
