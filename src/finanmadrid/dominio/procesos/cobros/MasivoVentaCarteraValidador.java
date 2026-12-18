package finanmadrid.dominio.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.cobros.MasivoVentaCarteraBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfThistoricoMensualReporte;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoVentaCarteraValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	
	List<MasivoVentaCarteraBean> lectorExcelVentaCartera = new ArrayList<MasivoVentaCarteraBean>();
	
	public MasivoVentaCarteraValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}
	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			MasivoVentaCarteraBean bean = (MasivoVentaCarteraBean) objetoAValidar;
			lectorExcelVentaCartera.add(bean);
			Operaciones operaciones = null;
				
			
			if(bean.getContrato() == null  ){
				contadorErrores++;
				bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS---Faltan datos en campo de contrato o estatus";

			}else{
				   
					operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getContrato().trim()));
					if(operaciones != null) {
						
						
						CatParametros catParametrosReverso = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.ACTIVAR_REVERSO_VENTA_CARTERA);
						if("INACTIVO".equals(catParametrosReverso.getValor())) {
							if(operaciones.getFmatfTCatPropietario() != null) {
								if(operaciones.getFmatfTCatPropietario().getIdPropietario() != null) {
									if(!new Long(1L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += "PROVISIONAL"+"@PROPIETARIO_NO_FINANMADRID---El contrato se encuentra en propietario diferente a finanmadrid "+operaciones.getNumeroContrato()+"@";
									}
								}
							}
						}
						
						CatParametros catParametrosCargaResta = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.RESTAR_PERIODO_CARGA_LAYOUT_VENTA_CARTERA);
						CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
						Long periodo = catPeriodosContablesActivo.getIdPeriodo()-Parser.mkLong(catParametrosCargaResta.getValor());
						FmatfThistoricoMensualReporte fmatfThistoricoMensualReporte = (FmatfThistoricoMensualReporte) siafaDAO.findUniqueByProperties(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo = ? and id.operaciones.idOper = ? ", periodo,operaciones.getIdOper());
						if(fmatfThistoricoMensualReporte == null) {
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_CONGELADO---El contrato no se congelo en el periodo anterior "+operaciones.getNumeroContrato()+"@";

						}
						
						   
					}else{
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@CONTRATO_NO_EXISTE---El contrato ingresado no es valido@";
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

