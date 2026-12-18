package finanmadrid.beans.regulatorios;

import java.io.Serializable;
import java.util.Date;

public class CalificaBean implements Serializable{

	private static final long serialVersionUID = -2874591790359995470L;

	private Long	idOper;
	private Long	idPeriodo;
	private Long 	idUsuario;
	private Date 	fechaCreacion;
	
	private String	cuenta;
	private Long 	mesesUltimoAtrasoBancos;
	private Long 	mesesUltimoAtrasoBuro;
	private Long 	mesesUltimoAtrasoOtra;
	private Long 	mesesUltimoAtrasoBuroOtra;
	private Long	mesesUltimoAtrasoBancosNoBancos;
	private Long	mesesUltimoAtrasoBancosNoBancosBuro;
	private Long	mesesUltimoAtrasoBancosNoBancosOtra;
	private Long	mesesUltimoAtrasoBancosNoBancosBuroOtra;
	private Long	insumo1MontoPagarInstitucion;
	private Long	insumo2MontoPagarSics;
	private Long	insumo2MontoPagarSicsBuro;
	private Long	insumo2MontoPagarSicsOtra;
	private Long	insumo2MontoPagarSicsBuroOtra;
	private Long	insumo3MontoPagarSics;
	private Long	insumo3MontoPagarSicsBuro;
	private Long	insumo3MontoPagarSicsOtra;
	private Long	insumo3MontoPagarSicsBuroOtra;
	private Long	insumo4SaldoReportadoSics;
	private Long	insumo4SaldoReportadoSicsBuro;
	private Long	insumo4SaldoReportadoSicsOtra;
	private Long	insumo4SaldoReportadoSicsBuroOtra;
	private Long	insumo5SaldoReportadoSics;
	private Long	insumo5SaldoReportadoSicsBuro;
	private Long	insumo5SaldoReportadoSicsOtra;
	private Long	insumo5SaldoReportadoSicsBuroOtra;
	private Long	insumo6AntiguedadAcreditado;
	private String	vecesMontoPagarSistemaBanco;
	private Long 	endeudamiento;
	private String	porcMtosdo;
	private Double	vecesMontoPagarSistemaSaldo;
	
	private String	informacionSic;
	private Long	idPersona;
	
	public CalificaBean(){
		super();
	}
	
