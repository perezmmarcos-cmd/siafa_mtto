package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 * 
 * @author MCHAVEZ
 *
 */
@Embeddable
public class SqlInfoCarteraComercialId implements Serializable {

	private static final long serialVersionUID = 3982930780229687177L;
	
	private Long idPeriodo;
	private Long identificador;
	
	public SqlInfoCarteraComercialId() {
		super();
	}

	public SqlInfoCarteraComercialId(Long idPeriodo, Long identificador) {
		super();
		this.idPeriodo = idPeriodo;
		this.identificador = identificador;
	}

	@Column(name="ID_PERIODO")
	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	@Column(name="IDENTIFICADOR")
	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}
	
	
	public boolean equals(Object other) {
        if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FmatfTInfCualitativaId) ) return false;
		 SqlInfoCarteraComercialId castOther = ( SqlInfoCarteraComercialId ) other; 
        
		 return ( (this.getIdentificador()==castOther.getIdentificador()) || ( this.getIdentificador()!=null && castOther.getIdentificador()!=null && this.getIdentificador().equals(castOther.getIdentificador()) ) )
				 && ( (this.getIdPeriodo()==castOther.getIdPeriodo()) || ( this.getIdPeriodo()!=null && castOther.getIdPeriodo()!=null && this.getIdPeriodo().equals(castOther.getIdPeriodo()) ) );
  }
  
  public int hashCode() {
        int result = 17;
        result = 37 * result + ( getIdentificador() == null ? 0 : this.getIdentificador().hashCode() );
        result = 37 * result + ( getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode() );
        return result;
  }   
}
