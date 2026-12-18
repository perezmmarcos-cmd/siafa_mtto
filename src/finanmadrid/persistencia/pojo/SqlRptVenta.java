package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.beans.apertura.Personable;

@SuppressWarnings("serial")
public class SqlRptVenta implements Serializable, Personable 
{
	private SqlRptVentaId id;
	private DatosPerNiveles datosNivel1;
	private DatosPerNiveles datosNivel2;
	private DatosPerNiveles datosNivel3;
	private DatosPerNiveles datosNivel4;
	private DatosPerNiveles datosNivel5;
	private Cotizaciones cotizaciones;
	private CatProveedores catProveedores;
	private Double montoFinanciado;
	private String paterno;
	private String materno;
	private String nombre;
	
	public SqlRptVenta() {
		super();
	}
	
	public SqlRptVentaId getId() {
		return id;
	}
	public void setId(SqlRptVentaId id) {
		this.id = id;
	}
	public SqlRptVenta(SqlRptVentaId id, DatosPerNiveles datosNivel1,
			DatosPerNiveles datosNivel2, DatosPerNiveles datosNivel3,
			DatosPerNiveles datosNivel4, DatosPerNiveles datosNivel5,
			Cotizaciones cotizaciones, CatProveedores catProveedores,
			Double montoFinanciado, String paterno, String materno,
			String nombre) {
		super();
		this.id = id;
		this.datosNivel1 = datosNivel1;
		this.datosNivel2 = datosNivel2;
		this.datosNivel3 = datosNivel3;
		this.datosNivel4 = datosNivel4;
		this.datosNivel5 = datosNivel5;
		this.cotizaciones = cotizaciones;
		this.catProveedores = catProveedores;
		this.montoFinanciado = montoFinanciado;
		this.paterno = paterno;
		this.materno = materno;
		this.nombre = nombre;
	}

	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}
	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}
	public CatProveedores getCatProveedores() {
		return catProveedores;
	}
	public void setCatProveedores(CatProveedores catProveedores) {
		this.catProveedores = catProveedores;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public DatosPerNiveles getDatosNivel1() {
		return datosNivel1;
	}

	public void setDatosNivel1(DatosPerNiveles datosNivel1) {
		this.datosNivel1 = datosNivel1;
	}

	public DatosPerNiveles getDatosNivel2() {
		return datosNivel2;
	}

	public void setDatosNivel2(DatosPerNiveles datosNivel2) {
		this.datosNivel2 = datosNivel2;
	}

	public DatosPerNiveles getDatosNivel3() {
		return datosNivel3;
	}

	public void setDatosNivel3(DatosPerNiveles datosNivel3) {
		this.datosNivel3 = datosNivel3;
	}

	public DatosPerNiveles getDatosNivel4() {
		return datosNivel4;
	}

	public void setDatosNivel4(DatosPerNiveles datosNivel4) {
		this.datosNivel4 = datosNivel4;
	}

	public DatosPerNiveles getDatosNivel5() {
		return datosNivel5;
	}

	public void setDatosNivel5(DatosPerNiveles datosNivel5) {
		this.datosNivel5 = datosNivel5;
	}
}
