package finanmadrid.persistencia.pojo.reportes;

import hildebrando.framework.util.StringUtils;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	12/Oct/2016
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteCarteraSeguros implements Serializable {

	private String credito;
	private String statusCredito;
	private String polizaAuto;
	private String iniVigPolMulti;
	private String finVigPolMulti;
	private String finCredito;
	private Long plazo;
	private String paterno;
	private String materno;
	private String nombre;
	private String completo;
	private String fechaNacim;
	private String edad;
	private String genero;
	private String domicilio;
	private String colonia;
	private String poblacion;
	private String cp;
	private String estado;
	private String cveMapfre;
	private String marca;
	private String tipo;
	private String subTipo;
	private String transm;
	private String puertas;
	private String opcional;
	private String cilind;
	private String auto;
	private String modelo;
	private String motor;
	private String serie;
	private String seguradora;
	private String tipReg;
	private String sinTel;
	private String email;
	private String casa;
	private String oficina;
	private String celular;
	private String casa2;
	private String nextel;
	private String otro3;
	private String personaJuridica;
	private String nombreEmpresa;
	private String primaSeguroAuto;
	private String segAutoFin;
	private String origenSeguroAuto;
	private String primaSeguroVida;
	private String segVidaFinan;
	private String polizaVida;
	private String iniVigVida;
	private String finVigVida;
	private String valorFacturaVehiculo;
	private String insolutoSinSeguros;
	private String idCotizacion;
	private String broker;
	
	private String derechoPoliza;
	private String primaNeta;
	private String iva;
	private String primaTotal;
	private String montoAnual;
	
	private String fechaRealFinContrato;
	private String tipoPoliza;
	private String modoRenovacionVida;
	private String modoRenovacionAuto;
	
//	cse.derecho_poliza, cse.prima_neta,cse.iva, cse.prima_total, cse.monto_anual
	
	
	public SqlReporteCarteraSeguros(){
		super();
	}


	

	public SqlReporteCarteraSeguros(String credito, String statusCredito,
			String polizaAuto, String iniVigPolMulti, String finVigPolMulti,
			String finCredito, Long plazo, String paterno, String materno,
			String nombre, String completo, String fechaNacim, String edad,
			String genero, String domicilio, String colonia, String poblacion,
			String cp, String estado, String cveMapfre, String marca,
			String tipo, String subTipo, String transm, String puertas,
			String opcional, String cilind, String auto, String modelo,
			String motor, String serie, String seguradora, String tipReg,
			String sinTel, String email, String casa, String oficina,
			String celular, String casa2, String nextel, String otro3,
			String personaJuridica, String nombreEmpresa,
			String primaSeguroAuto, String segAutoFin, String origenSeguroAuto,
			String primaSeguroVida, String segVidaFinan, String polizaVida,
			String iniVigVida, String finVigVida, String valorFacturaVehiculo,
			String insolutoSinSeguros, String idCotizacion, String broker,
			String derechoPoliza, String primaNeta, String iva,
			String primaTotal, String montoAnual, String fechaRealFinContrato) {
		super();
		this.credito = credito;
		this.statusCredito = statusCredito;
		this.polizaAuto = polizaAuto;
		this.iniVigPolMulti = iniVigPolMulti;
		this.finVigPolMulti = finVigPolMulti;
		this.finCredito = finCredito;
		this.plazo = plazo;
		this.paterno = paterno;
		this.materno = materno;
		this.nombre = nombre;
		this.completo = completo;
		this.fechaNacim = fechaNacim;
		this.edad = edad;
		this.genero = genero;
		this.domicilio = domicilio;
		this.colonia = colonia;
		this.poblacion = poblacion;
		this.cp = cp;
		this.estado = estado;
		this.cveMapfre = cveMapfre;
		this.marca = marca;
		this.tipo = tipo;
		this.subTipo = subTipo;
		this.transm = transm;
		this.puertas = puertas;
		this.opcional = opcional;
		this.cilind = cilind;
		this.auto = auto;
		this.modelo = modelo;
		this.motor = motor;
		this.serie = serie;
		this.seguradora = seguradora;
		this.tipReg = tipReg;
		this.sinTel = sinTel;
		this.email = email;
		this.casa = casa;
		this.oficina = oficina;
		this.celular = celular;
		this.casa2 = casa2;
		this.nextel = nextel;
		this.otro3 = otro3;
		this.personaJuridica = personaJuridica;
		this.nombreEmpresa = nombreEmpresa;
		this.primaSeguroAuto = primaSeguroAuto;
		this.segAutoFin = segAutoFin;
		this.origenSeguroAuto = origenSeguroAuto;
		this.primaSeguroVida = primaSeguroVida;
		this.segVidaFinan = segVidaFinan;
		this.polizaVida = polizaVida;
		this.iniVigVida = iniVigVida;
		this.finVigVida = finVigVida;
		this.valorFacturaVehiculo = valorFacturaVehiculo;
		this.insolutoSinSeguros = insolutoSinSeguros;
		this.idCotizacion = idCotizacion;
		this.broker = broker;
		this.derechoPoliza = derechoPoliza;
		this.primaNeta = primaNeta;
		this.iva = iva;
		this.primaTotal = primaTotal;
		this.montoAnual = montoAnual;
		this.fechaRealFinContrato = fechaRealFinContrato;
	}




	public String getCredito() {
		return credito;
	}

	public void setCredito(String credito) {
		this.credito = credito;
	}

	public String getStatusCredito() {
		return statusCredito;
	}

	public void setStatusCredito(String statusCredito) {
		this.statusCredito = statusCredito;
	}

	public String getPolizaAuto() {
		return polizaAuto;
	}

	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}

	public String getIniVigPolMulti() {
		return iniVigPolMulti;
	}

	public void setIniVigPolMulti(String iniVigPolMulti) {
		this.iniVigPolMulti = iniVigPolMulti;
	}

	public String getFinVigPolMulti() {
		return finVigPolMulti;
	}

	public void setFinVigPolMulti(String finVigPolMulti) {
		this.finVigPolMulti = finVigPolMulti;
	}

	public String getFinCredito() {
		return finCredito;
	}

	public void setFinCredito(String finCredito) {
		this.finCredito = finCredito;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCompleto() {
		return completo;
	}

	public void setCompleto(String completo) {
		this.completo = completo;
	}

	public String getFechaNacim() {
		return fechaNacim;
	}

	public void setFechaNacim(String fechaNacim) {
		this.fechaNacim = fechaNacim;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getPoblacion() {
		return poblacion;
	}

	public void setPoblacion(String poblacion) {
		this.poblacion = poblacion;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCveMapfre() {
		return cveMapfre;
	}

	public void setCveMapfre(String cveMapfre) {
		this.cveMapfre = cveMapfre;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getSubTipo() {
		return subTipo;
	}

	public void setSubTipo(String subTipo) {
		this.subTipo = subTipo;
	}

	public String getTransm() {
		return transm;
	}

	public void setTransm(String transm) {
		this.transm = transm;
	}

	public String getPuertas() {
		return puertas;
	}

	public void setPuertas(String puertas) {
		this.puertas = puertas;
	}

	public String getOpcional() {
		return opcional;
	}

	public void setOpcional(String opcional) {
		this.opcional = opcional;
	}

	public String getCilind() {
		return cilind;
	}

	public void setCilind(String cilind) {
		this.cilind = cilind;
	}

	public String getAuto() {
		return auto;
	}

	public void setAuto(String auto) {
		this.auto = auto;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMotor() {
		return motor;
	}

	public void setMotor(String motor) {
		this.motor = motor;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getSeguradora() {
		return seguradora;
	}

	public void setSeguradora(String seguradora) {
		this.seguradora = seguradora;
	}

	public String getTipReg() {
		return tipReg;
	}

	public void setTipReg(String tipReg) {
		this.tipReg = tipReg;
	}

	public String getSinTel() {
		return sinTel;
	}

	public void setSinTel(String sinTel) {
		this.sinTel = sinTel;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCasa() {
		return casa;
	}

	public void setCasa(String casa) {
		this.casa = casa;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getCasa2() {
		return casa2;
	}

	public void setCasa2(String casa2) {
		this.casa2 = casa2;
	}

	public String getNextel() {
		return nextel;
	}

	public void setNextel(String nextel) {
		this.nextel = nextel;
	}

	public String getOtro3() {
		return otro3;
	}

	public void setOtro3(String otro3) {
		this.otro3 = otro3;
	}

	public String getPersonaJuridica() {
		return personaJuridica;
	}

	public void setPersonaJuridica(String personaJuridica) {
		this.personaJuridica = personaJuridica;
	}

	public String getNombreEmpresa() {
		return nombreEmpresa;
	}

	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}

	public String getPrimaSeguroAuto() {
		return primaSeguroAuto;
	}

	public void setPrimaSeguroAuto(String primaSeguroAuto) {
		this.primaSeguroAuto = primaSeguroAuto;
	}

	public String getSegAutoFin() {
		return segAutoFin;
	}

	public void setSegAutoFin(String segAutoFin) {
		this.segAutoFin = segAutoFin;
	}

	public String getOrigenSeguroAuto() {
		return origenSeguroAuto;
	}

	public void setOrigenSeguroAuto(String origenSeguroAuto) {
		this.origenSeguroAuto = origenSeguroAuto;
	}

	public String getPrimaSeguroVida() {
		return primaSeguroVida;
	}

	public void setPrimaSeguroVida(String primaSeguroVida) {
		this.primaSeguroVida = primaSeguroVida;
	}

	public String getSegVidaFinan() {
		return segVidaFinan;
	}

	public void setSegVidaFinan(String segVidaFinan) {
		this.segVidaFinan = segVidaFinan;
	}

	public String getPolizaVida() {
		return polizaVida;
	}

	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}

	public String getIniVigVida() {
		return iniVigVida;
	}

	public void setIniVigVida(String iniVigVida) {
		this.iniVigVida = iniVigVida;
	}

	public String getFinVigVida() {
		return finVigVida;
	}

	public void setFinVigVida(String finVigVida) {
		this.finVigVida = finVigVida;
	}

	public String getValorFacturaVehiculo() {
		return valorFacturaVehiculo;
	}

	public void setValorFacturaVehiculo(String valorFacturaVehiculo) {
		this.valorFacturaVehiculo = valorFacturaVehiculo;
	}

	public String getInsolutoSinSeguros() {
		return insolutoSinSeguros;
	}

	public void setInsolutoSinSeguros(String insolutoSinSeguros) {
		this.insolutoSinSeguros = insolutoSinSeguros;
	}

	public String getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(String idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public String getBroker() {
		return broker;
	}

	public void setBroker(String broker) {
		this.broker = broker;
	}




	public String getDerechoPoliza() {
		return derechoPoliza;
	}




	public void setDerechoPoliza(String derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}




	public String getPrimaNeta() {
		return primaNeta;
	}




	public void setPrimaNeta(String primaNeta) {
		this.primaNeta = primaNeta;
	}




	public String getIva() {
		return iva;
	}




	public void setIva(String iva) {
		this.iva = iva;
	}




	public String getPrimaTotal() {
		return primaTotal;
	}




	public void setPrimaTotal(String primaTotal) {
		this.primaTotal = primaTotal;
	}




	public String getMontoAnual() {
		return montoAnual;
	}




	public void setMontoAnual(String montoAnual) {
		this.montoAnual = montoAnual;
	}




	public String getFechaRealFinContrato() {
		return fechaRealFinContrato;
	}




	public void setFechaRealFinContrato(String fechaRealFinContrato) {
		this.fechaRealFinContrato = fechaRealFinContrato;
	}

	


	public String getTipoPoliza() {
		return tipoPoliza;
	}




	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}


	

	public String getModoRenovacionVida() {
		return modoRenovacionVida;
	}




	public void setModoRenovacionVida(String modoRenovacionVida) {
		this.modoRenovacionVida = modoRenovacionVida;
	}




	public String getModoRenovacionAuto() {
		return modoRenovacionAuto;
	}




	public void setModoRenovacionAuto(String modoRenovacionAuto) {
		this.modoRenovacionAuto = modoRenovacionAuto;
	}




	@Override
	public String toString() {
		
		return 
				credito //	CREDITO
				+ ","+(statusCredito==null?"":statusCredito)//	STATUS CREDITO
				+ ","+( polizaAuto ==null?"":polizaAuto)//	POLIZA AUTO
				+ ","+( iniVigPolMulti==null?"":iniVigPolMulti)//	INIVIGPOL_MULTI
				+ ","+( finVigPolMulti==null?"":finVigPolMulti)//	FINVIGPOL_MULTI
				+ ","+( finCredito ==null?"":finCredito)//	FINCREDITO
				+ ","+( plazo ==null?"":plazo)//	PLAZO
				+ ","+( paterno ==null?"":paterno)//	PATERNO
				+ ","+( materno ==null?"":materno)//	MATERNO
				+ ","+( StringUtils.replaceString(nombre, ",", "") ==null?"":StringUtils.replaceString(nombre, ",", ""))//	NOMBRE
				+ ","+( StringUtils.replaceString(completo, ",", "")==null?"":StringUtils.replaceString(completo, ",", ""))//	COMPLETO
				+ ","+( StringUtils.replaceString(fechaNacim, ",", "") ==null?"":StringUtils.replaceString(fechaNacim, ",", ""))//	FECHA NACIM/CONSTI
				+ ","+( edad ==null?"":edad)//	EDAD
				+ ","+( genero ==null?"":genero)//	GENERO/SEXO
				+ ","+( StringUtils.replaceString(domicilio, ",", "") ==null?"":StringUtils.replaceString(domicilio, ",", ""))//	DOMICILIO
				+ ","+( StringUtils.replaceString(colonia, ",", "") ==null?"":StringUtils.replaceString(colonia, ",", ""))//	COLONIA
				+ ","+( StringUtils.replaceString(poblacion, ",", "") ==null?"":StringUtils.replaceString(poblacion, ",", ""))//	POBLACION
				+ ","+( cp ==null?"":cp)//	CP
				+ ","+( StringUtils.replaceString(estado, ",", "") ==null?"":StringUtils.replaceString(estado, ",", ""))//	ESTADO
				+ ","+( cveMapfre ==null?"":cveMapfre)//	CVE_MAPFRE
				+ ","+( StringUtils.replaceString(marca, ",", "") ==null?"":StringUtils.replaceString(marca, ",", ""))//	MARCA
				+ ","+( StringUtils.replaceString(tipo, ",", "") ==null?"":StringUtils.replaceString(tipo, ",", ""))//	TIPO
				+ ","+( StringUtils.replaceString(subTipo, ",", "") ==null?"":StringUtils.replaceString(subTipo, ",", ""))//	SUB_TIPO
				+ ","+( StringUtils.replaceString(transm, ",", "") ==null?"":StringUtils.replaceString(transm, ",", ""))//	TRANSM
				+ ","+( puertas ==null?"":puertas)//	PUERTAS
				+ ","+( StringUtils.replaceString(opcional, ",", "") ==null?"":StringUtils.replaceString(opcional, ",", ""))//	OPCIONAL
				+ ","+( cilind ==null?"":cilind)//	CILIND
				+ ","+( StringUtils.replaceString(auto, ",", "") ==null?"":StringUtils.replaceString(auto, ",", ""))//	AUTO
				+ ","+( modelo ==null?"":modelo)//	MODELO
				+ ","+( StringUtils.replaceString(motor, ",", "") ==null?"":StringUtils.replaceString(motor, ",", ""))//	MOTOR
				+ ","+( StringUtils.replaceString(serie, ",", "")==null?"":StringUtils.replaceString(serie, ",", ""))//	SERIE
				+ ","+( StringUtils.replaceString(seguradora, ",", "") ==null?"":StringUtils.replaceString(seguradora, ",", ""))//	ASEGURADORA
				+ ","+( tipReg ==null?"":tipReg)//	TIPREG
				+ ","+( sinTel ==null?"":sinTel)//	SIN TEL
				+ ","+( StringUtils.replaceString(email, ",", "") ==null?"":StringUtils.replaceString(email, ",", ""))//	EMAIL
				+ ","+( casa ==null?"":casa)//	CASA
				+ ","+( oficina ==null?"":oficina)//	OFICINA
				+ ","+( celular ==null?"":celular)//	CELULAR
				+ ","+( casa2 ==null?"":casa2)//	CASA2
				+ ","+( nextel ==null?"":nextel)//	NEXTEL
				+ ","+( otro3 ==null?"":otro3)//	OTRO3
				+ ","+( StringUtils.replaceString(personaJuridica, ",", "")==null?"":StringUtils.replaceString(personaJuridica, ",", ""))//	PERSONA JURIDICA (F/M)
				+ ","+( StringUtils.replaceString(nombreEmpresa, ",", "")==null?"":StringUtils.replaceString(nombreEmpresa, ",", ""))//	NOMBRE EMPRESA
				+ ","+( primaSeguroAuto ==null?"":primaSeguroAuto)//	PRIMA SEGURO AUTO
				+ ","+( primaNeta ==null?"":primaNeta)//	PRIMA NETA
				+ ","+( derechoPoliza==null?"":derechoPoliza)//	DERECHO_POLIZA
				+ ","+( iva ==null?"":iva)//	IVA
				+ ","+( montoAnual==null?"":montoAnual)//	MONTO ANUAL
				+ ","+( StringUtils.replaceString(segAutoFin, ",", "") ==null?"":StringUtils.replaceString(segAutoFin, ",", ""))//	SEG AUTO FIN
				+ ","+( StringUtils.replaceString(origenSeguroAuto, ",", "") ==null?"":StringUtils.replaceString(origenSeguroAuto, ",", ""))//	ORIGEN SEGURO AUTO
				+ ","+( primaSeguroVida ==null?"":primaSeguroVida)//	PRIMA SEGURO VIDA
				+ ","+( StringUtils.replaceString(segVidaFinan, ",", "") ==null?"":StringUtils.replaceString(segVidaFinan, ",", ""))//	SEG VIDA FINAN
				+ ","+( polizaVida ==null?"":polizaVida)//	POLIZA VIDA
				+ ","+( iniVigVida ==null?"":iniVigVida)//	INIVIG_VIDA
				+ ","+( finVigVida ==null?"":finVigVida)//	FINVIG_VIDA
				+ ","+( valorFacturaVehiculo ==null?"":valorFacturaVehiculo)//	VALOR FACTURA VEHICULO
				+ ","+( insolutoSinSeguros ==null?"":insolutoSinSeguros)//	INSOLUTO SIN SEGUROS
				+ ","+( idCotizacion==null?"":idCotizacion)//	ID COTIZACION
				+ ","+( StringUtils.replaceString(broker, ",", "") ==null?"":StringUtils.replaceString(broker, ",", ""))//	BROKER
				+ ","+( fechaRealFinContrato==null?"":fechaRealFinContrato);//	FECHA_FIN_REAL_CONTRATO;
		
	}
	
}

