package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCalculadoraSubprime implements Serializable {
	private static final long serialVersionUID = 8564568043308137662L;
	
	private SqlCalculadoraSubprimeId id;
	private Double montoMaximo;
	private String otorganteCuenta;
	private String meses;
	private String mop;
	private String mopHistorico;

	
	public SqlCalculadoraSubprime() {
		super();
	}

	public SqlCalculadoraSubprime(SqlCalculadoraSubprimeId id, Double montoMaximo, String otorganteCuenta, String meses,
			String mop, String mopHistorico) {
		super();
		this.id = id;
		this.montoMaximo = montoMaximo;
		this.otorganteCuenta = otorganteCuenta;
		this.meses = meses;
		this.mop = mop;
		this.mopHistorico = mopHistorico;
	}

	public SqlCalculadoraSubprimeId getId() {
		return id;
	}

	public void setId(SqlCalculadoraSubprimeId id) {
		this.id = id;
	}

	public Double getMontoMaximo() {
		return montoMaximo;
	}

	public void setMontoMaximo(Double montoMaximo) {
		this.montoMaximo = montoMaximo;
	}

	public String getOtorganteCuenta() {
		return otorganteCuenta;
	}

	public void setOtorganteCuenta(String otorganteCuenta) {
		this.otorganteCuenta = otorganteCuenta;
	}

	public String getMeses() {
		return meses;
	}

	public void setMeses(String meses) {
		this.meses = meses;
	}

	public String getMop() {
		return mop;
	}

	public void setMop(String mop) {
		this.mop = mop;
	}

	public String getMopHistorico() {
		return mopHistorico;
	}

	public void setMopHistorico(String mopHistorico) {
		this.mopHistorico = mopHistorico;
	}
	
}
