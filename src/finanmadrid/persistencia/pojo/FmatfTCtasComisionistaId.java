// default package
package finanmadrid.persistencia.pojo;

import java.util.Objects;


/**
 * FmatFCtasComisionistaId entity. @author MyEclipse Persistence Tools
 */
public class FmatfTCtasComisionistaId implements java.io.Serializable {
	// Fields    

    private static final long serialVersionUID = 2655969819054291027L;
    private Long idComisionista;
    private String numCuenta;

    // Constructors

    /** default constructor */
    public FmatfTCtasComisionistaId() {
    }

    public FmatfTCtasComisionistaId(Long idComisionista, 
    		String numCuenta) {
		super();
		this.idComisionista = idComisionista;
		this.numCuenta = numCuenta;
	}
  
   // Property accessors

	   public Long getIdComisionista() {
		return idComisionista;
	}
	
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}



	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

@Override
public int hashCode() {
	return Objects.hash(idComisionista, numCuenta);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	FmatfTCtasComisionistaId other = (FmatfTCtasComisionistaId) obj;
	return Objects.equals(idComisionista, other.idComisionista) && Objects.equals(numCuenta, other.numCuenta);
}

  

}
