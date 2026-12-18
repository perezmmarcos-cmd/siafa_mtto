package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReporteBuroOperacionesMopet implements Serializable,Comparable<SqlReporteBuroOperacionesMopet> {

	private static final long serialVersionUID = -4635345975428334051L;
	
	private Long   idProsOper;
	private String mop;
	private String fechaDiaMes;
	private Long   contador;
	private Long   contadorMopValido;
	
	public SqlReporteBuroOperacionesMopet() {
		super();
	}

	public SqlReporteBuroOperacionesMopet(Long idProsOper, String mop,
			String fechaDiaMes, Long contador, Long contadorMopValido) {
		super();
		this.idProsOper = idProsOper;
		this.mop = mop;
		this.fechaDiaMes = fechaDiaMes;
		this.contador = contador;
		this.contadorMopValido = contadorMopValido;
	}

	public Long getContadorMopValido() {
		return contadorMopValido;
	}

	public void setContadorMopValido(Long contadorMopValido) {
		this.contadorMopValido = contadorMopValido;
	}

	public Long getContador() {
		return contador;
	}

	public void setContador(Long contador) {
		this.contador = contador;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getMop() {
		return mop;
	}

	public void setMop(String mop) {
		this.mop = mop;
	}

	public String getFechaDiaMes() {
		return fechaDiaMes;
	}

	public void setFechaDiaMes(String fechaDiaMes) {
		this.fechaDiaMes = fechaDiaMes;
	}
	
	@Override
	public int compareTo(SqlReporteBuroOperacionesMopet o) {
		return contadorMopValido.toString().compareToIgnoreCase(o.getContadorMopValido().toString());		
	}
	
}
