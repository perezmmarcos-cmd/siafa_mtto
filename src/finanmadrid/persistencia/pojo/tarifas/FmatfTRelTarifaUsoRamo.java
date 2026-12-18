package finanmadrid.persistencia.pojo.tarifas;

import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;

@SuppressWarnings("serial")
public class FmatfTRelTarifaUsoRamo implements java.io.Serializable{

	private FmatfTRelTarifaUsoRamoId id;
	
	// Constructors

	/** default constructor */
	public FmatfTRelTarifaUsoRamo() {
	}

	public FmatfTRelTarifaUsoRamo(Long cveTarifa, Long cveTiposRamo, Long cveUsoVehiculo) {
		this.id = new FmatfTRelTarifaUsoRamoId(cveTarifa, cveTiposRamo, cveUsoVehiculo);
	}
	/** full constructor */
	public FmatfTRelTarifaUsoRamo(FmatfTRelTarifaUsoRamoId id) {
		this.id = id;
	}

	public FmatfTRelTarifaUsoRamoId getId() {
		return id;
	}

	public void setId(FmatfTRelTarifaUsoRamoId id) {
		this.id = id;
	}
	
}
