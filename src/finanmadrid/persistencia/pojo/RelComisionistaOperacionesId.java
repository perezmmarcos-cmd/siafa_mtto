package finanmadrid.persistencia.pojo;

/**
 * RelComisionistaOperacionesId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaOperacionesId implements java.io.Serializable {

	// Fields

	private CatComisionistas catComisionistas;
	private Operaciones operaciones;

	// Constructors

	/** default constructor */
	public RelComisionistaOperacionesId() {
	}

	public RelComisionistaOperacionesId(Long idComisionista, Long idOper) {
		this.catComisionistas = new CatComisionistas(idComisionista);
		this.operaciones = new Operaciones(idOper);
	}
	
	public RelComisionistaOperacionesId(CatComisionistas catComisionistas,
			Operaciones operaciones) {
		super();
		this.catComisionistas = catComisionistas;
		this.operaciones = operaciones;
	}

	public CatComisionistas getCatComisionistas() {
		return catComisionistas;
	}

	public void setCatComisionistas(CatComisionistas catComisionistas) {
		this.catComisionistas = catComisionistas;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	@Override
	public int hashCode() 
	{
		final int prime = 31;
		int result = 1;
		result = prime * result + ((catComisionistas == null) ? 0 : catComisionistas.hashCode());
		result = prime * result + ((operaciones == null) ? 0 : operaciones.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) 
	{
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RelComisionistaOperacionesId other = (RelComisionistaOperacionesId) obj;
		if (catComisionistas == null) {
			if (other.catComisionistas != null)
				return false;
		} else if (!catComisionistas.equals(other.catComisionistas))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		return true;
	}
}