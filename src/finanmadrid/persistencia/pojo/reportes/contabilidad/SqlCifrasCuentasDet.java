package finanmadrid.persistencia.pojo.reportes.contabilidad;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCifrasCuentasDet implements Serializable{

	private Long idTipoCartera;
	private Long idOper;
	private Double c51400000;
	private Double c13120200;
	private Double c13120100;
	private Double c13533200;
	private Double c13530300;
	private Double c13190800;
	private Double c13190500;
	private Double c13720200;
	private Double c13720100;
	private Double c14030002;
	private Double c14030100;
	private Double c14040200;
	private Double c14030200;
	private Double c13720600;
	private Double c13720500;
	private Double c13720800;
	private Double c13720700;
	
	public SqlCifrasCuentasDet() {
		super();
	}
	
	
	@Id
	@Column(name="id_Oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	@Column(name="id_tipo_cartera")
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	@Column(name="c_51400000")
	public Double getC51400000() {
		return c51400000;
	}
	public void setC51400000(Double c51400000) {
		this.c51400000 = c51400000;
	}

	@Column(name="c_13120200")
	public Double getC13120200() {
		return c13120200;
	}
	public void setC13120200(Double c13120200) {
		this.c13120200 = c13120200;
	}

	@Column(name="c_13120100")
	public Double getC13120100() {
		return c13120100;
	}
	public void setC13120100(Double c13120100) {
		this.c13120100 = c13120100;
	}

	@Column(name="c_13533200")
	public Double getC13533200() {
		return c13533200;
	}
	public void setC13533200(Double c13533200) {
		this.c13533200 = c13533200;
	}

	@Column(name="c_13530300")
	public Double getC13530300() {
		return c13530300;
	}
	public void setC13530300(Double c13530300) {
		this.c13530300 = c13530300;
	}

	@Column(name="c_13190800")
	public Double getC13190800() {
		return c13190800;
	}
	public void setC13190800(Double c13190800) {
		this.c13190800 = c13190800;
	}

	@Column(name="c_13190500")
	public Double getC13190500() {
		return c13190500;
	}
	public void setC13190500(Double c13190500) {
		this.c13190500 = c13190500;
	}

	@Column(name="c_13720200")
	public Double getC13720200() {
		return c13720200;
	}
	public void setC13720200(Double c13720200) {
		this.c13720200 = c13720200;
	}

	@Column(name="c_13720100")
	public Double getC13720100() {
		return c13720100;
	}
	public void setC13720100(Double c13720100) {
		this.c13720100 = c13720100;
	}

	@Column(name="c_14030002")
	public Double getC14030002() {
		return c14030002;
	}
	public void setC14030002(Double c14030002) {
		this.c14030002 = c14030002;
	}

	@Column(name="c_14030100")
	public Double getC14030100() {
		return c14030100;
	}
	public void setC14030100(Double c14030100) {
		this.c14030100 = c14030100;
	}

	@Column(name="c_14040200")
	public Double getC14040200() {
		return c14040200;
	}
	public void setC14040200(Double c14040200) {
		this.c14040200 = c14040200;
	}

	@Column(name="c_14030200")
	public Double getC14030200() {
		return c14030200;
	}
	public void setC14030200(Double c14030200) {
		this.c14030200 = c14030200;
	}

	@Column(name="c_13720600")
	public Double getC13720600() {
		return c13720600;
	}

	public void setC13720600(Double c13720600) {
		this.c13720600 = c13720600;
	}

	@Column(name="c_13720500")
	public Double getC13720500() {
		return c13720500;
	}

	public void setC13720500(Double c13720500) {
		this.c13720500 = c13720500;
	}

	@Column(name="c_13720800")
	public Double getC13720800() {
		return c13720800;
	}

	public void setC13720800(Double c13720800) {
		this.c13720800 = c13720800;
	}

	@Column(name="c_13720700")
	public Double getC13720700() {
		return c13720700;
	}

	public void setC13720700(Double c13720700) {
		this.c13720700 = c13720700;
	}


	@Override
	public String toString() {
		return   idTipoCartera + "," + 
				idOper + "," + 
				c51400000 + "," + 
				c13120200 + "," + 
				c13120100 + "," + 
				c13533200 + ","
				+ c13530300 + "," 
				+ c13190800 + "," + 
				c13190500 + "," + 
				c13720200 + "," + 
				c13720100 + "," + 
				c14030002 + "," + 
				c14030100 + ","+ 
				c14040200 + "," + 
				c14030200 + "," + 
				c13720600 + "," + 
				c13720500 + "," + 
				c13720800 + "," + 
				c13720700 ;
	}
	
}
