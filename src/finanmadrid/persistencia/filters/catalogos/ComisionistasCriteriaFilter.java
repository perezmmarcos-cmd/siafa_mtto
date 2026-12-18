package finanmadrid.persistencia.filters.catalogos;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;

/**
 * 
 * 
 * @author amarroqu
 */
public final class ComisionistasCriteriaFilter extends CriteriaFilter {
	
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;	
	private String numCuent;
	private Long idEstado;
	private Long tipoPersona;
	private Long tipoComisionista;
	
	public ComisionistasCriteriaFilter(String rfc, String nombre, String paterno, String materno, String numCuent, Long idEstado, Long tipoPersona, Long tipoComisionista) {
		super(CatComisionistas.class,"cc");
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.numCuent = numCuent;
		this.idEstado = idEstado; 
		this.tipoPersona = tipoPersona;
		this.tipoComisionista = tipoComisionista;
	}


	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (Parser.isCad(nombre)) {
			dc.add(Expression.ilike("nombre", nombre, MatchMode.ANYWHERE));
		}
		
		if (Parser.isCad(paterno)) {
			dc.add(Expression.ilike("paterno", paterno, MatchMode.ANYWHERE));
		}
		
		if (Parser.isCad(materno)) {
			dc.add(Expression.ilike("materno", materno, MatchMode.ANYWHERE));
		}
		
		if (Parser.isCad(rfc)) {
			dc.add(Expression.ilike("comRfc", rfc, MatchMode.ANYWHERE));
		}
		
		if (Parser.isCad(numCuent)) {
			dc.add(Expression.eq("numCuenta",numCuent));
		}
		
		if (idEstado != null) {
			dc.add(Expression.eq("fmatfTEstatusComisionista.idEstatusComisionista", idEstado));
		}
		
		if (tipoPersona != null) {
			dc.add(Expression.eq("catPersonas.tipoPersona", tipoPersona));
		}
		
		if (tipoComisionista != null) {
			dc.add(Expression.eq("fmatfTCatTipoComisionista.idTipoComisionista", tipoComisionista));
		}
		
	}
	
}
