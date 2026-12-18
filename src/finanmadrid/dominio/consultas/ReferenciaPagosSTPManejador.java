package finanmadrid.dominio.consultas;

import java.text.DecimalFormat;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.cobros.Panel.RptContratoReferenciaPanelSqlFilter;
import finanmadrid.persistencia.filters.reportes.cobros.referenciaSTP.RptContratoReferenciaStpSqlFilter;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.reportes.cobros.panel.RptContratoReferenciaPanel;
import finanmadrid.persistencia.pojo.reportes.cobros.referenciaStp.RptContratoReferenciaStp;
import finanmadrid.persistencia.servicios.FilterService;

public class ReferenciaPagosSTPManejador extends SiafaManejador implements ReferenciaPagosSTPService{
	
	private static Log log = LogFactory.getLog(ReferenciaPagosSTPManejador.class);
	
	private FilterService filterService;
	
	
	public String generarReferencia() {
		
		Long  institucion1 =	6L;
		Long  institucion2 =	4L;
		Long  institucion3 =	6L;

		Long plaza4 =		0L;
		Long plaza5 =		1L;
		Long plaza6 =		0L;
		
		Long cuenta7 =		1L;
		Long cuenta8 =		4L;
		Long cuenta9 =		2L;
		Long cuenta10 =		3L;
		Long cuenta11 =		1L;
		Long cuenta12 =		0L;
		Long cuenta13 =		0L;
		
		Long cuenta14 =		0L;
		Long cuenta15 =		0L;
		Long cuenta16 =		0L;
		Long cuenta17 =		0L;
		
		
		Long digitoVerificador = 0L;
		
		String plaza ="";
		String cuenta="";
		String institucion="";
		
		String referencia="";


		try {
			Long ultimoInstitucion =(Long) this.getMax(FmatfTReferenciasPagosStp.class,"institucion","idOper is not null ");
			Long ultimoPlaza =(Long) this.getMax(FmatfTReferenciasPagosStp.class,"plaza","idOper is not null and plaza <> 180 ");
			Long ultimocuenta1 =(Long) this.getMax(FmatfTReferenciasPagosStp.class,"cuenta1","idOper  is not null ");
			Long ultimocuenta2 =(Long) this.getMax(FmatfTReferenciasPagosStp.class,"cuenta2","idOper  is not null and plaza= "+ultimoPlaza);
			
			if(ultimoInstitucion !=null && ultimoInstitucion !=0) {
				institucion = new DecimalFormat("000").format((ultimoInstitucion==null?0.0:ultimoInstitucion));
				
				institucion1= new Long(institucion.substring(0,1));
				institucion2= new Long(institucion.substring(1,2));
				institucion3= new Long(institucion.substring(2,3));
			}
			
			if(ultimoPlaza!=null && ultimoPlaza!=0) {
				
				if(ultimocuenta2.intValue()==9999) {
					if(ultimoPlaza==999) {
						ultimoPlaza =0L;
					}else if(ultimoPlaza.intValue()==179){
						ultimoPlaza	= 181l;
					}else {
						ultimoPlaza++;
					}
					
				}
				plaza = new DecimalFormat("000").format((ultimoPlaza==null?0.0:ultimoPlaza));
				
				plaza4= new Long(plaza.substring(0,1));
				plaza5= new Long(plaza.substring(1,2));
				plaza6= new Long(plaza.substring(2,3));
			}
			
			if(ultimocuenta1!=null && ultimocuenta1!=0) {
				cuenta = new DecimalFormat("0000000").format((ultimocuenta1==null?0.0:ultimocuenta1));
				
				cuenta7=new Long(cuenta.substring(0,1));
				cuenta8=new Long(cuenta.substring(1,2));
				cuenta9=new Long(cuenta.substring(2,3));
				cuenta10=new Long(cuenta.substring(3,4));
				cuenta11=new Long(cuenta.substring(4,5));
				cuenta12=new Long(cuenta.substring(5,6));
				cuenta13=new Long(cuenta.substring(6,7));
				
			}
			
			if(ultimocuenta2!=null && ultimocuenta2!=0||ultimocuenta1!=null) {
				if(ultimocuenta2.intValue()!=9999) {
					ultimocuenta2++;
				}else {
					ultimocuenta2=0L;
				}
				cuenta = new DecimalFormat("0000").format((ultimocuenta2==null?0.0:ultimocuenta2));
				
				cuenta14=new Long(cuenta.substring(0,1));
				cuenta15=new Long(cuenta.substring(1,2));
				cuenta16=new Long(cuenta.substring(2,3));
				cuenta17=new Long(cuenta.substring(3,4));
				
			}			
			
			digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
				DigitoVerificadorNumeracion.CLABE_INTERBANCARIA,
				//646
				institucion1, institucion2, institucion3,
				//010
				plaza4, plaza5, plaza6,
				//siempre fijo. 1	4	2	3	1	0	0
				cuenta7, cuenta8, cuenta9, cuenta10, cuenta11, cuenta12, cuenta13,
				//incrementa en uno
				cuenta14,cuenta15,cuenta16,cuenta17
		);
		
		referencia=""+institucion1+ institucion2+ institucion3+
				plaza4+ plaza5+plaza6+
				cuenta7+ cuenta8+ cuenta9+ cuenta10+ cuenta11+ cuenta12+ cuenta13+
				cuenta14+cuenta15+cuenta16+cuenta17+digitoVerificador;
		
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return referencia;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarRecibosPagados(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List <RptContratoReferenciaStp>  consultarHistoricoReferencias()throws FinanMadridException{
		try {;
			
			RptContratoReferenciaStpSqlFilter filterRefs = new RptContratoReferenciaStpSqlFilter();
			List <RptContratoReferenciaStp> lista = (List<RptContratoReferenciaStp>) filterService.findBySqlFilter(filterRefs);
			
			return lista;

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarRecibosPagados(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List <RptContratoReferenciaPanel>  consultarHistoricoCtasPanel()throws FinanMadridException{
		try {;
			
		RptContratoReferenciaPanelSqlFilter filterRefs = new RptContratoReferenciaPanelSqlFilter();
			List <RptContratoReferenciaPanel> lista = (List<RptContratoReferenciaPanel>) filterService.findBySqlFilter(filterRefs);
			
			return lista;

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
