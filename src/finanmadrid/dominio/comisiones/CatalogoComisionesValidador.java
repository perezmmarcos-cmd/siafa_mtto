/**
 * 
 */
package finanmadrid.dominio.comisiones;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;
import org.hibernate.criterion.Order;

import com.ctc.wstx.util.StringUtil;

import finanmadrid.beans.comision.CargaMasivaCatalogoComisionistaBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.FmatfTEstatusComisionista;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.StringUtils;

public class CatalogoComisionesValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	private String diferenciadorProceso;
	private DomiciliosService domiciliosManejador;
	List<CargaMasivaCatalogoComisionistaBean> listaXls = new ArrayList<CargaMasivaCatalogoComisionistaBean>();

	public CatalogoComisionesValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso,
			DomiciliosService domiciliosManejador) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
		this.domiciliosManejador= domiciliosManejador;
	}

	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			CargaMasivaCatalogoComisionistaBean element = (CargaMasivaCatalogoComisionistaBean) objetoAValidar;
			
			listaXls.add(element);

			if("CARGA_CAT_COMISIONISTAS".equals(diferenciadorProceso) ||
					"CARGA_CAT_COMISIONISTAS_TEST".equals(diferenciadorProceso)){
				
				
				//El rfc esta vacio
				if(element.getRfcComisionista()== null){
					contadorErrores++;
					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_RFC_COMISIONISTA"+ "_____"+element.getRfcComisionista()+" ESTÁ VACÍO... @";
				}else {
					element.getRfcComisionista().substring(4,10);
					Date fecha = Parser.mkDate(element.getRfcComisionista().substring(4,10), "yyMMdd");
					String sFecha = Parser.shDate(fecha);
					System.out.println(sFecha);;
				}
				
				List<CatComisionistas> comisionistaslist = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? ",element.getRfcComisionista(), element.getCuenta());
				
				//El rfc tiene mas de 1 coincidencia 
				if(!comisionistaslist.isEmpty()){
					if( comisionistaslist.size() >1){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_RFC"+ "_____"+element.getRfcComisionista()+" EXISTE MÁS DE UN RFC EN EL CATALOGO... @";

					}	
				}
				
				//No se ingreso el nombre del comisionista
				if(element.getNombreComisionista() == null){
					contadorErrores++;
					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_NOMBRE"+ "_____"+element.getNombreComisionista()+" NO SE INGRESO NOMBRE DE COMISIONISTA... @";

				}

				//No se ingreso el paterno del comisionista fisico
				if("F".equals(element.getTipoPersona())){
					if(element.getPaternoComisionista() == null){
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_PATERNO"+ "_____"+element.getPaternoComisionista()+" NO SE INGRESO APELLIDO PATERNO DEL COMISIONISTA... @";

					}					
				}
				
				//No se ingreso el materno del comisionista fisico
				if("F".equals(element.getTipoPersona())){
					if(element.getMaternoComisionista() == null){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_MATERNO"+ "_____"+element.getMaternoComisionista()+" NO SE INGRESO APELLIDO MATERNO DEL COMISIONISTA... @";

					}
				}
				
				//tipo de comisionista incorrecto
				Long tipoComisionista = 0L;
				
				if("C".equals(element.getTipoComisionista())){
					tipoComisionista =TipoComisionista.COMISIONISTA.getId();// "Comisionista";
				}else if("H".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.HONORARIOS.getId();//"Honorarios";
				}else if("A".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.ASIMILADOS.getId();//"Asimilados";
				}else if("RS".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.R_SIMPLIFICADO.getId();
				}else if("MI".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.PERSONA_MORAL_PMI.getId();
				}else if("FI".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.PERSONA_FISICA_PFI.getId();
				}else if("CO".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.COSTOS_ORIGINACION_CO.getId();
				}else if("RH".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.COSTOS_OPERACION_RH.getId();
				}else if("RI".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.R_SIMPLIFICADO_INCENTIVO.getId();
				}else if("AI".equals(element.getTipoComisionista())){
					tipoComisionista = TipoComisionista.ASIMILADO_INCENTIVO.getId();
				}else {
					contadorErrores++;
					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"TIPO_COMISIONISTA_CVE"+ "_____"+element.getTipoComisionista()+" NO SE CAPTURO CORRECTAMENTE LA CLAVE DE TIPO DE COMISIONISTA... @";
				
				}
				
				//El tipo de comisionista no se capturo correctamente
				FmatfTCatTipoComisionista fmatfTCatTipoComisionista = (FmatfTCatTipoComisionista)
						siafaDAO.findUniqueByProperties(FmatfTCatTipoComisionista.class, "idTipoComisionista = ? ", tipoComisionista);
				if(fmatfTCatTipoComisionista==null){
//					if(!"Comisionista".equals(fmatfTCatTipoComisionista.getDescripcion())){
//						if(!"Honorarios".equals(fmatfTCatTipoComisionista.getDescripcion())){
							contadorErrores++;
							element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "@ "+element.getNumeroConsecutivo()+"TIPO_COMISIONISTA"+ "_____"+element.getTipoComisionista()+" NO SE CAPTURO CORRECTAMENTE EL TIPO DE COMISIONISTA... @";
//
//						}					
//					}
				}
//				if(fmatfTCatTipoComisionista.getIdTipoPersona().intValue()==0);element.getTipoPersona();
				//No se ingreso el correo del comisionista
//				if(element.getCorreo() == null){
//					contadorErrores++;
//					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CORREO"+ "_____"+element.getCorreo()+" NO SE INGRESO EL CORREO DEL COMISIONISTA... @";
//				}

				//La clabe de banco esta mal capturada
				if(element.getCuenta()==null){
					contadorErrores++;
					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+" , "+element.getClaveBanco()+" LA CUENTA VIENE VACIA ... @";
				}

				if(element.getCuenta()!=null){
					if(element.getCuenta().length() != 18){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+element.getCuenta()+" , "+element.getClaveBanco()+" LA CUENTA NO ES DE 18 DIGITOS ... @";
					}
					String claveBanco = element.getCuenta().substring(0,3);
					List<CatBancos> catBancosList = (List<CatBancos>) siafaDAO.findByProperties(CatBancos.class, "cveBanco = ? ", claveBanco);
					if(catBancosList.isEmpty()){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+claveBanco+" , "+element.getClaveBanco()+" CLABE DE 3 DIGITOS CTA NO EXISTE EN CATALOGOS ... @";
					}
					
					if(element.getClaveBanco()==null){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+" , "+element.getClaveBanco()+" LA CLABE DE 3 DIGITOS VIENE VACIA ... @";
					}else if(element.getClaveBanco()!=null && !element.getClaveBanco().equals(claveBanco) ){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+" , "+element.getClaveBanco()+" LA CLABE DE 3 DIGITOS VS CUENTA NO COINCIDEN ... @";
					}
				}
				
				//La clabe de banco esta mal capturada
//				CatBancos catBancos = (CatBancos) siafaDAO.findUniqueByProperties(CatBancos.class, "cveBanco = ? ", element.getClaveBanco());
//				if(catBancos == null){
//					contadorErrores++;
//					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+element.getClaveBanco()+" , "+element.getClaveBanco()+"NO CORRESPONDE CUENTA CLABE Y CLABE DE TRES DIGITOS ... @";
//				}
				
				String tipoCuenta = "";
				if("C".equals(element.getTipoCuenta().trim())){
					tipoCuenta = "CUENTA CLABE";
				}else if("T".equals(element.getTipoCuenta().trim())){
					tipoCuenta = "TARJETA DEBITO";
				}
				
				//El tipo de cuenta esta mal capturado
				CatTiposCuenta catTiposCuenta = (CatTiposCuenta) siafaDAO.findUniqueByProperties(CatTiposCuenta.class, "descripcion = ? ", tipoCuenta.trim());
				if(catTiposCuenta!=null){
					if(!"CUENTA CLABE".equals(catTiposCuenta.getDescripcion())){
						if(!"TARJETA DEBITO".equals(catTiposCuenta.getDescripcion())){
							contadorErrores++;
							element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_TIPO_CUENTA"+ "_____"+element.getTipoPersona()+" NO CORRESPONDE A CUENTA CLABE o TARJETA DEBITO... @";
						}
					}
				}
				
				//La cuenta es diferente a 18 caracteres
				if(element.getCuenta() == null){
					if(element.getCuenta().length() != 18){
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CLABE_BANCO"+ "_____"+element.getCuenta()+" NO ES UNA CUENTA VALIDA... @";

					}
				}	

				String estatus = "";
				if("A".equals(element.getEstatus())){
					estatus = "ACTIVO";
				}else if("I".equals(element.getEstatus())){
					estatus = "INACTIVO";
				}
				
				//El tipo estatus no se capturo correctamente
				FmatfTEstatusComisionista fmatfTEstatusComisionista = (FmatfTEstatusComisionista) siafaDAO.findUniqueByProperties(FmatfTEstatusComisionista.class, "descripcion = ? ", estatus);
				if(fmatfTEstatusComisionista!=null){
					if(!"ACTIVO".equals(fmatfTEstatusComisionista.getDescripcion())){
						if(!"INACTIVO".equals(fmatfTEstatusComisionista.getDescripcion())){
							contadorErrores++;
							element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_ESTATUS_COMISIONISTA"+ "_____"+element.getEstatus()+" NO SE CAPTURO CORRECTAMENTE EL ESTATUS DEL COMISIONISTA... @";
						}
					}
				}
				
				String tipoPersona = "";
				if("F".equals(element.getTipoPersona())){
					tipoPersona = "FISICA";//
				}else if("M".equals(element.getTipoPersona())){
					tipoPersona = "MORAL";
				}
				
				//El tipo de persona esta mal capturado
				if(!"FISICA".equals(tipoPersona)){
					if(!"MORAL".equals(tipoPersona)){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_TIPO_PERSONA"+ "_____"+element.getTipoPersona()+" NO CORRESPONDE A PERSONA FISICA O MORAL... @";
					}
				}
				//El tipo de persona esta mal capturado
				if("FISICA".equals(tipoPersona)){
					if(fmatfTCatTipoComisionista!=null&& fmatfTCatTipoComisionista.getIdTipoPersona().intValue()==2) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_TIPO_PERSONA"+ "_____"+element.getTipoPersona()+" NO CORRESPONDE CON TIPO DE COMISIONISTA... @";
					}
					// si es comisionista y no trae CURP
					if("A".equals(element.getTipoComisionista())&&
							element.getCurp()== null ) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CURP"+ "_____"+element.getTipoPersona()+" DEBE CAPTURAR CURP PARA TIPO COMISIONISTA... @";
					
					}
					// si es comisionista y no trae CURP
					if("A".equals(element.getTipoComisionista())&& element.getCurp()!= null && 
							element.getCurp().length()  != 18) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CURP"+ "_____"+element.getTipoPersona()+" LA LONGITUD DE LA CURP NO CORRESPONDE A 18 DIGITOS... @";
					
					}
					if("A".equals(element.getTipoComisionista())&& element.getCurp()!= null && 
							 !element.getCurp().contains(element.getRfcComisionista().substring(0, 10))) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_CURP"+ "_____"+element.getTipoPersona()+" LA CURP NO ESTA CORRECTAMENTE FORMADA... @";
					}
				}
				if("MORAL".equals(tipoPersona)){
					if(fmatfTCatTipoComisionista!=null&&fmatfTCatTipoComisionista.getIdTipoPersona().intValue()==1) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_TIPO_COMISIONISTA"+ "_____"+element.getTipoPersona()+" NO CORRESPONDE CON TIPO DE COMISIONISTA... @";
					}
				}
			}
			
			for (CargaMasivaCatalogoComisionistaBean iterable_element : listaXls) {
				if(!element.getNumeroConsecutivo().equals(iterable_element.getNumeroConsecutivo())){
					if(element.getRfcComisionista().equals(iterable_element.getRfcComisionista()) &&
							element.getNombreComisionista().equals(iterable_element.getNombreComisionista()) &&
							element.getCuenta().equals(iterable_element.getCuenta())){
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_EL RFC "+element.getRfcComisionista()+" EL NOMBRE DEL COMISIONISTA "+ ""+element.getNombreComisionista()+" Y LA CUENTA "+element.getCuenta()+" YA SE ENCUENTRA EN ESTA CARGA... @";
					}
				}
			}
			
			if("A".equals(element.getTipoComisionista())){
				if(element.getCp()== null || "".equals(element.getCp())){
					contadorErrores++;
					element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_DOMICILIO"+ "_____"+" PARA ESTE COMISIONISTA SE REQUIERE CP @";
				
				}
				if(element.getCp()!=null) {
					if(!validarDireccion(element.getCp(),element.getEstado(),null,null,null)) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_DOMICILIO"+ "_____"+" ESTADO NO CORRESPONDE CON CP @";
					}
					
					if(!validarDireccion(element.getCp(),null,element.getCiudad(),null,null)) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_DOMICILIO"+ "_____"+" CIUDAD NO CORRESPONDE CON CP @";
					}
					if(!validarDireccion(element.getCp(),null,null,	element.getColonia(),null)) {
						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_DOMICILIO"+ "_____"+" COLONIA NO CORRESPONDE CON CP @";
					}
					if(!validarDireccion(element.getCp(),null,null,null,element.getTipoCalle())) {

						contadorErrores++;
						element.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						descripcionErrores += "@ "+element.getNumeroConsecutivo()+"_DOMICILIO"+ "_____"+" TIPO DE CALLE INCORRECTA @";
					}
				}
			}
			
			if(contadorErrores > 0){
				String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
				throw new ValidationException(erroresSinDobleArroba);
			}
			System.out.println("final...");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	boolean validarDireccion(String cp, String estado, String ciudad, String colonia, String tipoCalle) {
		boolean resultado=false;
		try {
			if(estado!=null) {
				List<ClaveDescripcion> estados = domiciliosManejador.consultarCatalogoEstados(cp);
				for(ClaveDescripcion element :estados ) {
					if(element.getDescripcion().equals( estado.toUpperCase())) {
						return true;
					}
				}
			}
			if(ciudad !=null) {
				List<ClaveDescripcion> ciudades = domiciliosManejador.consultarCatalogoCiudades(cp);
				
				for(ClaveDescripcion element :ciudades ) {
					if(element.getDescripcion().equals(ciudad.toUpperCase())) {
						return true;
					}
				}				
			}
			if(colonia!=null) {
				List<ClaveDescripcion> colonias = domiciliosManejador.consultarCatalogoColonias(cp);
				for(ClaveDescripcion element :colonias ) {
					if(element.getDescripcion().equals(colonia.toUpperCase())) {
						return true;
					}
				}
			}
			if(tipoCalle!=null) {
				@SuppressWarnings("unchecked")
				List <CatTiposCalle> listTipoCalle = (List<CatTiposCalle>) siafaDAO.findAll(CatTiposCalle.class);
				for(CatTiposCalle element :listTipoCalle ) {
					if(element.getDescripcion().equals(tipoCalle.toUpperCase())) {
						return true;
					}
				}				
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return resultado;
	}
	
	
}
