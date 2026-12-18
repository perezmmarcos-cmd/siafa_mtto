package finanmadrid.persistencia.filters.usuarios;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel4;
import finanmadrid.persistencia.pojo.CatNivel5;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * Regresa un objecto DatosPerNivel correspondiente al catalogo ingresado el en contrusctor del filtro.
 * 
 * @author amarroqu
 */
public final class CatNivelCriteriaFilter extends CriteriaFilter {

	private CatNivel1 catNivel1;
	private CatNivel2 catNivel2;
	private CatNivel3 catNivel3;
	private CatNivel4 catNivel4;
	private CatNivel5 catNivel5;
	
	public CatNivelCriteriaFilter(final CatNivel1 catNivel1) {
		super();
		setClase(DatosPerNiveles.class);
		this.catNivel1 = catNivel1;
	}
	
	public CatNivelCriteriaFilter(final CatNivel2 catNivel2) {
		super();
		setClase(DatosPerNiveles.class);
		this.catNivel2 = catNivel2;
		this.catNivel1 = catNivel2.getId().getCatNivel1();
	}
	
	public CatNivelCriteriaFilter(final CatNivel3 catNivel3) {
		super();
		setClase(DatosPerNiveles.class);
		this.catNivel3 = catNivel3;
		this.catNivel2 = catNivel3.getId().getCatNivel2();
		this.catNivel1 =catNivel2.getId().getCatNivel1();
	}
	
	public CatNivelCriteriaFilter(final CatNivel4 catNivel4) {
		super();
		setClase(DatosPerNiveles.class);
		this.catNivel4 = catNivel4;
		this.catNivel3 = catNivel4.getId().getCatNivel3();
		this.catNivel2 = catNivel3.getId().getCatNivel2();
		this.catNivel1 = catNivel2.getId().getCatNivel1();
	}
	
	public CatNivelCriteriaFilter(final CatNivel5 catNivel5) {
		super();
		setClase(DatosPerNiveles.class);
		this.catNivel5 = catNivel5;
		this.catNivel4 = catNivel5.getId().getCatNivel4();
		this.catNivel3 = catNivel4.getId().getCatNivel3();
		this.catNivel2 = catNivel3.getId().getCatNivel2();
		this.catNivel1 = catNivel2.getId().getCatNivel1();
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addProjectionUniqueResult(DetachedCriteria dc) {
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if(catNivel1 != null && catNivel1.getId() != null && catNivel1.getId().getIdNivel1() != null)
		{
			dc.add(Expression.eq("catNivel1.id.idNivel1",catNivel1.getId().getIdNivel1()));
		} else {
			dc.add(Expression.isNull("catNivel1.id.idNivel1"));
		}
		if(catNivel2 != null && catNivel2.getId() != null && catNivel2.getId().getIdNivel2() != null)
		{
			dc.add(Expression.eq("catNivel2.id.idNivel2",catNivel2.getId().getIdNivel2()));
		} else {
			dc.add(Expression.isNull("catNivel2.id.idNivel2"));
		}
		if(catNivel3 != null && catNivel3.getId() != null && catNivel3.getId().getIdNivel3() != null)
		{
			dc.add(Expression.eq("catNivel3.id.idNivel3",catNivel3.getId().getIdNivel3()));
		} else {
			dc.add(Expression.isNull("catNivel3.id.idNivel3"));
		}
		if(catNivel4 != null && catNivel4.getId() != null && catNivel4.getId().getIdNivel4() != null)
		{
			dc.add(Expression.eq("catNivel4.id.idNivel4",catNivel4.getId().getIdNivel4()));
		} else {
			dc.add(Expression.isNull("catNivel4.id.idNivel4"));
		}
		if(catNivel5 != null && catNivel5.getId() != null && catNivel5.getId().getIdNivel5() != null)
		{
			dc.add(Expression.eq("catNivel5.id.idNivel5",catNivel5.getId().getIdNivel5()));
		} else {
			dc.add(Expression.isNull("catNivel5.id.idNivel5"));
		}
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {}

}
