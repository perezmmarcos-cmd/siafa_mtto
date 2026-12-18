package finanmadrid.persistencia.pojo;

/**
 * FmatfTRelRamoNivel entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTRelRamoNivel implements java.io.Serializable {

	// Fields

	private FmatfTRelRamoNivelId id;
	private DatosPerNiveles datosPerNiveles;
	private CatTiposRamo catTiposRamo;

	// Constructors

	/** default constructor */
	public FmatfTRelRamoNivel() {
	}

	/** full constructor */
	public FmatfTRelRamoNivel(FmatfTRelRamoNivelId id, DatosPerNiveles datosPerNiveles, CatTiposRamo catTiposRamo) {
		this.id = id;
		this.datosPerNiveles = datosPerNiveles;
		this.catTiposRamo = catTiposRamo;
	}

	// Property accessors

	public FmatfTRelRamoNivelId getId() {
		return this.id;
	}

	public void setId(FmatfTRelRamoNivelId id) {
		this.id = id;
	}

	public DatosPerNiveles getDatosPerNiveles() {
		return this.datosPerNiveles;
	}

	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}

	public CatTiposRamo getCatTiposRamo() {
		return this.catTiposRamo;
	}

	public void setCatTiposRamo(CatTiposRamo catTiposRamo) {
		this.catTiposRamo = catTiposRamo;
	}

}