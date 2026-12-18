package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

/**
 * @author mchavez
 * @since 27/03/2025
 * 
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCConsumoClientesContratos implements Serializable, ObjetoLoteable {

	private Long idPersona;
	private Long contador;




	public SqlEPRCConsumoClientesContratos() {
		super();
	}

	public SqlEPRCConsumoClientesContratos(Long idPersona, Long contador) {
		super();
		this.idPersona = idPersona;
		this.contador = contador;
	}

	@Id
	@Column(name="ID_PERSONA")	
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	@Override
	public String identificador() {
		return this.idPersona.toString();
	}
	
	@Column(name="contador")
	public Long getContador() {
		return contador;
	}

	public void setContador(Long contador) {
		this.contador = contador;
	}


}
