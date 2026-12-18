package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Cartera entity. @author MyEclipse Persistence Tools
 */

public class Cartera implements Serializable, Cloneable 
{
	private static final long serialVersionUID = 1L;
	private Short idCartera;
	private FmatfTCatCartera catCartera;
	private Double parametro;
	private String descripcion;
	private Set<EmpresaCarteraZona> empresaCarteraZonas = new HashSet<EmpresaCarteraZona>(0);
	private Set<DetalleCartera> detalleCarteras = new HashSet<DetalleCartera>(0);
	private Set<RelCarteraEmpresa> relCarteraEmpresas = new HashSet<RelCarteraEmpresa>(0);

	// Constructors

	/** default constructor */
	public Cartera() {
	}

	/** minimal constructor */
	public Cartera(Short idCartera) {
		this.idCartera = idCartera;
	}
	
	/** minimal constructor */
	public Cartera(Short idCartera, String descripcion) {
		this.idCartera = idCartera;
		this.descripcion = descripcion;
	}

	
	public Cartera(Short idCartera, FmatfTCatCartera catCartera,
			Double parametro, String descripcion, Set<DetalleCartera> detalleCarteras,
			Set<RelCarteraEmpresa> relCarteraEmpresas) {
		super();
		this.idCartera = idCartera;
		this.catCartera = catCartera;
		this.parametro = parametro;
		this.descripcion = descripcion;
		this.detalleCarteras = detalleCarteras;
		this.relCarteraEmpresas = relCarteraEmpresas;
	}
	
	public Cartera(Short idCartera, String descripcion,
			FmatfTCatCartera catCartera, Set<DetalleCartera> detalleCarteras,
			Set<RelCarteraEmpresa> relCarteraEmpresas) {
		super();
		this.idCartera = idCartera;
		this.descripcion = descripcion;
		this.catCartera = catCartera;
		this.detalleCarteras = detalleCarteras;
		this.relCarteraEmpresas = relCarteraEmpresas;
	}
	
	
	public Cartera(Short idCartera, FmatfTCatCartera catCartera,
			Double parametro, String descripcion,Set<EmpresaCarteraZona> empresaCarteraZonas, Set<DetalleCartera> detalleCarteras,
			Set<RelCarteraEmpresa> relCarteraEmpresas) {
		super();
		this.idCartera = idCartera;
		this.catCartera = catCartera;
		this.parametro = parametro;
		this.descripcion = descripcion;
		this.empresaCarteraZonas = empresaCarteraZonas;
		this.detalleCarteras = detalleCarteras;
		this.relCarteraEmpresas = relCarteraEmpresas;
	}
	
	public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
	// Property accessors

	public Short getIdCartera() {
		return this.idCartera;
	}

	public void setIdCartera(Short idCartera) {
		this.idCartera = idCartera;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public EmpresaCarteraZona getEmpresaCarteraZona() {
		EmpresaCarteraZona empresaZona = null;
		for (EmpresaCarteraZona iterable_element : getEmpresaCarteraZonas()) {
			empresaZona = iterable_element;
		}
		return empresaZona;
	}
	
	public Set<EmpresaCarteraZona> getEmpresaCarteraZonas() {
		return empresaCarteraZonas;
	}

	public void setEmpresaCarteraZonas(Set<EmpresaCarteraZona> empresaCarteraZonas) {
		this.empresaCarteraZonas = empresaCarteraZonas;
	}

	public Set<DetalleCartera> getDetalleCarteras() {
		return this.detalleCarteras;
	}

	public void setDetalleCarteras(Set<DetalleCartera> detalleCarteras) {
		this.detalleCarteras = detalleCarteras;
	}

	public Set<RelCarteraEmpresa> getRelCarteraEmpresas() {
		return this.relCarteraEmpresas;
	}

	public void setRelCarteraEmpresas(Set<RelCarteraEmpresa> relCarteraEmpresas) {
		this.relCarteraEmpresas = relCarteraEmpresas;
	}

	public FmatfTCatCartera getCatCartera() {
		return catCartera;
	}

	public void setCatCartera(FmatfTCatCartera catCartera) {
		this.catCartera = catCartera;
	}

	public Double getParametro() {
		return parametro;
	}

	public void setParametro(Double parametro) {
		this.parametro = parametro;
	}

}