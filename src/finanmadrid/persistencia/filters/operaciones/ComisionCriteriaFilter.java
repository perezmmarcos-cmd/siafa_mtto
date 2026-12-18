package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;

/**
 * 
 * 
 * @author jeanVga
 */
public final class ComisionCriteriaFilter extends CriteriaFilter {

	private String nombre;
	private String paterno;
	private String materno;
	private String comRfc;
	private String numCuenta;
	
	public ComisionCriteriaFilter(final String nombre, final String paterno,final String materno, final String comRfc) {
		super();
		setClase(CatComisionistas.class,"cc");
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.comRfc = comRfc;
	}	
	
	public ComisionCriteriaFilter(final String nombre, final String paterno,final String materno, final String comRfc,String numCuenta) {
		super();
		setClase(CatComisionistas.class,"cc");
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.comRfc = comRfc;
		this.numCuenta = numCuenta;
	}	

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		
		if (Parser.isCad(nombre))
			dc.add(Expression.ilike("cc.nombre", nombre, MatchMode.ANYWHERE));
		if (Parser.isCad(paterno))
			dc.add(Expression.ilike("cc.paterno", paterno, MatchMode.ANYWHERE));
		if (Parser.isCad(materno))
			dc.add(Expression.ilike("cc.materno", materno, MatchMode.ANYWHERE));
		if (Parser.isCad(comRfc))
			dc.add(Expression.ilike("cc.comRfc", comRfc, MatchMode.ANYWHERE));
		if (Parser.isCad(numCuenta))
			dc.add(Expression.eq("cc.numCuenta",numCuenta));
		dc.add(Expression.eq("fmatfTEstatusComisionista.idEstatusComisionista", 1L));
	}
}
