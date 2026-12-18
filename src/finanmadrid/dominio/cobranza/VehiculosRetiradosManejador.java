package finanmadrid.dominio.cobranza;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.VehiculosRetiradosForm;
import finanmadrid.persistencia.filters.cobranza.VehiculosRetiradosSqlFilter;
import finanmadrid.persistencia.pojo.CatRetirados;
import finanmadrid.persistencia.pojo.CatRetiradosDefinitivo;
import finanmadrid.persistencia.pojo.SeguimientosVehiculo;
import finanmadrid.persistencia.pojo.SqlVehiculosRetirados;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class VehiculosRetiradosManejador extends SiafaManejador implements VehiculosRetiradosService
{
	private static Log log = LogFactory.getLog(VehiculosRetiradosManejador.class);
	//private DetalleService detalleManejador;
	private FilterService filterService;
	private CatalogosService catalogosManejador;
    //private DetalleOperacionService detalleOperacionesManejador; 

	//obtiene datos del SqlPojo
	@Override
	public List<SqlVehiculosRetirados> consultarVehiculosRetirados(VehiculosRetiradosBean operadorBean,VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException 
	{
		try{
			VehiculosRetiradosSqlFilter sqlFilter = new VehiculosRetiradosSqlFilter(operadorBean);
			List <SqlVehiculosRetirados> list = (List <SqlVehiculosRetirados>) filterService.findBySqlFilter(sqlFilter);
			vehiculosRetiradosForm.getPaginadorVehiculos().setMaxRows(list.size());
			List<SqlVehiculosRetirados> li = (List<SqlVehiculosRetirados>) filterService.findBySqlFilter(sqlFilter,vehiculosRetiradosForm.getPaginadorVehiculos().getCurrentIndex(),vehiculosRetiradosForm.getPaginadorVehiculos().getPageSize());
			return li;
			
		} catch(Exception ex){
			throw new FinanMadridException(ex);
		}
	}
	//guarda datos en seguimientosVehiculo
	@Override
	public void guardarEstatusRetirados(final Long idOper, VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException 
	{
		log.debug("Guardando estatus vehiculos retirados...");
		try {
			SeguimientosVehiculo seguimientosVehiculo = (SeguimientosVehiculo) findById(idOper, SeguimientosVehiculo.class); 
			
			if(vehiculosRetiradosForm.getCboRetirados()==null)//valida nulo
			{vehiculosRetiradosForm.setCboRetirados(10L);}
			if(vehiculosRetiradosForm.getCboRetirados2()==null)//valida nulo
			{vehiculosRetiradosForm.setCboRetirados2(10L);}
			if(vehiculosRetiradosForm.getCboRetirados()==1 && vehiculosRetiradosForm.getCboRetirados2()==10 )//definitiva
			{   
				seguimientosVehiculo.setFechaVenta(new Date());
				seguimientosVehiculo.setIdStatusRetirado(vehiculosRetiradosForm.getCboRetirados());
				seguimientosVehiculo.setIdStatusDefinitivo(null);
			}
			if(vehiculosRetiradosForm.getCboRetirados()==2 && vehiculosRetiradosForm.getCboRetirados2()==10 )//garantia
			{
				seguimientosVehiculo.setFechaVenta(null);
				seguimientosVehiculo.setIdStatusRetirado(vehiculosRetiradosForm.getCboRetirados());
				seguimientosVehiculo.setIdStatusDefinitivo(null);
			}
			if((vehiculosRetiradosForm.getCboRetirados()==1 && (vehiculosRetiradosForm.getCboRetirados2()==3 )
					||( vehiculosRetiradosForm.getCboRetirados()==1 && vehiculosRetiradosForm.getCboRetirados2()==4 )) )// venta directa o referenciada
			{
				seguimientosVehiculo.setFechaVenta(new Date());
				seguimientosVehiculo.setIdStatusRetirado(vehiculosRetiradosForm.getCboRetirados());
				seguimientosVehiculo.setIdStatusDefinitivo(vehiculosRetiradosForm.getCboRetirados2());
			}
			seguimientosVehiculo.setIdProsOper(vehiculosRetiradosForm.getTxtIdProsOper());
		    seguimientosVehiculo.setMontoVenta(vehiculosRetiradosForm.getTxtMontoVenta());
			guardar(seguimientosVehiculo);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar estatus vehiculos retirados.");
		}
	}
	//listas de combos
	@Override
	public void chLsts(VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException 
	{
		vehiculosRetiradosForm.setLstRetirados(catalogosManejador.getCatalogoComoClaveDescripcion(CatRetirados.class, "idStatusRetirado", "descripcion"));
		vehiculosRetiradosForm.setLstRetirados2(catalogosManejador.getCatalogoComoClaveDescripcion(CatRetiradosDefinitivo.class,"idStatusDefinitivo","descripcion"));
		if (vehiculosRetiradosForm.getLstRetirados()== null)
			vehiculosRetiradosForm.setLstRetirados(new ArrayList<ClaveDescripcion>());
	}
	//seteo el bean que formara el filter, con los valores de la forma
	@Override
	public void loadFields(VehiculosRetiradosForm vehiculosRetiradosForm)
	{
		if (vehiculosRetiradosForm.getNombreField() != null){
		vehiculosRetiradosForm.getVehiculosRetiradosBean().setNombre(vehiculosRetiradosForm.getNombreField());
		}
		if (vehiculosRetiradosForm.getPaternoField() != null){
		vehiculosRetiradosForm.getVehiculosRetiradosBean().setPaterno(vehiculosRetiradosForm.getPaternoField());
		}
		if (vehiculosRetiradosForm.getMaternoField() != null){
		vehiculosRetiradosForm.getVehiculosRetiradosBean().setMaterno(vehiculosRetiradosForm.getMaternoField());
		}
		if (vehiculosRetiradosForm.getContratoField() != null){
		vehiculosRetiradosForm.getVehiculosRetiradosBean().setContrato(vehiculosRetiradosForm.getContratoField());
		}
	}
	/*
	//setear bean para dar forma al filter
	@Override
	public void cargarBean(VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException
	{
		vehiculosRetiradosForm.getConsulDetalleBean().setIdProsOperAnterior(vehiculosRetiradosForm.getIdProsOperAnterior());
		vehiculosRetiradosForm.getConsulDetalleBean().setIdOper(vehiculosRetiradosForm.getIdOper());
	}*/
	//setear campos del pojo a la forma
	@Override
	public void cargaDato(Long idOper, VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException 
	{
		SeguimientosVehiculo seguimientosVehiculo = (SeguimientosVehiculo) findById(idOper, SeguimientosVehiculo.class);
		if (StringUtils.isNotEmpty(seguimientosVehiculo.getMontoVenta()+"")){
			 vehiculosRetiradosForm.setTxtMontoVenta(seguimientosVehiculo.getMontoVenta());
		 }
		 if (StringUtils.isNotEmpty(seguimientosVehiculo.getIdProsOper()+"")){
			 vehiculosRetiradosForm.setTxtIdProsOper(seguimientosVehiculo.getIdProsOper());
			 vehiculosRetiradosForm.setIdProsOper(seguimientosVehiculo.getOperaciones().getProspectoOperaciones().getIdProsOper() + "");
		 }
		 if (seguimientosVehiculo.getIdStatusDefinitivo() == null){
			 seguimientosVehiculo.setIdStatusDefinitivo(10l);
		 }
		 if (seguimientosVehiculo.getIdStatusDefinitivo() != null){
			 if(seguimientosVehiculo.getIdStatusDefinitivo() == 3){
				 seguimientosVehiculo.setIdStatusDefinitivo(3l); 
			 }
			 if(seguimientosVehiculo.getIdStatusDefinitivo() == 4){
				 seguimientosVehiculo.setIdStatusDefinitivo(4l); 
			 }
			 vehiculosRetiradosForm.setCboRetirados2(seguimientosVehiculo.getIdStatusDefinitivo());
		 }	
		 if (seguimientosVehiculo.getIdStatusRetirado() == null){
			 seguimientosVehiculo.setIdStatusRetirado(10l);
		 }
		 if (seguimientosVehiculo.getIdStatusRetirado() != null){
			 if(seguimientosVehiculo.getIdStatusRetirado() == 1){
				 seguimientosVehiculo.setIdStatusRetirado(1l);
			 }
			 if(seguimientosVehiculo.getIdStatusRetirado() == 2){
				 seguimientosVehiculo.setIdStatusRetirado(2l);
			 }
			 vehiculosRetiradosForm.setCboRetirados(seguimientosVehiculo.getIdStatusRetirado());
		 }
	}
	
	@Override
	public void deleteGara(Long idOper) throws FinanMadridException {
		SeguimientosVehiculo seguimientos = (SeguimientosVehiculo) findById(idOper, SeguimientosVehiculo.class);
		seguimientos.setIdStatusRetirado(null);
		guardar(seguimientos);
			
	}
	
	/*
	//para usar los metodos del detalle se tiene que ejecutar el metodo 'mkBeanInicio'
	@Override
	public void cargarDetalle(VehiculosRetiradosForm vehiculosRetiradosForm) throws FinanMadridException 
	{		
		ProspectoOperaciones prospecto = (ProspectoOperaciones) findById(vehiculosRetiradosForm.getIdProsOperAnterior(), ProspectoOperaciones.class);
		Operaciones operaciones = (Operaciones) findById(vehiculosRetiradosForm.getIdOper(), Operaciones.class); 
		
	 	detalleManejador.mkBeanInicio(vehiculosRetiradosForm);
			
    	detalleOperacionesManejador.datosTitular(prospecto, operaciones, vehiculosRetiradosForm.getDetail(),vehiculosRetiradosForm.getOpera());
		datosTitularFill(vehiculosRetiradosForm.getDetail(), vehiculosRetiradosForm);
		
		detalleOperacionesManejador.datosVehiculo(vehiculosRetiradosForm.getDetail(),
			vehiculosRetiradosForm.getOpera(),vehiculosRetiradosForm.getOpera().getSol(),operaciones,prospecto);
		datosVehiculoFill(vehiculosRetiradosForm.getDetail(), vehiculosRetiradosForm);
		
		detalleOperacionesManejador.seguroAuto(vehiculosRetiradosForm.getDetail(),vehiculosRetiradosForm.getOpera(),operaciones,prospecto);
		seguroAutoFill(vehiculosRetiradosForm.getDetail(), vehiculosRetiradosForm);
		
		detalleOperacionesManejador.plazos(vehiculosRetiradosForm.getDetail(),vehiculosRetiradosForm.getOpera());
		plazosFill(vehiculosRetiradosForm.getDetail(), vehiculosRetiradosForm);
		
		detalleOperacionesManejador.insolutos(vehiculosRetiradosForm.getDetail(),vehiculosRetiradosForm.getOpera(),operaciones,prospecto);
		insolutosFill(vehiculosRetiradosForm.getDetail(), vehiculosRetiradosForm);
		
		detalleOperacionesManejador.impagados(vehiculosRetiradosForm.getDetail(),vehiculosRetiradosForm.getOpera(),operaciones,prospecto);
		impagadosFill(vehiculosRetiradosForm,vehiculosRetiradosForm.getDetail());
		
	}
		* /
	public void datosTitularFill(ConsultaDetalleBean bean, VehiculosRetiradosForm forma)throws FinanMadridException 
	{
		if(forma.getOpera() == null)
			return;
		forma.setTp(forma.getOpera().getTPerson() == "S" ? 1L : 2L);
		forma.setTxtProveedor(forma.getOpera().getAgencia());
		forma.setTxtNombre(forma.getOpera().getTitular());
		forma.setTxtPrescriptor(forma.getOpera().getNamePres());
		forma.setFactura(forma.getOpera() == null || forma.getOpera().getSol() == null || forma.getOpera().getSol().getOperBean() == null ? 
			"" : 
				forma.getOpera().getSol().getOperBean().getFacturado());
	    if(forma.getOpera().getOperDB() != null )
		{
			forma.setTxtContrato(forma.getOpera().getOperDB().getNumeroContrato());
			forma.setTxtFechaAct(Fechas.strFormateaFechaC(forma.getOpera().getOperDB().getFechaActivacion()));
			forma.setTxtRFC(forma.getOpera().getOperDB().getProspectoOperaciones().getRfc());
			forma.setTxtStatus(forma.getOpera().getOperDB().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
			if(forma.getOpera().getOperDB().getReferenciaUnica() != null)
				forma.setTxtReferencia(forma.getOpera().getOperDB().getReferenciaUnica());
		}
	    forma.setTxtTel1("");
	    
	    int cuentaTels=0;
	    for(Telefonos tel : bean.getTels())
		{
			++cuentaTels;
			forma.setTxtTel1(forma.getTxtTel1() + TelDeco.getTelAllData(tel) );
			if(cuentaTels < bean.getTels().size())
				forma.setTxtTel1(forma.getTxtTel1() + ",   " );
			
		}
	    for(Domicilios dom : bean.getDoms())
		{
	    	forma.setTxtDireccion(DomDeco.getDomAll(dom));
			forma.setIdDomicilio(dom.getIdDomicilio() + "");
			forma.setCalle(dom.getCalle());
			forma.setExterior(dom.getNumeroExt());
			forma.setInterio(dom.getNumeroInt());
			forma.setCp(dom.getCp());
			break;
		}
	
	    if(forma.getOpera().getSol().getOperBean().getCot().getCot().getCondicionesTarifa() != null)
	    forma.setTxtFechaF(Fechas.strFormateaFechaC(forma.getOpera().getSol().getOperBean().getCot().getCot().getFechaInicio()));
	    
	    forma.setMail(bean.getMail());
	}
	/*
	public void datosVehiculoFill(ConsultaDetalleBean bean, VehiculosRetiradosForm forma)throws FinanMadridException
	{
		if (forma.getOpera().getSol().getOperBean().getVehi().getVehi()!= null && forma.getOpera().getSol().getOperBean().getVehi().getVehi().getCatModelos() != null)
		{
			forma.setTxtModelo(forma.getOpera().getSol().getOperBean().getVehi().getVehi().getCatModelos().getDescripcion());
			forma.setTxtMarca(forma.getOpera().getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getCatMarcas().getDescripcion());
		    forma.setTxtYear(forma.getOpera().getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getAnio() + "");				
			forma.setTxtPvehiculo(Parser.toFmtMoneda(forma.getOpera().getSol().getOperBean().getCot().getCot().getValorVehiculo()));
		}
		forma.setTxtProveedor(forma.getOpera().getAgencia());
		
	}
 */
	public FilterService getFilterService() {
		return filterService;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public CatalogosService getCatalogosManejador() {
		return catalogosManejador;
	}
	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

}
