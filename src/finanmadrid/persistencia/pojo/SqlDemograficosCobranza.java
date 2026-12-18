package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDemograficosCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	Long idOper;//ID_OPER,
	String numCredito;//NUM_CREDITO,
	String nombre;//NOMBRE,
	String rfc;//RFC,
	String cuentaPago;//CUENTA_PAGO,
	String Aval;//AVAL,
	String telAvalCasa;//TEL_AVAL_CASA,
	String telTitCasa;//TEL_TIT_CASA,
	String telTitTrabajo;//TEL_TIT_TRABAJO,
	String telTitCel;//TEL_TIT_CEL,
	String eMail;//E_MAIL,
	String nombreRef1;//NOMBRE_REF_1,
	String parentesco1;//PARENTESCO_1,
	String telRef1Casa;//TEL_REF1_CASA,
	String telRef1Ofi;//TEL_REF1_OFI,
	String telRef1Cel;//TEL_REF1_CEL,
	String nombreRef2;//NOMBRE_REF_2,
	String parentesco2;//PARENTESCO_2,
	String telRef2Casa;//TEL_REF2_CASA,
	String telRef2Ofi;//TEL_REF2_OFI,
	String telRef2Cel;//TEL_REF2_CEL,
	String nombreRef3;//NOMBRE_REF_3,
	String parentesco3;//PARENTESCO_3,
	String telRef3Casa;//TEL_REF3_CASA,
	String telRef3Ofi;//TEL_REF3_OFI,
	String telRef3Cel;//TEL_REF3_CEL,
	String direccionCalle;//DIRECCION_CALLE,
	String numeroExt;//NUMERO_EXT,
	String numInt;//NUM_INTERIOR,
	String colonia;//COLONIA,
	String delegMunicipio;//DELEG_MUNICIPIO,
	String ciudad;//CIUDAD,
	String estado;//ESTADO,
	String codigoPostal;//CODIGO_POSTAL
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumCredito() {
		return numCredito;
	}
	public void setNumCredito(String numCredito) {
		this.numCredito = numCredito;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCuentaPago() {
		return cuentaPago;
	}
	public void setCuentaPago(String cuentaPago) {
		this.cuentaPago = cuentaPago;
	}
	public String getAval() {
		return Aval;
	}
	public void setAval(String aval) {
		Aval = aval;
	}
	public String getTelAvalCasa() {
		return telAvalCasa;
	}
	public void setTelAvalCasa(String telAvalCasa) {
		this.telAvalCasa = telAvalCasa;
	}
	public String getTelTitCasa() {
		return telTitCasa;
	}
	public void setTelTitCasa(String telTitCasa) {
		this.telTitCasa = telTitCasa;
	}
	public String getTelTitTrabajo() {
		return telTitTrabajo;
	}
	public void setTelTitTrabajo(String telTitTrabajo) {
		this.telTitTrabajo = telTitTrabajo;
	}
	public String getTelTitCel() {
		return telTitCel;
	}
	public void setTelTitCel(String telTitCel) {
		this.telTitCel = telTitCel;
	}
	public String geteMail() {
		return eMail;
	}
	public void seteMail(String eMail) {
		this.eMail = eMail;
	}
	public String getNombreRef1() {
		return nombreRef1;
	}
	public void setNombreRef1(String nombreRef1) {
		this.nombreRef1 = nombreRef1;
	}
	public String getParentesco1() {
		return parentesco1;
	}
	public void setParentesco1(String parentesco1) {
		this.parentesco1 = parentesco1;
	}
	public String getTelRef1Casa() {
		return telRef1Casa;
	}
	public void setTelRef1Casa(String telRef1Casa) {
		this.telRef1Casa = telRef1Casa;
	}
	public String getTelRef1Ofi() {
		return telRef1Ofi;
	}
	public void setTelRef1Ofi(String telRef1Ofi) {
		this.telRef1Ofi = telRef1Ofi;
	}
	public String getTelRef1Cel() {
		return telRef1Cel;
	}
	public void setTelRef1Cel(String telRef1Cel) {
		this.telRef1Cel = telRef1Cel;
	}
	public String getNombreRef2() {
		return nombreRef2;
	}
	public void setNombreRef2(String nombreRef2) {
		this.nombreRef2 = nombreRef2;
	}
	public String getParentesco2() {
		return parentesco2;
	}
	public void setParentesco2(String parentesco2) {
		this.parentesco2 = parentesco2;
	}
	public String getTelRef2Casa() {
		return telRef2Casa;
	}
	public void setTelRef2Casa(String telRef2Casa) {
		this.telRef2Casa = telRef2Casa;
	}
	public String getTelRef2Ofi() {
		return telRef2Ofi;
	}
	public void setTelRef2Ofi(String telRef2Ofi) {
		this.telRef2Ofi = telRef2Ofi;
	}
	public String getTelRef2Cel() {
		return telRef2Cel;
	}
	public void setTelRef2Cel(String telRef2Cel) {
		this.telRef2Cel = telRef2Cel;
	}
	public String getNombreRef3() {
		return nombreRef3;
	}
	public void setNombreRef3(String nombreRef3) {
		this.nombreRef3 = nombreRef3;
	}
	public String getParentesco3() {
		return parentesco3;
	}
	public void setParentesco3(String parentesco3) {
		this.parentesco3 = parentesco3;
	}
	public String getTelRef3Casa() {
		return telRef3Casa;
	}
	public void setTelRef3Casa(String telRef3Casa) {
		this.telRef3Casa = telRef3Casa;
	}
	public String getTelRef3Ofi() {
		return telRef3Ofi;
	}
	public void setTelRef3Ofi(String telRef3Ofi) {
		this.telRef3Ofi = telRef3Ofi;
	}
	public String getTelRef3Cel() {
		return telRef3Cel;
	}
	public void setTelRef3Cel(String telRef3Cel) {
		this.telRef3Cel = telRef3Cel;
	}
	public String getDireccionCalle() {
		return direccionCalle;
	}
	public void setDireccionCalle(String direccionCalle) {
		this.direccionCalle = direccionCalle;
	}
	public String getNumeroExt() {
		return numeroExt;
	}
	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}
	public String getNumInt() {
		return numInt;
	}
	public void setNumInt(String numInt) {
		this.numInt = numInt;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getDelegMunicipio() {
		return delegMunicipio;
	}
	public void setDelegMunicipio(String delegMunicipio) {
		this.delegMunicipio = delegMunicipio;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getCodigoPostal() {
		return codigoPostal;
	}
	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	@Override
	public String toString() {
		return  numCredito 	+ "|" 
				+ nombre 		+ "|"
				+ rfc 			+ "|" 
				+ cuentaPago 	+ "|"
				+ Aval 			+ "|"
				+ telAvalCasa 	+ "|"
				+ telTitCasa	+ "|"
				+ telTitTrabajo + "|"
				+ telTitCel 	+ "|"
				+ eMail 		+ "|"
				+ nombreRef1	+ "|"
				+ parentesco1 	+ "|"
				+ telRef1Casa 	+ "|" 
				+ telRef1Ofi 	+ "|"
				+ telRef1Cel    + "|"
				+ nombreRef2 	+ "|"
				+ parentesco2 	+ "|"
				+ telRef2Casa	+ "|"
				+ telRef2Ofi 	+ "|"
				+ telRef2Cel	+ "|"
				+ nombreRef3	+ "|"
				+ parentesco3	+ "|"
				+ telRef3Casa 	+ "|"
				+ telRef3Ofi	+ "|"
				+ telRef3Cel 	+ "|"
				+ direccionCalle + "|"
				+ numeroExt		+ "|"
				+ numInt 		+ "|"
				+ colonia 		+ "|"
				+ delegMunicipio + "|"
				+ ciudad 		+ "|"
				+ estado		+ "|"
				+ codigoPostal;
	}


	
}
