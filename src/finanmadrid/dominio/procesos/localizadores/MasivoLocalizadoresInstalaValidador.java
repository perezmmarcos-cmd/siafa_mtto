package finanmadrid.dominio.procesos.localizadores;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.localizadores.MasivoLocalizadoresInstaladosBean;
import finanmadrid.constantes.ReportesConstantes.TipoEstatusLocalizador;
import finanmadrid.persistencia.pojo.FmatfTDetLocalizador;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoLocalizadoresInstalaValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	
	List<MasivoLocalizadoresInstaladosBean> lectorExcelLocalizadores = new ArrayList<MasivoLocalizadoresInstaladosBean>();
	
	public MasivoLocalizadoresInstalaValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}
	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			MasivoLocalizadoresInstaladosBean bean = (MasivoLocalizadoresInstaladosBean) objetoAValidar;
			lectorExcelLocalizadores.add(bean);
			Operaciones operaciones = null;
				
			
			if(bean.getContrato() == null  || bean.getEstatus() == null || bean.getUsuario() == null || bean.getPassword() == null ){
				contadorErrores++;
				bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS---Faltan datos en campo de contrato o estatus o usuario o password ";

			}else{
				   
					operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getContrato().trim()));
					if(operaciones != null) {
						
						if(TipoEstatusLocalizador.NO_LOGRO_INSTALAR.getClave().equals(bean.getEstatus()) 
									|| TipoEstatusLocalizador.SIN_INSTALAR.getClave().equals(bean.getEstatus()) 
										|| TipoEstatusLocalizador.INSTALADO.getClave().equals(bean.getEstatus())) {
							System.out.println("estatus valido");
						}else {
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@ESTATUS_ES_INVALIDO---El contrato proviene de un estatus diferente a 1 sin instalar, 2 no se logro instalar, 3 instalado "+operaciones.getNumeroContrato()+"@";
						}
								
								
						FmatfTDetLocalizador fmatfTDetLocalizador = (FmatfTDetLocalizador) siafaDAO.findUniqueByProperties(FmatfTDetLocalizador.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
						if(fmatfTDetLocalizador == null) {
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_EXISTE_FECHA_INSTALACION---El contrato no tiene fecha de instalacion por el agente comercial "+operaciones.getNumeroContrato()+"@";

						}
						
						   
					}else{
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@CONTRATO_NO_EXISTE---El contrato ingresado no es valido "+bean.getContrato()+"@";
					}
					
				
			}
						
			//si hay errores en el contador, se manda a bitacora
			if(contadorErrores > 0){
				String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
				throw new ValidationException(erroresSinDobleArroba);
			}
				
			System.out.println("finalizacion de ciclo ...:"+bean.getContrato());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
	}
	
}

