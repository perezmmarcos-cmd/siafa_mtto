package finanmadrid.beans.autorizaciones;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatEstatusAsignacion;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;


/**
 * DTO Utiliazdo para mostrar informaion de una operación y a quien a sido asignada
 * 
 * @version 1.0 17032010 
 * @author amarroqu
 */
public class SolicitudAsignadaBean {

	private Long idAsignaSolPres;
	private CatEstatusAsignacion catEstatusAsignacion;
	private ProspectoOperaciones prospectoOperaciones;
	private DatosPerNiveles datosPerNiveles;
	private Date fechaAsignacion;
	private OperadorBean operadorBean;
	private SolicitudBean solicitudBean;
	
    public SolicitudAsignadaBean() {
    	super();
    }

    /**
     * Constructor
     * 
     * @param idProsOper
     */
    public SolicitudAsignadaBean(final Long idProsOper){
    	super();
    	getSolicitudBean().setIdProsOper(idProsOper);
    }
    
    /**
     * Constructor
     * 
     * @param idProsOper
     * @param fechaEntrada
     * @param nombreCli
     * @param paternoCli
     * @param maternoCli
     * @param nombrePre
     * @param paternoPre
     * @param maternoPre
     * @param idEstatus
     * @param estatusDescripcion
     */
    public SolicitudAsignadaBean(final Long idAsignaSolPres, final Long idProsOper, final String fechaEntrada, final String nombreCli, final String paternoCli, final String maternoCli, final String nombrePre, final String paternoPre, final String maternoPre, final Long idEstatus, final String estatusDescripcion){
    	super();
    	setIdAsignaSolPres(idAsignaSolPres);
    	getSolicitudBean().setIdProsOper(idProsOper);
    	getSolicitudBean().setFechaEntrada(fechaEntrada);
    	getSolicitudBean().getClienteBean().setNombre(nombreCli);
    	getSolicitudBean().getClienteBean().setPaterno(paternoCli);
    	getSolicitudBean().getClienteBean().setMaterno(maternoCli);
    	getSolicitudBean().getPrescriptorBean().setNombre(nombrePre);
    	getSolicitudBean().getPrescriptorBean().setPaterno(paternoPre);
    	getSolicitudBean().getPrescriptorBean().setMaterno(maternoPre);
    	getSolicitudBean().setEstatusId(idEstatus);
    	getSolicitudBean().setEstatusDescripcion(estatusDescripcion);
    }
    public Long getIdAsignaSolPres() {
		return idAsignaSolPres;
	}

	public void setIdAsignaSolPres(Long idAsignaSolPres) {
		this.idAsignaSolPres = idAsignaSolPres;
	}

	public CatEstatusAsignacion getCatEstatusAsignacion() {
		return catEstatusAsignacion;
	}

	public void setCatEstatusAsignacion(CatEstatusAsignacion catEstatusAsignacion) {
		this.catEstatusAsignacion = catEstatusAsignacion;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public DatosPerNiveles getDatosPerNiveles() {
		return datosPerNiveles;
	}

	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}

	public Date getFechaAsignacion() {
		return fechaAsignacion;
	}

	public void setFechaAsignacion(Date fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public void reset(){
    	operadorBean = null;
    	solicitudBean = null;
    }
	public SolicitudBean getSolicitudBean() {
		if (solicitudBean == null){
			solicitudBean = new SolicitudBean();
		}
		return solicitudBean;
	}

	public void setSolicitudBean(SolicitudBean solicitudBean) {
		this.solicitudBean = solicitudBean;
	}

	public OperadorBean getOperadorBean() {
		if (operadorBean == null){
			operadorBean = new OperadorBean();
		}
		return operadorBean;
	}

	public void setOperadorBean(OperadorBean analistaBean) {
		this.operadorBean = analistaBean;
	}
	
    
}
