package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author flagunas
 *
 */
public class VwBuroCliente implements Serializable {
	private static final long serialVersionUID = 5115581950582311080L;
	
	private Long idAutenticacion;
	private BurosAutenticados burosAutenticados;
	private ProspectoOperaciones prospectoOperaciones;
	private Fisicas fisicas;
	private CatRoles catRoles;
	
	public VwBuroCliente(){
		super();
	}
	
	public VwBuroCliente(Long idAutenticacion, BurosAutenticados burosAutenticados, Fisicas fisicas, CatRoles catRoles) 
	{
		super();
		this.idAutenticacion = idAutenticacion;
		this.burosAutenticados = burosAutenticados;
		this.fisicas = fisicas;
		this.catRoles = catRoles;
	}
	
	public VwBuroCliente(Long idAutenticacion,
			BurosAutenticados burosAutenticados, Fisicas fisicas,
			CatRoles catRoles, ProspectoOperaciones prospectoOperaciones) {
		super();
		this.idAutenticacion = idAutenticacion;
		this.burosAutenticados = burosAutenticados;
		this.fisicas = fisicas;
		this.catRoles = catRoles;
		this.prospectoOperaciones = prospectoOperaciones;
	}
	
	public Long getIdAutenticacion() {
		return idAutenticacion;
	}
	public void setIdAutenticacion(Long idAutenticacion) {
		this.idAutenticacion = idAutenticacion;
	}
	public BurosAutenticados getBurosAutenticados() {
		return burosAutenticados;
	}
	public void setBurosAutenticados(BurosAutenticados burosAutenticados) {
		this.burosAutenticados = burosAutenticados;
	}
	public Fisicas getFisicas() {
		return fisicas;
	}
	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}
	public CatRoles getCatRoles() {
		return catRoles;
	}
	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

}
