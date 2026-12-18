package finanmadrid.persistencia.pojo.reportes;

public class SqlConsultaVentaCarteraMontos implements java.io.Serializable, Comparable<SqlConsultaVentaCarteraMontos> {
	private static final long serialVersionUID = 1671553893832412537L;
	
	private Long   identificador;
	private Long   idPeriodo;
	private String abono;
	private Double abonoValor;
	private String cargo;
	private Double cargoValor;
	
	public SqlConsultaVentaCarteraMontos() {
		super();
	}

	public SqlConsultaVentaCarteraMontos(Long identificador, Long idPeriodo, String abono,
			Double abonoValor, String cargo, Double cargoValor) {
		super();
		this.identificador = identificador;
		this.idPeriodo = idPeriodo;
		this.abono = abono;
		this.abonoValor = abonoValor;
		this.cargo = cargo;
		this.cargoValor = cargoValor;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getAbono() {
		return abono;
	}

	public void setAbono(String abono) {
		this.abono = abono;
	}

	public Double getAbonoValor() {
		return abonoValor;
	}

	public void setAbonoValor(Double abonoValor) {
		this.abonoValor = abonoValor;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public Double getCargoValor() {
		return cargoValor;
	}

	public void setCargoValor(Double cargoValor) {
		this.cargoValor = cargoValor;
	}

	@Override
    public int compareTo(SqlConsultaVentaCarteraMontos otra) {
        if (this.abonoValor == null && otra.abonoValor == null) {
            return 0;
        }
        if (this.abonoValor == null) {
            return -1;
        }
        if (otra.abonoValor == null) {
            return 1;
        }
        return this.abonoValor.compareTo(otra.abonoValor);
    }


	

}
