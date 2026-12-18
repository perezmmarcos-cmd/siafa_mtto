
package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwBitCotizaciones;
import finanmadrid.persistencia.pojo.VwProspectoProveedor;
/**
 * 
 * 
 * @author flagunas
 *
 */
public class DatosDeLaUnidadForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	
	private Cotizaciones cotizacion;
	private List<ResidenciaMovtosCotizacion> financiamientos;
	private VwProspectoProveedor proveedor;
	private VwProspectoProveedor proveedorLocalizador;
	private VwProspectoProveedor proveedorSeguroEspecial;
	private Vehiculos vehiculo;
	private List<VwBitCotizaciones> bitacora;
	private Double totalFinanciado;
	private List<VariantesExtra> pagosIrregulares;
	private int numPagosIrregulares;
	private Double totalPagosIrregulares;
	private Long cveEstatus;
	private String txtNciRepuve;
	private String visibleVoBoSubprime;
	private String mensajeVoBoSubPrime;
	private String visibleParametrosCalculadoraSubprime;
	private String visibleParametrosIncompletoEstatus;
	private String visibleParametrosFirmasFacultadas;
	private String firmasFacultadasDescripcion;
	
	public Cotizaciones getCotizacion() {
		if (cotizacion == null){
			cotizacion = new Cotizaciones();
		}
		return cotizacion;
	}

	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}
	
	public Double getPorcentajeEnganche(){
		double indice = 0.0;
		if (cotizacion.getValorVehiculo() != null && cotizacion.getEnganche() != null){
			indice = (cotizacion.getEnganche() * 100) / cotizacion.getValorVehiculo(); 
		}
		return indice;
	}

	public List<ResidenciaMovtosCotizacion> getFinanciamientos() {
		if (financiamientos == null){
			financiamientos = new ArrayList<ResidenciaMovtosCotizacion>();
		}
		return financiamientos;
	}

	public void setFinanciamientos(List<ResidenciaMovtosCotizacion> financiamientos) {
		this.financiamientos = financiamientos;
	}

	public VwProspectoProveedor getProveedor() {
		if (proveedor == null){
			proveedor = new VwProspectoProveedor();
		}
		return proveedor;
	}

	public void setProveedor(VwProspectoProveedor proveedor) {
		this.proveedor = proveedor;
	}

	public Vehiculos getVehiculo() {
		if (vehiculo == null){
			vehiculo = new Vehiculos();
		}
		return vehiculo;
	}

	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}

	public List<VwBitCotizaciones> getBitacora() {
		if (bitacora == null){
			bitacora = new ArrayList<VwBitCotizaciones>();
		}
		return bitacora;
	}

	public void setBitacora(List<VwBitCotizaciones> bitacora) {
		this.bitacora = bitacora;
	}

	public Double getTotalFinanciado() {
		return totalFinanciado;
	}

	public void setTotalFinanciado(Double totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}

	public List<VariantesExtra> getPagosIrregulares() {
		if (pagosIrregulares == null){
			pagosIrregulares = new ArrayList<VariantesExtra>();
		}
		return pagosIrregulares;
	}

	public void setPagosIrregulares(List<VariantesExtra> pagosIrregulares) {
		this.pagosIrregulares = pagosIrregulares;
	}

	public int getNumPagosIrregulares() {
		return numPagosIrregulares;
	}

	public void setNumPagosIrregulares(int numPagosIrregulares) {
		this.numPagosIrregulares = numPagosIrregulares;
	}

	public Double getTotalPagosIrregulares() {
		return totalPagosIrregulares;
	}

	public void setTotalPagosIrregulares(Double totalPagosIrregulares) {
		this.totalPagosIrregulares = totalPagosIrregulares;
	}

	public VwProspectoProveedor getProveedorLocalizador() {
		if (proveedorLocalizador == null){
			proveedorLocalizador = new VwProspectoProveedor();
		}
		return proveedorLocalizador;
	}

	public void setProveedorLocalizador(VwProspectoProveedor proveedorLocalizador) {
		this.proveedorLocalizador = proveedorLocalizador;
	}

	public VwProspectoProveedor getProveedorSeguroEspecial() {
		if (proveedorSeguroEspecial == null){
			proveedorSeguroEspecial = new VwProspectoProveedor();
		}
		return proveedorSeguroEspecial;
	}

	public void setProveedorSeguroEspecial(
			VwProspectoProveedor proveedorSeguroEspecial) {
		this.proveedorSeguroEspecial = proveedorSeguroEspecial;
	}

	public Long getCveEstatus() {
		return cveEstatus;
	}

	public void setCveEstatus(Long cveEstatus) {
		this.cveEstatus = cveEstatus;
	}

	public String getTxtNciRepuve() {
		return txtNciRepuve;
	}

	public void setTxtNciRepuve(String txtNciRepuve) {
		this.txtNciRepuve = txtNciRepuve;
	}

	public String getVisibleVoBoSubprime() {
		return visibleVoBoSubprime;
	}

	public void setVisibleVoBoSubprime(String visibleVoBoSubprime) {
		this.visibleVoBoSubprime = visibleVoBoSubprime;
	}

	public String getMensajeVoBoSubPrime() {
		return mensajeVoBoSubPrime;
	}

	public void setMensajeVoBoSubPrime(String mensajeVoBoSubPrime) {
		this.mensajeVoBoSubPrime = mensajeVoBoSubPrime;
	}

	public String getVisibleParametrosCalculadoraSubprime() {
		return visibleParametrosCalculadoraSubprime;
	}

	public void setVisibleParametrosCalculadoraSubprime(String visibleParametrosCalculadoraSubprime) {
		this.visibleParametrosCalculadoraSubprime = visibleParametrosCalculadoraSubprime;
	}

	public String getVisibleParametrosIncompletoEstatus() {
		return visibleParametrosIncompletoEstatus;
	}

	public void setVisibleParametrosIncompletoEstatus(String visibleParametrosIncompletoEstatus) {
		this.visibleParametrosIncompletoEstatus = visibleParametrosIncompletoEstatus;
	}

	public String getVisibleParametrosFirmasFacultadas() {
		return visibleParametrosFirmasFacultadas;
	}

	public void setVisibleParametrosFirmasFacultadas(String visibleParametrosFirmasFacultadas) {
		this.visibleParametrosFirmasFacultadas = visibleParametrosFirmasFacultadas;
	}

	public String getFirmasFacultadasDescripcion() {
		return firmasFacultadasDescripcion;
	}

	public void setFirmasFacultadasDescripcion(String firmasFacultadasDescripcion) {
		this.firmasFacultadasDescripcion = firmasFacultadasDescripcion;
	}
	
	
}
