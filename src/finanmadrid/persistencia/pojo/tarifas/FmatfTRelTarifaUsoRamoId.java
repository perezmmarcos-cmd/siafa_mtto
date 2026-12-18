package finanmadrid.persistencia.pojo.tarifas;

import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;

@SuppressWarnings("serial")
public class FmatfTRelTarifaUsoRamoId implements java.io.Serializable{

	//Fields
	
	private CatTarifas catTarifas;
	private CatTiposRamo catTiposRamo;
	private CatUsoVehiculo catUsoVehiculo;
	
	public FmatfTRelTarifaUsoRamoId() {
		super();
	}

	public FmatfTRelTarifaUsoRamoId(Long cveTarifa, Long cveRamo, Long cveUso) {
		this.catTarifas = new CatTarifas(cveTarifa);
		this.catTiposRamo = new CatTiposRamo(cveRamo,null);
		this.catUsoVehiculo = new CatUsoVehiculo(cveUso,null);
	}
	
	public FmatfTRelTarifaUsoRamoId(CatTarifas catTarifas, CatTiposRamo catTiposRamo, CatUsoVehiculo catUsoVehiculo) {
		super();
		this.catTarifas = catTarifas;
		this.catTiposRamo = catTiposRamo;
		this.catUsoVehiculo = catUsoVehiculo;
	}

	public CatTarifas getCatTarifas() {
		return catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}

	public CatTiposRamo getCatTiposRamo() {
		return catTiposRamo;
	}

	public void setCatTiposRamo(CatTiposRamo catTiposRamo) {
		this.catTiposRamo = catTiposRamo;
	}

	public CatUsoVehiculo getCatUsoVehiculo() {
		return catUsoVehiculo;
	}

	public void setCatUsoVehiculo(CatUsoVehiculo catUsoVehiculo) {
		this.catUsoVehiculo = catUsoVehiculo;
	}
	
}
