package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitPld implements java.io.Serializable,Comparable<FmatfTBitPld>  {

	private Long idBitPld;
	private ProspectoOperaciones prospectoOperaciones;
	private CatUsuarios catUsuarios;
	private FmatfTcatClasificacionRies fmatfTcatClasificacionRies;
	private Date fecha;
	private String dictamen;
	
	
	public FmatfTBitPld() {

	}
	
	public FmatfTBitPld(Long idBitPld,
			ProspectoOperaciones prospectoOperaciones, CatUsuarios catUsuarios,
			FmatfTcatClasificacionRies fmatfTcatClasificacionRies, Date fecha,
			String dictamen) {
		super();
		this.idBitPld = idBitPld;
		this.prospectoOperaciones = prospectoOperaciones;
		this.catUsuarios = catUsuarios;
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
		this.fecha = fecha;
		this.dictamen = dictamen;
	}

	public String getDictamen() {
		return dictamen;
	}
	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}
	public FmatfTcatClasificacionRies getFmatfTcatClasificacionRies() {
		return fmatfTcatClasificacionRies;
	}
	public void setFmatfTcatClasificacionRies(
			FmatfTcatClasificacionRies fmatfTcatClasificacionRies) {
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
	}
	public Long getIdBitPld() {
		return idBitPld;
	}
	public void setIdBitPld(Long idBitPld) {
		this.idBitPld = idBitPld;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	@Override
	public int compareTo(FmatfTBitPld o) {
		return idBitPld.compareTo(o.getIdBitPld());		
	}

}