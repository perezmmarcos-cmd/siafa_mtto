package finanmadrid.actions.reportes.comerciales;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.OperacionComercialesForm;
import finanmadrid.persistencia.filters.reportes.comerciales.OperacionesComercialesSqlFilter;
import finanmadrid.persistencia.pojo.OperacionesComerciales;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class OperacionComercialesAction extends MenuSiafaAction {

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}
	
	
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		OperacionComercialesForm forma = (OperacionComercialesForm) form;
		
		String fechaMes1 ="";
		String fechaMes2 ="";

		String fechaAnio1 ="";
		String fechaAnio2 ="";
		
		String fechaCompleta1 = "";
		String fechaCompleta2 = "";
		
		
		if(new Long(1).equals(forma.getPeriodoMes())){
			//ENERO
			fechaMes1 = "01/01";
			fechaMes2 = "31/01";
		}else if(new Long(2).equals(forma.getPeriodoMes())){
			//FEBRERO
			fechaMes1 = "01/02";
			fechaMes2 = "28/02";
		}else if(new Long(3).equals(forma.getPeriodoMes())){
			//MARZO
			fechaMes1 = "01/03";
			fechaMes2 = "31/03";
		}else if(new Long(5).equals(forma.getPeriodoMes())){
			//ABRIL
			fechaMes1 = "01/04";
			fechaMes2 = "30/04";
		}else if(new Long(6).equals(forma.getPeriodoMes())){
			//MAYO
			fechaMes1 = "01/05";
			fechaMes2 = "31/05";
		}else if(new Long(7).equals(forma.getPeriodoMes())){
			//JUNIO
			fechaMes1 = "01/06";
			fechaMes2 = "30/06";
		}else if(new Long(9).equals(forma.getPeriodoMes())){
			//JULIO
			fechaMes1 = "01/07";
			fechaMes2 = "31/07";
		}else if(new Long(10).equals(forma.getPeriodoMes())){
			//AGOSTO
			fechaMes1 = "01/08";
			fechaMes2 = "31/08";
		}else if(new Long(11).equals(forma.getPeriodoMes())){
			//SEPTIEMBRE
			fechaMes1 = "01/09";
			fechaMes2 = "30/09";
		}else if(new Long(13).equals(forma.getPeriodoMes())){
			//OCTUBRE
			fechaMes1 = "01/10";
			fechaMes2 = "31/10";
		}else if(new Long(14).equals(forma.getPeriodoMes())){
			//NOVIEMBRE
			fechaMes1 = "01/11";
			fechaMes2 = "30/11";
		}else if(new Long(15).equals(forma.getPeriodoMes())){
			//DICIEMBRE
			fechaMes1 = "01/12";
			fechaMes2 = "31/12";
		}
		
		else if(new Long(4).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/01";
			fechaMes2 = "31/03";
		}else if(new Long(8).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/04";
			fechaMes2 = "30/06";
		}else if(new Long(12).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/07";
			fechaMes2 = "30/09";
		}else if(new Long(16).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/10";
			fechaMes2 = "31/12";
		}  
 		
		
		if(new Long(1).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2015";
			fechaAnio2 = "2015"; 
		}else if(new Long(2).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2016";
			fechaAnio2 = "2016"; 
		}else if(new Long(3).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2017";
			fechaAnio2 = "2017"; 
		}else if(new Long(4).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2018";
			fechaAnio2 = "2018"; 
		}else if(new Long(5).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2019";
			fechaAnio2 = "2019"; 
		}else if(new Long(6).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2020";
			fechaAnio2 = "2020"; 
		}else if(new Long(7).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2021";
			fechaAnio2 = "2021"; 
		}else if(new Long(8).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2022";
			fechaAnio2 = "2022"; 
		}else if(new Long(9).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2023";
			fechaAnio2 = "2023"; 
		}else if(new Long(10).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2024";
			fechaAnio2 = "2024"; 
		}else if(new Long(11).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2025";
			fechaAnio2 = "2025"; 
		}else if(new Long(12).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2026";
			fechaAnio2 = "2026"; 
		}else if(new Long(13).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2027";
			fechaAnio2 = "2027"; 
		}else if(new Long(14).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2028";
			fechaAnio2 = "2028"; 
		}else if(new Long(15).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2029";
			fechaAnio2 = "2029"; 
		}else if(new Long(16).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2030";
			fechaAnio2 = "2030"; 
		}
		
		
		fechaCompleta1 = fechaMes1+"/"+fechaAnio1;
		fechaCompleta2 = fechaMes2+"/"+fechaAnio2;
		
		Long idDatosPernivel = null; 
		Long cvePerfiles = null; 
		Long idUsuario = null;
		Long idDatosNivel1 =null;
		
		RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) getSiafaManejador().findUniqueByProperties(RelUsuarioNivel.class, "id.catUsuarios.idUsuario = ? ", forma.getIdUsr());
			if(relUsuarioNivel!=null){
				if(relUsuarioNivel.getDatosPerNiveles()!=null){
					idDatosPernivel = relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel();
					idUsuario = relUsuarioNivel.getCatUsuarios().getIdUsuario();
				}
			}
			
			Long norteCoordinador = 2311L;
			Long surCoordinador = 1993L;
			Long centroCoordinador = 457L;
			Long pueblaCoordinador = 2351L;
			Long cancunCoordinador = 3181L;
			Long guadalajaraCoordinador = 2350L;
			
			
			if(norteCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_NORTE.longValue();

			}else if(surCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_SUR.longValue();

			}else if(centroCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_CENTRO.longValue();

			}else if(pueblaCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_PUEBLA.longValue();

			}else if(cancunCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_CANCUN.longValue();

			}else if(guadalajaraCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_GUADALAJARA.longValue();

			}
			
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) getSiafaManejador().findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", forma.getIdUsr());
			if(relUsuarioPerfiles!=null){
				if(relUsuarioPerfiles.getId()!=null){
					if(relUsuarioPerfiles.getId().getCatPerfiles()!= null){
						cvePerfiles = relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil();
					}
				}
			}			
			
		generadorExcel.generarArchivo(forma.getIdUsr(), Archivos.OPERACIONES_COMERCIALES, response, new OperacionesComercialesSqlFilter(fechaCompleta1,fechaCompleta2,idDatosPernivel,cvePerfiles,idDatosNivel1));
	
	}
	
	
	
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		OperacionComercialesForm forma = (OperacionComercialesForm) form;
		
		String fechaMes1 ="";
		String fechaMes2 ="";

		String fechaAnio1 ="";
		String fechaAnio2 ="";
		
		String fechaCompleta1 = "";
		String fechaCompleta2 = "";
		
		
		if(new Long(1).equals(forma.getPeriodoMes())){
			//ENERO
			fechaMes1 = "01/01";
			fechaMes2 = "31/01";
		}else if(new Long(2).equals(forma.getPeriodoMes())){
			//FEBRERO
			fechaMes1 = "01/02";
			fechaMes2 = "28/02";
		}else if(new Long(3).equals(forma.getPeriodoMes())){
			//MARZO
			fechaMes1 = "01/03";
			fechaMes2 = "31/03";
		}else if(new Long(5).equals(forma.getPeriodoMes())){
			//ABRIL
			fechaMes1 = "01/04";
			fechaMes2 = "30/04";
		}else if(new Long(6).equals(forma.getPeriodoMes())){
			//MAYO
			fechaMes1 = "01/05";
			fechaMes2 = "31/05";
		}else if(new Long(7).equals(forma.getPeriodoMes())){
			//JUNIO
			fechaMes1 = "01/06";
			fechaMes2 = "30/06";
		}else if(new Long(9).equals(forma.getPeriodoMes())){
			//JULIO
			fechaMes1 = "01/07";
			fechaMes2 = "31/07";
		}else if(new Long(10).equals(forma.getPeriodoMes())){
			//AGOSTO
			fechaMes1 = "01/08";
			fechaMes2 = "31/08";
		}else if(new Long(11).equals(forma.getPeriodoMes())){
			//SEPTIEMBRE
			fechaMes1 = "01/09";
			fechaMes2 = "30/09";
		}else if(new Long(13).equals(forma.getPeriodoMes())){
			//OCTUBRE
			fechaMes1 = "01/10";
			fechaMes2 = "31/10";
		}else if(new Long(14).equals(forma.getPeriodoMes())){
			//NOVIEMBRE
			fechaMes1 = "01/11";
			fechaMes2 = "30/11";
		}else if(new Long(15).equals(forma.getPeriodoMes())){
			//DICIEMBRE
			fechaMes1 = "01/12";
			fechaMes2 = "31/12";
		}
		
		else if(new Long(4).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/01";
			fechaMes2 = "31/03";
		}else if(new Long(8).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/04";
			fechaMes2 = "30/06";
		}else if(new Long(12).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/07";
			fechaMes2 = "30/09";
		}else if(new Long(16).equals(forma.getPeriodoMes())){
			fechaMes1 = "01/10";
			fechaMes2 = "31/12";
		}  
 		
		
		if(new Long(1).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2015";
			fechaAnio2 = "2015"; 
		}else if(new Long(2).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2016";
			fechaAnio2 = "2016"; 
		}else if(new Long(3).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2017";
			fechaAnio2 = "2017"; 
		}else if(new Long(4).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2018";
			fechaAnio2 = "2018"; 
		}else if(new Long(5).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2019";
			fechaAnio2 = "2019"; 
		}else if(new Long(6).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2020";
			fechaAnio2 = "2020"; 
		}else if(new Long(7).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2021";
			fechaAnio2 = "2021"; 
		}else if(new Long(8).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2022";
			fechaAnio2 = "2022"; 
		}else if(new Long(9).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2023";
			fechaAnio2 = "2023"; 
		}else if(new Long(10).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2024";
			fechaAnio2 = "2024"; 
		}else if(new Long(11).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2025";
			fechaAnio2 = "2025"; 
		}else if(new Long(12).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2026";
			fechaAnio2 = "2026"; 
		}else if(new Long(13).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2027";
			fechaAnio2 = "2027"; 
		}else if(new Long(14).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2028";
			fechaAnio2 = "2028"; 
		}else if(new Long(15).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2029";
			fechaAnio2 = "2029"; 
		}else if(new Long(16).equals(forma.getPeriodoAnio())){
			fechaAnio1 = "2030";
			fechaAnio2 = "2030"; 
		}
		
		
		fechaCompleta1 = fechaMes1+"/"+fechaAnio1;
		fechaCompleta2 = fechaMes2+"/"+fechaAnio2;
		
		
		
		
		Long idDatosPernivel = null; 
		Long cvePerfiles = null; 
		Long idUsuario = null;
		
		Long idDatosNivel1 =null;
		
		RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) getSiafaManejador().findUniqueByProperties(RelUsuarioNivel.class, "id.catUsuarios.idUsuario = ? ", forma.getIdUsr());
		if(relUsuarioNivel!=null){
			if(relUsuarioNivel.getDatosPerNiveles()!=null){
				idDatosPernivel = relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel();
				idUsuario = relUsuarioNivel.getCatUsuarios().getIdUsuario();
			}
		}
			
		Long norteCoordinador = 2311L;
		Long surCoordinador = 1993L;
		Long centroCoordinador = 2654L;
		Long pueblaCoordinador = 2351L;
		Long cancunCoordinador = 3181L;
		Long guadalajaraCoordinador = 2350L;
			
			
			if(norteCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_NORTE.longValue();

			}else if(surCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_SUR.longValue();

			}else if(centroCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_CENTRO.longValue();

			}else if(pueblaCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_PUEBLA.longValue();

			}else if(cancunCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_CANCUN.longValue();

			}else if(guadalajaraCoordinador.equals(idUsuario)){
				idDatosNivel1 = SiafaConstantes.NIVEL1_GUADALAJARA.longValue();

			}
			

			
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) getSiafaManejador().findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", forma.getIdUsr());
			if(relUsuarioPerfiles!=null){
				if(relUsuarioPerfiles.getId()!=null){
					if(relUsuarioPerfiles.getId().getCatPerfiles()!= null){
						cvePerfiles = relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil();
					}
				}
			}			
			
	
		OperacionesComercialesSqlFilter filter = new OperacionesComercialesSqlFilter(fechaCompleta1,fechaCompleta2,idDatosPernivel,cvePerfiles,idDatosNivel1);
		List<OperacionesComerciales> list = (List<OperacionesComerciales>) getFilterService().findBySqlFilter(filter);

//		if(!list.isEmpty()){
//			forma.setBanderaLista("S");
//		}else{
//			forma.setBanderaLista("N");
//		}

		request.setAttribute("operaconesComercialesList", list);
		
	}
	
	
}