	public CalificaBean(Long idOper, Long idPeriodo, Long idUsuario, Date fechaCreacion,
			String cuenta, Long mesesUltimoAtrasoBancos,
			Long mesesUltimoAtrasoBuro, Long mesesUltimoAtrasoOtra,
			Long mesesUltimoAtrasoBuroOtra,
			Long mesesUltimoAtrasoBancosNoBancos,
			Long mesesUltimoAtrasoBancosNoBancosBuro,
			Long mesesUltimoAtrasoBancosNoBancosOtra,
			Long mesesUltimoAtrasoBancosNoBancosBuroOtra,
			Long insumo1MontoPagarInstitucion, Long insumo2MontoPagarSics,
			Long insumo2MontoPagarSicsBuro, Long insumo2MontoPagarSicsOtra,
			Long insumo2MontoPagarSicsBuroOtra, Long insumo3MontoPagarSics,
			Long insumo3MontoPagarSicsBuro, Long insumo3MontoPagarSicsOtra,
			Long insumo3MontoPagarSicsBuroOtra, Long insumo4SaldoReportadoSics,
			Long insumo4SaldoReportadoSicsBuro,
			Long insumo4SaldoReportadoSicsOtra,
			Long insumo4SaldoReportadoSicsBuroOtra,
			Long insumo5SaldoReportadoSics, Long insumo5SaldoReportadoSicsBuro,
			Long insumo5SaldoReportadoSicsOtra,
			Long insumo5SaldoReportadoSicsBuroOtra,
			Long insumo6AntiguedadAcreditado,
			String vecesMontoPagarSistemaBanco, Long endeudamiento,
			String porcMtosdo, Double vecesMontoPagarSistemaSaldo,
			String informacionSic, Long idPersona) {
		super();
		this.idOper = idOper;
		this.idPeriodo = idPeriodo;
		this.idUsuario = idUsuario;
		this.fechaCreacion = fechaCreacion;
		this.cuenta = cuenta;
		this.mesesUltimoAtrasoBancos = mesesUltimoAtrasoBancos;
		this.mesesUltimoAtrasoBuro = mesesUltimoAtrasoBuro;
		this.mesesUltimoAtrasoOtra = mesesUltimoAtrasoOtra;
		this.mesesUltimoAtrasoBuroOtra = mesesUltimoAtrasoBuroOtra;
		this.mesesUltimoAtrasoBancosNoBancos = mesesUltimoAtrasoBancosNoBancos;
		this.mesesUltimoAtrasoBancosNoBancosBuro = mesesUltimoAtrasoBancosNoBancosBuro;
		this.mesesUltimoAtrasoBancosNoBancosOtra = mesesUltimoAtrasoBancosNoBancosOtra;
		this.mesesUltimoAtrasoBancosNoBancosBuroOtra = mesesUltimoAtrasoBancosNoBancosBuroOtra;
		this.insumo1MontoPagarInstitucion = insumo1MontoPagarInstitucion;
		this.insumo2MontoPagarSics = insumo2MontoPagarSics;
		this.insumo2MontoPagarSicsBuro = insumo2MontoPagarSicsBuro;
		this.insumo2MontoPagarSicsOtra = insumo2MontoPagarSicsOtra;
		this.insumo2MontoPagarSicsBuroOtra = insumo2MontoPagarSicsBuroOtra;
		this.insumo3MontoPagarSics = insumo3MontoPagarSics;
		this.insumo3MontoPagarSicsBuro = insumo3MontoPagarSicsBuro;
		this.insumo3MontoPagarSicsOtra = insumo3MontoPagarSicsOtra;
		this.insumo3MontoPagarSicsBuroOtra = insumo3MontoPagarSicsBuroOtra;
		this.insumo4SaldoReportadoSics = insumo4SaldoReportadoSics;
		this.insumo4SaldoReportadoSicsBuro = insumo4SaldoReportadoSicsBuro;
		this.insumo4SaldoReportadoSicsOtra = insumo4SaldoReportadoSicsOtra;
		this.insumo4SaldoReportadoSicsBuroOtra = insumo4SaldoReportadoSicsBuroOtra;
		this.insumo5SaldoReportadoSics = insumo5SaldoReportadoSics;
		this.insumo5SaldoReportadoSicsBuro = insumo5SaldoReportadoSicsBuro;
		this.insumo5SaldoReportadoSicsOtra = insumo5SaldoReportadoSicsOtra;
		this.insumo5SaldoReportadoSicsBuroOtra = insumo5SaldoReportadoSicsBuroOtra;
		this.insumo6AntiguedadAcreditado = insumo6AntiguedadAcreditado;
		this.vecesMontoPagarSistemaBanco = vecesMontoPagarSistemaBanco;
		this.endeudamiento = endeudamiento;
		this.porcMtosdo = porcMtosdo;
		this.vecesMontoPagarSistemaSaldo = vecesMontoPagarSistemaSaldo;
		this.informacionSic = informacionSic;
		this.idPersona = idPersona;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Long getMesesUltimoAtrasoBancos() {
		return mesesUltimoAtrasoBancos;
	}

	public void setMesesUltimoAtrasoBancos(Long mesesUltimoAtrasoBancos) {
		this.mesesUltimoAtrasoBancos = mesesUltimoAtrasoBancos;
	}

	public Long getMesesUltimoAtrasoBuro() {
		return mesesUltimoAtrasoBuro;
	}

	public void setMesesUltimoAtrasoBuro(Long mesesUltimoAtrasoBuro) {
		this.mesesUltimoAtrasoBuro = mesesUltimoAtrasoBuro;
	}

	public Long getMesesUltimoAtrasoOtra() {
		return mesesUltimoAtrasoOtra;
	}

	public void setMesesUltimoAtrasoOtra(Long mesesUltimoAtrasoOtra) {
		this.mesesUltimoAtrasoOtra = mesesUltimoAtrasoOtra;
	}

	public Long getMesesUltimoAtrasoBuroOtra() {
		return mesesUltimoAtrasoBuroOtra;
	}

	public void setMesesUltimoAtrasoBuroOtra(Long mesesUltimoAtrasoBuroOtra) {
		this.mesesUltimoAtrasoBuroOtra = mesesUltimoAtrasoBuroOtra;
	}

	public Long getMesesUltimoAtrasoBancosNoBancos() {
		return mesesUltimoAtrasoBancosNoBancos;
	}

	public void setMesesUltimoAtrasoBancosNoBancos(
			Long mesesUltimoAtrasoBancosNoBancos) {
		this.mesesUltimoAtrasoBancosNoBancos = mesesUltimoAtrasoBancosNoBancos;
	}

	public Long getMesesUltimoAtrasoBancosNoBancosBuro() {
		return mesesUltimoAtrasoBancosNoBancosBuro;
	}

	public void setMesesUltimoAtrasoBancosNoBancosBuro(
			Long mesesUltimoAtrasoBancosNoBancosBuro) {
		this.mesesUltimoAtrasoBancosNoBancosBuro = mesesUltimoAtrasoBancosNoBancosBuro;
	}

	public Long getMesesUltimoAtrasoBancosNoBancosOtra() {
		return mesesUltimoAtrasoBancosNoBancosOtra;
	}

	public void setMesesUltimoAtrasoBancosNoBancosOtra(
			Long mesesUltimoAtrasoBancosNoBancosOtra) {
		this.mesesUltimoAtrasoBancosNoBancosOtra = mesesUltimoAtrasoBancosNoBancosOtra;
	}

	public Long getMesesUltimoAtrasoBancosNoBancosBuroOtra() {
		return mesesUltimoAtrasoBancosNoBancosBuroOtra;
	}

	public void setMesesUltimoAtrasoBancosNoBancosBuroOtra(
			Long mesesUltimoAtrasoBancosNoBancosBuroOtra) {
		this.mesesUltimoAtrasoBancosNoBancosBuroOtra = mesesUltimoAtrasoBancosNoBancosBuroOtra;
	}

	public Long getInsumo1MontoPagarInstitucion() {
		return insumo1MontoPagarInstitucion;
	}

	public void setInsumo1MontoPagarInstitucion(Long insumo1MontoPagarInstitucion) {
		this.insumo1MontoPagarInstitucion = insumo1MontoPagarInstitucion;
	}

	public Long getInsumo2MontoPagarSics() {
		return insumo2MontoPagarSics;
	}

	public void setInsumo2MontoPagarSics(Long insumo2MontoPagarSics) {
		this.insumo2MontoPagarSics = insumo2MontoPagarSics;
	}

	public Long getInsumo2MontoPagarSicsBuro() {
		return insumo2MontoPagarSicsBuro;
	}

	public void setInsumo2MontoPagarSicsBuro(Long insumo2MontoPagarSicsBuro) {
		this.insumo2MontoPagarSicsBuro = insumo2MontoPagarSicsBuro;
	}

	public Long getInsumo2MontoPagarSicsOtra() {
		return insumo2MontoPagarSicsOtra;
	}

	public void setInsumo2MontoPagarSicsOtra(Long insumo2MontoPagarSicsOtra) {
		this.insumo2MontoPagarSicsOtra = insumo2MontoPagarSicsOtra;
	}

	public Long getInsumo2MontoPagarSicsBuroOtra() {
		return insumo2MontoPagarSicsBuroOtra;
	}

	public void setInsumo2MontoPagarSicsBuroOtra(Long insumo2MontoPagarSicsBuroOtra) {
		this.insumo2MontoPagarSicsBuroOtra = insumo2MontoPagarSicsBuroOtra;
	}

	public Long getInsumo3MontoPagarSics() {
		return insumo3MontoPagarSics;
	}

	public void setInsumo3MontoPagarSics(Long insumo3MontoPagarSics) {
		this.insumo3MontoPagarSics = insumo3MontoPagarSics;
	}

	public Long getInsumo3MontoPagarSicsBuro() {
		return insumo3MontoPagarSicsBuro;
	}

	public void setInsumo3MontoPagarSicsBuro(Long insumo3MontoPagarSicsBuro) {
		this.insumo3MontoPagarSicsBuro = insumo3MontoPagarSicsBuro;
	}

	public Long getInsumo3MontoPagarSicsOtra() {
		return insumo3MontoPagarSicsOtra;
	}

	public void setInsumo3MontoPagarSicsOtra(Long insumo3MontoPagarSicsOtra) {
		this.insumo3MontoPagarSicsOtra = insumo3MontoPagarSicsOtra;
	}

	public Long getInsumo3MontoPagarSicsBuroOtra() {
		return insumo3MontoPagarSicsBuroOtra;
	}

	public void setInsumo3MontoPagarSicsBuroOtra(Long insumo3MontoPagarSicsBuroOtra) {
		this.insumo3MontoPagarSicsBuroOtra = insumo3MontoPagarSicsBuroOtra;
	}

	public Long getInsumo4SaldoReportadoSics() {
		return insumo4SaldoReportadoSics;
	}

	public void setInsumo4SaldoReportadoSics(Long insumo4SaldoReportadoSics) {
		this.insumo4SaldoReportadoSics = insumo4SaldoReportadoSics;
	}

	public Long getInsumo4SaldoReportadoSicsBuro() {
		return insumo4SaldoReportadoSicsBuro;
	}

	public void setInsumo4SaldoReportadoSicsBuro(Long insumo4SaldoReportadoSicsBuro) {
		this.insumo4SaldoReportadoSicsBuro = insumo4SaldoReportadoSicsBuro;
	}

	public Long getInsumo4SaldoReportadoSicsOtra() {
		return insumo4SaldoReportadoSicsOtra;
	}

	public void setInsumo4SaldoReportadoSicsOtra(Long insumo4SaldoReportadoSicsOtra) {
		this.insumo4SaldoReportadoSicsOtra = insumo4SaldoReportadoSicsOtra;
	}

	public Long getInsumo4SaldoReportadoSicsBuroOtra() {
		return insumo4SaldoReportadoSicsBuroOtra;
	}

	public void setInsumo4SaldoReportadoSicsBuroOtra(
			Long insumo4SaldoReportadoSicsBuroOtra) {
		this.insumo4SaldoReportadoSicsBuroOtra = insumo4SaldoReportadoSicsBuroOtra;
	}

	public Long getInsumo5SaldoReportadoSics() {
		return insumo5SaldoReportadoSics;
	}

	public void setInsumo5SaldoReportadoSics(Long insumo5SaldoReportadoSics) {
		this.insumo5SaldoReportadoSics = insumo5SaldoReportadoSics;
	}

	public Long getInsumo5SaldoReportadoSicsBuro() {
		return insumo5SaldoReportadoSicsBuro;
	}

	public void setInsumo5SaldoReportadoSicsBuro(Long insumo5SaldoReportadoSicsBuro) {
		this.insumo5SaldoReportadoSicsBuro = insumo5SaldoReportadoSicsBuro;
	}

	public Long getInsumo5SaldoReportadoSicsOtra() {
		return insumo5SaldoReportadoSicsOtra;
	}

	public void setInsumo5SaldoReportadoSicsOtra(Long insumo5SaldoReportadoSicsOtra) {
		this.insumo5SaldoReportadoSicsOtra = insumo5SaldoReportadoSicsOtra;
	}

	public Long getInsumo5SaldoReportadoSicsBuroOtra() {
		return insumo5SaldoReportadoSicsBuroOtra;
	}

	public void setInsumo5SaldoReportadoSicsBuroOtra(
			Long insumo5SaldoReportadoSicsBuroOtra) {
		this.insumo5SaldoReportadoSicsBuroOtra = insumo5SaldoReportadoSicsBuroOtra;
	}

	public Long getInsumo6AntiguedadAcreditado() {
		return insumo6AntiguedadAcreditado;
	}

	public void setInsumo6AntiguedadAcreditado(Long insumo6AntiguedadAcreditado) {
		this.insumo6AntiguedadAcreditado = insumo6AntiguedadAcreditado;
	}

	public String getVecesMontoPagarSistemaBanco() {
		return vecesMontoPagarSistemaBanco;
	}

	public void setVecesMontoPagarSistemaBanco(String vecesMontoPagarSistemaBanco) {
		this.vecesMontoPagarSistemaBanco = vecesMontoPagarSistemaBanco;
	}

	public Long getEndeudamiento() {
		return endeudamiento;
	}

	public void setEndeudamiento(Long endeudamiento) {
		this.endeudamiento = endeudamiento;
	}

	public String getPorcMtosdo() {
		return porcMtosdo;
	}

	public void setPorcMtosdo(String porcMtosdo) {
		this.porcMtosdo = porcMtosdo;
	}

	public Double getVecesMontoPagarSistemaSaldo() {
		return vecesMontoPagarSistemaSaldo;
	}

	public void setVecesMontoPagarSistemaSaldo(Double vecesMontoPagarSistemaSaldo) {
		this.vecesMontoPagarSistemaSaldo = vecesMontoPagarSistemaSaldo;
	}

	public String getInformacionSic() {
		return informacionSic;
	}

	public void setInformacionSic(String informacionSic) {
		this.informacionSic = informacionSic;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	
}
