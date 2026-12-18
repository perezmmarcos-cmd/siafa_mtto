package finanmadrid.persistencia.pojo.pucBuc;

public class PerfilTransaccionPers implements java.io.Serializable {
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4292545280025125262L;
	Integer	idproducto;
	Integer	secuencia;
	Integer	monto;
	
	Integer	plazo;
	Integer	origenRecursos;
	Integer	destinoRescursos;
    
	public Integer getIdproducto() {
		return idproducto;
	}
	public void setIdproducto(Integer idproducto) {
		this.idproducto = idproducto;
	}
	public Integer getSecuencia() {
		return secuencia;
	}
	public void setSecuencia(Integer secuencia) {
		this.secuencia = secuencia;
	}
	public Integer getMonto() {
		return monto;
	}
	public void setMonto(Integer monto) {
		this.monto = monto;
	}
	public Integer getPlazo() {
		return plazo;
	}
	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}
	public Integer getOrigenRecursos() {
		return origenRecursos;
	}
	public void setOrigenRecursos(Integer origenRecursos) {
		this.origenRecursos = origenRecursos;
	}
	public Integer getDestinoRescursos() {
		return destinoRescursos;
	}
	public void setDestinoRescursos(Integer destinoRescursos) {
		this.destinoRescursos = destinoRescursos;
	}

	

	
}