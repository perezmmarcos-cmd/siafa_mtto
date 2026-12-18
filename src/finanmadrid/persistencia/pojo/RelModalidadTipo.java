package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RelModalidadTipo implements Serializable {
	private RelModalidadTipoId id;
	private CatTiposRamo catTiposRamo;
	public RelModalidadTipo() {
		super();
	}
	public RelModalidadTipo(RelModalidadTipoId id, CatTiposRamo catTiposRamo) {
		super();
		this.id = id;
		this.catTiposRamo = catTiposRamo;
	}
	public RelModalidadTipoId getId() {
		return id;
	}
	public void setId(RelModalidadTipoId id) {
		this.id = id;
	}
	public CatTiposRamo getCatTiposRamo() {
		return catTiposRamo;
	}
	public void setCatTiposRamo(CatTiposRamo catTiposRamo) {
		this.catTiposRamo = catTiposRamo;
	}

}
