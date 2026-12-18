
package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.autorizaciones.temp.BuroCreditoSolicitante;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadInfoForm;
import finanmadrid.persistencia.filters.apertura.ConsultaTotalAperturaSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.pojo.ConsultaTotalApertura;
import finanmadrid.persistencia.pojo.SqlRefPersonales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class CalidadInfoAction extends MenuSiafaAction {
	@SuppressWarnings("unused")
	private static Log log = LogFactory.getLog(CalidadInfoAction.class);
	protected FilterService filterService;
	private BuroCreditoService buroCreditoManejador;
	private RefPersonalesService refPersonalesManejador;  

	
	private List<BuroCreditoSolicitante> getSolicitanteAutenticacion(List<SqlSolicitantes> solicitantesList, Long idProsOper) throws FinanMadridException, ValidationException {
		List<BuroCreditoSolicitante> solicitantesAutenticaciones = new ArrayList<BuroCreditoSolicitante>();

		BuroCreditoSolicitante buroCreditoSolicitante;

		for (SqlSolicitantes solicitante : solicitantesList) {

			buroCreditoSolicitante = new BuroCreditoSolicitante();
			buroCreditoSolicitante.setSolicitante(solicitante);

			// La autenticación solo aplica para personas fisicas
			if (TipoPersona.FISICA.getId().equals(solicitante.getTipoPersona())) {
				try {
					buroCreditoSolicitante.setAutenticacion(buroCreditoManejador.buscarAutenticacion(idProsOper, solicitante));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			solicitantesAutenticaciones.add(buroCreditoSolicitante);
		}
		return solicitantesAutenticaciones;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadInfoForm forma = (CalidadInfoForm) form;
		
		SolicitantesSqlFilter  solicitantesSqlFilter = new SolicitantesSqlFilter(forma.getIdProsOper(),true);
		List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);

		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", forma.getIdProsOper());
		
		forma.setBuroSolicitudesAnteriores(buroCreditoManejador.getBuroSolicitudesAnteriores(vwClientesProspecto.getIdPersona(),forma.getIdProsOper()));
		forma.setSolicitantesBuroCredito(this.getSolicitanteAutenticacion(solicitantesList, forma.getIdProsOper()));
		forma.setSelectedAutenticado(false);//se setea a falso para permitir que vuelva a ejecutar la consulta a BURO

		ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(forma.getIdProsOper(),"1",vwClientesProspecto.getIdPersona());
		List<ConsultaTotalApertura> datosConsultaLista = (List<ConsultaTotalApertura>) filterService.findBySqlFilter(filter);
		
		String telefonos = "";
		String carro = "";
		String cliente = "";
		String domicilio = "";
		String emmpleoDomicilio = "";
		String empleoDatos = "";
		
		List<SqlRefPersonales> listaReferencias = refPersonalesManejador.consultaRefPersonales(forma.getIdProsOper());
		if(!listaReferencias.isEmpty()){
			forma.setListaReferencias(listaReferencias);
		}
		
		for (ConsultaTotalApertura element : datosConsultaLista) {
			telefonos +=
				""+
				(element.getTelefono_aval_casa()==null?"":" aval casa: "+element.getTelefono_aval_casa())+" "+
			(element.getTelefono_aval_celular()==null?"":" aval celular: "+element.getTelefono_aval_celular())+" "+
			(element.getTelefono_aval_oficina()==null?"":" aval oficina: "+element.getTelefono_aval_oficina())+" "+
			(element.getTelefono_empleo_tit()==null?"":" titular empleo: "+element.getTelefono_empleo_tit())+" "+
			(element.getTelefono_titular_casa()==null?"":" titular casa: "+element.getTelefono_titular_casa())+" "+
			(element.getTelefono_titular_celular()==null?"":" titular celular: "+element.getTelefono_titular_celular())+" "+
			(element.getTelefono_titular_oficina()==null?"":" titular oficina: "+element.getTelefono_titular_oficina())+" ";
			forma.setTelefonoTitular(telefonos);
			
			carro += 
				""+element.getMarca()+" "+
			element.getModelo()+" "+
			element.getAnio();
			forma.setVehiculo(carro);
			
			cliente += 
				"NOMBRE COMPLETO.- "+element.getNombre()+" "+
			element.getPaterno()+""+
			(element.getMaterno()==null?"":element.getMaterno())+"  "+
			"     RFC: "+element.getRfc()+" "+
			"     FECHA DE NACIMIENTO: "+Parser.shDate(element.getFechaNacimiento())+" "+
			"	  EDAD: "+element.getEdad();
			forma.setNombre(cliente);
			
			domicilio += 
				""+"CALLE: "+element.getCalle()+""+
			(element.getNumero_int()==null?"":element.getNumero_int())+" "+
			(element.getNumero_ext()==null?"":element.getNumero_ext())+" "+
			"CIUDAD: "+element.getCiudad()+" "+
			"ESTADO: "+element.getEstado()+" "+
			"CP: "+element.getCp()+" "+
			"COLONIA: "+element.getColonia()+" "+
			"ANTIGUEDAD: "+element.getAnios_residencia()+" "+
			"TIPO VIVIENDA: "+element.getTipo_domicilio();
			forma.setDomicilio(domicilio);
			
			emmpleoDomicilio += 
				""+element.getTipo_calle_empl()+" "+
				element.getCalle_empl()+" "+
				(element.getNumero_ext_empl()==null?"":element.getNumero_ext_empl())+" "+
				(element.getNumero_int_empl()==null?"":element.getNumero_int_empl())+" "+
				element.getColonia_empl()+" "+
				element.getCiudad_empl()+" "+
				element.getEstado_empl()+" "+
				(element.getTipo_domicilio_empl()==null?"":element.getTipo_domicilio_empl())+" "+
				(element.getMeses_residencia_empl()==null?"":element.getMeses_residencia_empl())+" "+
				"ANTIGUEDAD: "+element.getAnios_laborados();
				forma.setDireccionLaboral(emmpleoDomicilio);	
			
			empleoDatos += 
				"TIPO EMPLEO: "+element.getTipo_empleo()+" "+
			(element.getSector()==null?"":"SECTOR: "+element.getSector())+"; "+
			"TIPO CONTRATO: "+element.getTipo_contrato()+"; "+
			"ACTIVIDAD: "+element.getActividad()+"; "+
			"PUESTO: "+element.getPuesto()+"; "+
			(element.getGiro()==null?"":"GIRO: "+element.getGiro())+" "+
			(element.getNombre_jefe_inmediato()==null?"":"JEFE INMEDIATO: "+element.getNombre_jefe_inmediato())+" "+
			(element.getEmail_empleo()==null?"":"EMAIL EMPLEO "+element.getEmail_empleo());
			forma.setLaborales(empleoDatos);
		
		}
			

	}
	
	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}




	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setRefPersonalesManejador(RefPersonalesService refPersonalesManejador) {
		this.refPersonalesManejador = refPersonalesManejador;
	}
	
}