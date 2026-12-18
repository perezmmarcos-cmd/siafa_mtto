package finanmadrid.persistencia.pojo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import hildebrando.framework.util.StringUtils;
import finanmadrid.beans.apertura.Personable;

/**
 * CatComisionistas entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatComisionistas implements java.io.Serializable, Personable 
{
	// Fields

	private Long idComisionista;
	private CatPersonas catPersonas;
	private CatTiposCuenta catTiposCuenta;
	private CatBancos catBancos;
	private String nombre;
	private String paterno;
	private String materno;
	private String comRfc;
	private String email;
	private FmatfTCatTipoComisionista  fmatfTCatTipoComisionista;
	private String numCuenta;
	private FmatfTEstatusComisionista fmatfTEstatusComisionista;
	private Date fechaAlta;
	private String curp;
	private Long consecutivoAsimilado;
	
	private String usuario;
	private Date fechaModificacion;
	
	private Set<RelComisionistaTelefonos> relComisionistaTelefonoses = new HashSet<RelComisionistaTelefonos>(0);
	private Set<RelComisionistaDomicilios> relComisionistaDomicilioses = new HashSet<RelComisionistaDomicilios>(0);
	private Set<RelComisionistaOperaciones> relComisionistaOperacioneses = new HashSet<RelComisionistaOperaciones>(0);

	// Constructors

	/** default constructor */
	public CatComisionistas() {
	}
	
	public CatComisionistas(Long idComisionista) {
		this.idComisionista = idComisionista;
	}

	/** minimal constructor */
	public CatComisionistas(Long idComisionista, CatPersonas catPersonas,
			String nombre, String comRfc) {
		this.idComisionista = idComisionista;
		this.catPersonas = catPersonas;
		this.nombre = nombre;
		this.comRfc = comRfc;
	}

	/** full constructor */
	

	// Property accessors

	public Long getIdComisionista() {
		return this.idComisionista;
	}

	public CatComisionistas(Long idComisionista, CatPersonas catPersonas, CatTiposCuenta catTiposCuenta, CatBancos catBancos, String nombre, String paterno, String materno, String comRfc, String email, FmatfTCatTipoComisionista fmatfTCatTipoComisionista, String numCuenta,
			FmatfTEstatusComisionista fmatfTEstatusComisionista, Date fechaAlta, Set<RelComisionistaTelefonos> relComisionistaTelefonoses, Set<RelComisionistaDomicilios> relComisionistaDomicilioses, Set<RelComisionistaOperaciones> relComisionistaOperacioneses) {
		super();
		this.idComisionista = idComisionista;
		this.catPersonas = catPersonas;
		this.catTiposCuenta = catTiposCuenta;
		this.catBancos = catBancos;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.comRfc = comRfc;
		this.email = email;
		this.fmatfTCatTipoComisionista = fmatfTCatTipoComisionista;
		this.numCuenta = numCuenta;
		this.fmatfTEstatusComisionista = fmatfTEstatusComisionista;
		this.fechaAlta = fechaAlta;
		this.relComisionistaTelefonoses = relComisionistaTelefonoses;
		this.relComisionistaDomicilioses = relComisionistaDomicilioses;
		this.relComisionistaOperacioneses = relComisionistaOperacioneses;
	}
	
	public Long getConsecutivoAsimilado() {
		return consecutivoAsimilado;
	}

	public void setConsecutivoAsimilado(Long consecutivoAsimilado) {
		this.consecutivoAsimilado = consecutivoAsimilado;
	}

	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}

	public CatPersonas getCatPersonas() {
		return this.catPersonas;
	}

	public void setCatPersonas(CatPersonas catPersonas) {
		this.catPersonas = catPersonas;
	}

	public CatTiposCuenta getCatTiposCuenta() {
		return this.catTiposCuenta;
	}

	public void setCatTiposCuenta(CatTiposCuenta catTiposCuenta) {
		this.catTiposCuenta = catTiposCuenta;
	}

	public CatBancos getCatBancos() {
		return this.catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return this.paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return this.materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getComRfc() {
		return this.comRfc;
	}

	public void setComRfc(String comRfc) {
		this.comRfc = comRfc;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNumCuenta() {
		return this.numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	public FmatfTEstatusComisionista getFmatfTEstatusComisionista() {
		return fmatfTEstatusComisionista;
	}

	public void setFmatfTEstatusComisionista(
			FmatfTEstatusComisionista fmatfTEstatusComisionista) {
		this.fmatfTEstatusComisionista = fmatfTEstatusComisionista;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Set<RelComisionistaTelefonos> getRelComisionistaTelefonoses() {
		return this.relComisionistaTelefonoses;
	}

	public void setRelComisionistaTelefonoses(Set<RelComisionistaTelefonos> relComisionistaTelefonoses) {
		this.relComisionistaTelefonoses = relComisionistaTelefonoses;
	}

	public Set<RelComisionistaDomicilios> getRelComisionistaDomicilioses() {
		return this.relComisionistaDomicilioses;
	}

	public void setRelComisionistaDomicilioses(Set<RelComisionistaDomicilios> relComisionistaDomicilioses) {
		this.relComisionistaDomicilioses = relComisionistaDomicilioses;
	}

	public Set<RelComisionistaOperaciones> getRelComisionistaOperacioneses() {
		return this.relComisionistaOperacioneses;
	}

	public void setRelComisionistaOperacioneses(Set<RelComisionistaOperaciones> relComisionistaOperacioneses) {
		this.relComisionistaOperacioneses = relComisionistaOperacioneses;
	}

	public FmatfTCatTipoComisionista getFmatfTCatTipoComisionista() {
		return fmatfTCatTipoComisionista;
	}

	public void setFmatfTCatTipoComisionista(FmatfTCatTipoComisionista fmatfTCatTipoComisionista) {
		this.fmatfTCatTipoComisionista = fmatfTCatTipoComisionista;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}
	
	


	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	@Override
	public String toString() {
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		String fecha = "";
		String fechaMod = "";
		try {
			
			if(fecha !=null) {
				fecha =sdf.format(fechaAlta);
			}
			
			
			if(fechaModificacion !=null) {
				fechaMod =sdf.format(fechaModificacion);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Id comisionista:" + idComisionista.toString()); 
		if(fmatfTCatTipoComisionista== null) {
			fmatfTCatTipoComisionista = new FmatfTCatTipoComisionista();
		}

		return 	catPersonas.getDescripcion() + "," +
				(fmatfTCatTipoComisionista.getDescripcion() ==null?"":fmatfTCatTipoComisionista.getDescripcion() ) + "," +
				StringUtils.replaceString(nombre,",","") + "," + 
				paterno + "," +
				materno + ","+
				comRfc + "," +
				(email==null?"":email) + "," +
				catBancos.getDescripcion() +  "," +
				catTiposCuenta.getDescripcion() + ","+
				numCuenta + "," +
				fmatfTEstatusComisionista.getDescripcion()+ "," +
				(curp==null?"":curp) + "," +
				fecha + ","+
				(usuario==null?"":usuario) + ","+
				(fechaMod==null?"":fechaMod)+ ","+
				(idComisionista==null?"":idComisionista)
				;
	}
	

}