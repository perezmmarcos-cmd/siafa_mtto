/**
 * 
 */
package finanmadrid.persistencia.pojo.tarifas;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * 
 * 
 * @author MCHAVEZ
 * @since 20190703
 * 
 */

@Entity
@Immutable
@SuppressWarnings("serial")
public class SqlTarifasRamoUso implements Serializable {

	private Long cveTarifa;
	private String ramo;
	private String uso;
	private Long cveRamo;
	private Long cveUso;

	public SqlTarifasRamoUso() {
	}

	public SqlTarifasRamoUso(Long cveTarifa, String ramo, String uso, Long cveRamo, Long cveUso) {
		super();
		this.cveTarifa = cveTarifa;
		this.ramo = ramo;
		this.uso = uso;
		this.cveRamo = cveRamo;
		this.cveUso = cveUso;
	}

	@Id
	@Column(name = "cve_Tarifa")
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	@Column(name = "ramo")
	public String getRamo() {
		return ramo;
	}

	public void setRamo(String ramo) {
		this.ramo = ramo;
	}

	@Column(name = "uso")
	public String getUso() {
		return uso;
	}

	public void setUso(String uso) {
		this.uso = uso;
	}

	@Column(name = "cve_ramo")
	public Long getCveRamo() {
		return cveRamo;
	}

	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}

	@Column(name = "cve_uso_vehiculo")
	public Long getCveUso() {
		return cveUso;
	}

	public void setCveUso(Long cveUso) {
		this.cveUso = cveUso;
	}


}
