package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.beans.consulta.EdoCuentable;
@SuppressWarnings("serial")
public class VwEdoCuenta implements Serializable, EdoCuentable 
{
	private VwEdoCuentaId id;
	private Operaciones operaciones;
	private DetCobros detCobros;
	private Amortizaciones amortizaciones;

	private Long reverso;
	//private Double c1102xxxx;
	private Double c13120100;
	private Double c13120200;
	private Double c13190500;
	private Double c13190800;
	private Double c13530300;
	private Double c13720100;
	private Double c14030002;
	private Double c14030100;
	private Double c51400000;
	private Double c24030804;

	/*
	private Double c13030000;
	private Double c13190900;
	private Double c13533200;
	private Double c13720200;
	private Double c14011000;
	private Double c14012000;
	private Double c14013000;
	private Double c14014000;
	private Double c14015000;
	private Double c14016000;
	private Double c14017000;
	private Double c14018000;
	private Double c14030003;
	private Double c14030004;
	private Double c14030200;
	private Double c14040200;
	private Double c14050000;
	private Double c14070000;
	private Double c14080200;
	private Double c14080201;
	private Double c24010201;
	private Double c24010202;
	private Double c24020001;
	private Double c24020100;
	private Double c24020104;
	private Double c24020201;
	private Double c24020202;
	private Double c24020203;
	private Double c24020204;
	private Double c24020300;
	private Double c24020301;
	private Double c24020302;
	private Double c24020500;
	private Double c24030701;
	private Double c24030702;
	private Double c24030703;
	private Double c24030704;
	private Double c24030705;
	private Double c24030706;
	private Double c24030707;
	private Double c24030801;
	private Double c24030802;
	private Double c24030803;
	private Double c24030805;
	private Double c24030806;
	private Double c24030807;
	private Double c24030808;
	private Double c24030809;
	private Double c26010100;
	private Double c51030001;
	private Double c51200000;
	private Double c51300000;
	private Double c51410000;
	private Double c51420000;
	private Double c51460000;
	private Double c51500000;
	private Double c51500001;
	private Double c51600000;
	private Double c51700000;
	private Double c51800000;
	private Double c53050001;
	private Double c53050002;
	private Double c61030000;
	private Double c62010000;
	private Double c63011000;
	private Double c63012000;
	private Double c63014000;
	private Double c65000000;
	private Double c65010000;
	private Double c78000301;
	private Double c78000302;
	private Double c78000303;
	private Double c78000304;
	private Double c78000305;
	private Double c78000306;
	*/

	public VwEdoCuenta() {
	}

	public VwEdoCuenta(VwEdoCuentaId id, Operaciones operaciones,
			DetCobros detCobros, Amortizaciones amortizaciones, Long reverso,
			Double c13120100, Double c13120200, Double c13190500,
			Double c13190800, Double c13530300, Double c13720100,
			Double c14030002, Double c14030100, Double c51400000,
			Double c24030804) {
		super();
		this.id = id;
		this.operaciones = operaciones;
		this.detCobros = detCobros;
		this.amortizaciones = amortizaciones;
		this.reverso = reverso;
		this.c13120100 = c13120100;
		this.c13120200 = c13120200;
		this.c13190500 = c13190500;
		this.c13190800 = c13190800;
		this.c13530300 = c13530300;
		this.c13720100 = c13720100;
		this.c14030002 = c14030002;
		this.c14030100 = c14030100;
		this.c51400000 = c51400000;
		this.c24030804 = c24030804;
	}

	public DetCobros getDetCobros() {
		return detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Double getC13120100() {
		return c13120100;
	}

	public void setC13120100(Double c13120100) {
		this.c13120100 = c13120100;
	}

	public Double getC13120200() {
		return c13120200;
	}

	public void setC13120200(Double c13120200) {
		this.c13120200 = c13120200;
	}

	public Double getC13190500() {
		return c13190500;
	}

	public void setC13190500(Double c13190500) {
		this.c13190500 = c13190500;
	}

	public Double getC13190800() {
		return c13190800;
	}

	public void setC13190800(Double c13190800) {
		this.c13190800 = c13190800;
	}

	public Double getC13530300() {
		return c13530300;
	}

	public void setC13530300(Double c13530300) {
		this.c13530300 = c13530300;
	}

	public Double getC13720100() {
		return c13720100;
	}

	public void setC13720100(Double c13720100) {
		this.c13720100 = c13720100;
	}

	public Double getC14030002() {
		return c14030002;
	}

	public void setC14030002(Double c14030002) {
		this.c14030002 = c14030002;
	}

	public Double getC14030100() {
		return c14030100;
	}

	public void setC14030100(Double c14030100) {
		this.c14030100 = c14030100;
	}

	public Double getC51400000() {
		return c51400000;
	}

	public void setC51400000(Double c51400000) {
		this.c51400000 = c51400000;
	}

	public Double getC24030804() {
		return c24030804;
	}

	public void setC24030804(Double c24030804) {
		this.c24030804 = c24030804;
	}

	public Long getReverso() {
		return reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	public Amortizaciones getAmortizaciones() {
		return amortizaciones;
	}

	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	public VwEdoCuentaId getId() {
		return id;
	}

	public void setId(VwEdoCuentaId id) {
		this.id = id;
	}
}
