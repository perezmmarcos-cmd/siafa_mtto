package finanmadrid.dominio.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.forms.apertura.cotizador.SimuladorForm;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatModelosId;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTCatCostoAintegral;
import finanmadrid.persistencia.pojo.FmatfTCatCostoCeroDeducible;
import finanmadrid.persistencia.pojo.FmatfTRelCostosAccesorios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVarianteId;

//@SuppressWarnings("unchecked")
public class SimuladorManejador extends CotizadorManejador implements SimuladorService {
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.SimuladorService#setSimula(finanmadrid.bo.VO.ValueObject)
	 */
	public void setSimula(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			cpFrmToBean(bean);
			if (bean.getCotiza().getTarifa() == null)
				return;
			try {
				
				mkObtienePlazos(bean);
				if (!verPlazo(bean.getCotiza())) {
					catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaPlazo",bean.getCotiza().getPlazo().toString());
					iniCotiza(object);
					return;
				}
				if (!enableCal(bean.getCotiza()))
					return;
				getCalAcc(bean.getCotiza());
				mkFinan(bean.getCotiza());
				cotInsura(bean);
				mkComAper(bean.getCotiza());
				mkPagIni(bean.getCotiza());
				mkFinan(bean.getCotiza());
				mkMens(bean);
				chgVaria(object);
				//ARREGLAR_PARAMETRO
//				CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
//				Double comisionTotalParcial = 0.0;
//				for (FmatfTBitComisionInteres element : catTarifasExtDAO.findByIdBitacoraComision(bean.geti)) {
//					comisionTotalParcial = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
//				}

				mkAmortiza(bean.getCotiza(),0,0.0,0.0);
			} catch (CotizadorException e) {
				catalogaSiafaErrorParam(e, "error.general");
			}	
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
		
	}

	private String getInsLife(ValueObject object) {
		SimuladorForm bean = (SimuladorForm) object;
		if (Parser.isCad(bean.getTxtFechaNacimiento()))
			return montoInsLife(Parser.getAge(Parser.mkDate(bean.getTxtFechaNacimiento())), object);
		return "0";
	}

	private void cotInsura(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		for (int i = 0; i < bean.getListAccFinan().size(); i++) {
			AccesorioFinanciableBean acc = (AccesorioFinanciableBean) bean.getListAccFinan().get(i);
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 2) {
				// include code wsdl insurance life
				if (TipoPersona.FISICA.getId().equals(bean.getTipoPersona())) {
					acc.setMonto(getInsLife(bean)); // seguro vida
					bean.getListAccFinan().set(i, acc);
				}
				continue;
			}
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 3) {
				// include code wsdl insurance car
				acc.setMonto(getInsCar((SimuladorForm) bean)); // seguro auto
				bean.getListAccFinan().set(i, acc);
				continue;
			}
		}
	}

	private String getInsCar(SimuladorForm bean) // CotizadorBean bean,
													// ValueObject object)
	{
		Vehiculos vehiculos = new Vehiculos();

		vehiculos.setUsado("N");
		if (bean.getRadUsado() != null && bean.getRadUsado().equals("S")) {
			vehiculos.setUsado("S");
			vehiculos.setFechaFactura(Parser.mkDate(bean.getTxtFechFactura()));
		}

		vehiculos.setCatCiudades(new CatCiudades());
		vehiculos.getCatCiudades().setCveCiudad(bean.getCboCiudad());
		vehiculos.setCatEstados(new CatEstados());
		vehiculos.getCatEstados().setCveEstado(bean.getCboEstado());

		// FIXME: CatTiposRamo ramo =
		// ramoDAO.findById(Parser.mkLong(bean.getCboRamo()));
		CatTiposRamo ramo = (CatTiposRamo) findById(bean.getCboRamo(), CatTiposRamo.class);
//		CatUsoVehiculo uso = (CatUsoVehiculo) findById(401L,CatUsoVehiculo.class);

		CatMarcas mar = (CatMarcas) findById(bean.getCboMarca(),CatMarcas.class);

		CatModelosId modId = new CatModelosId();
		modId.setCatMarcas(mar);
		modId.setCveModelo(bean.getCboModelo());
		modId.setCatTiposRamo(ramo);
		modId.setAnio(bean.getCboAnio());
		CatModelos mod = (CatModelos) findById(modId, CatModelos.class);

		vehiculos.setCatTipoVehiculo((CatTipoVehiculo) findById(bean.getCboTipoVehiculo(),CatTipoVehiculo.class));
//		vehiculos.setCatUsoVehiculo(uso);
		vehiculos.setCatModelos(mod);

		bean.getCotiza().setVehi(new VehiculosExt(vehiculos));
		return montoInsCar(bean, bean.getIsTipoSeguro(),new Long(bean.getMeses()));
	}

	private void chgVaria(ValueObject object) {
		SimuladorForm bean = (SimuladorForm) object;
		RelTarifaVariante rel = new RelTarifaVariante();
		rel.setId(new RelTarifaVarianteId());
		rel.getId().setCveTarifa(new Long(bean.getTarifas()));
		List<RelTarifaVariante> catVar = relTVDAO.findByIdTar(rel);
		for (int i = 0; i < catVar.size(); i++) {
			RelTarifaVariante var = catVar.get(i);
			if (var != null && var.getId() != null && var.getId().getCatVariantes() != null && var.getId().getCatVariantes().getIdVariante() != null) {
				if (var.getId().getCatVariantes().getIdVariante() == 2)
					iniExtra(object);

				if (var.getId().getCatVariantes().getIdVariante() == 1)
					iniConfia(object);
			}
		}
	}

	public void setLstProvsAuto(CotizadorForm bean) {
		bean.setListaProveedor(new ArrayList<ClaveDescripcion>());
		bean.setListaDesProveedor(new ArrayList<ClaveDescripcion>());
		if (bean == null)
			return;
		CatAccesoriosFinanciados caf = (CatAccesoriosFinanciados) findById(1L, CatAccesoriosFinanciados.class);
		if (caf == null)
			return;
		bean.setListaProveedor(mkProvRfcAcc(caf));
		bean.setListaDesProveedor(mkProvAcc(caf));
	}
	
	public void llenaEstadoCiudad(SimuladorForm simuladorForm)  throws FinanMadridException {
		try {
			if (simuladorForm.getHdusado() == null || simuladorForm.getHdusado().equals("")) {

				List<AccesorioBean> accs = findAccs(new Prospecto(Parser.mkLong(simuladorForm.getIdProsOper()), null, null, null, TipoAccesorio.DOMICILIO.getIdLong(), Rol.TITULAR.getIdLong(), SiafaConstantes.ACTIVO));				
				for (AccesorioBean acc : accs) {
					if (acc.getVo() instanceof Domicilios) {
						if (((Domicilios) acc.getVo()).getCatEstados() != null) {
							simuladorForm.setCboEstado(((Domicilios) acc.getVo()).getCatEstados().getCveEstado());
						}
						if (((Domicilios) acc.getVo()).getCatCiudades() != null) {
							simuladorForm.setCboCiudad(((Domicilios) acc.getVo()).getCatCiudades().getCveCiudad());
						}
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
	}
	private String consultaMontosGarantiaEst()throws FinanMadridException
			, Exception {
		try {
			String monto="0.0";
			CatParametros valorEstetica = (CatParametros)findUniqueByProperty("descripcion", "MONTO_GARANTIA_ESTETICA", CatParametros.class);
			if(valorEstetica!=null){
				return valorEstetica.getValor();
			}else{
				return monto;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public FmatfTCatCostoAintegral buscaAsistIntegral (Long plazo)throws FinanMadridException {
		FmatfTCatCostoAintegral  costoAsistencia = new FmatfTCatCostoAintegral();
		
		return (FmatfTCatCostoAintegral) findById(plazo, FmatfTCatCostoAintegral.class);
	}
	private String buscarMontoPlusKey()throws FinanMadridException {
		CatParametros valorPlusKey = (CatParametros) findUniqueByProperty("descripcion", "MONTO_PLUS_KEY", CatParametros.class);
		if(valorPlusKey!=null){
			return valorPlusKey.getValor();
		}else{
			return "0.0";
		}
	}
	public FmatfTCatCostoCeroDeducible consultaMontosCeroDeducible(Long plazo, Long tipoAuto)
			throws Exception {
		try {
			FmatfTCatCostoCeroDeducible resultado= null;
			String cond ="idPlazo="+plazo +"and tipoAuto="+tipoAuto + "and fechaFinVig is null";
			List<FmatfTCatCostoCeroDeducible>  list = (List<FmatfTCatCostoCeroDeducible> )findByWhere(cond, FmatfTCatCostoCeroDeducible.class);
			for(FmatfTCatCostoCeroDeducible element:list){
				resultado= element;	
				break;
			}

				
			return resultado;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	
	public String buscarCostoAccesorioXId(int idAccesorio)throws FinanMadridException,Exception {
		
		String costo="0.0";
		
		switch (idAccesorio) {
		case 10:
			costo= consultaMontosGarantiaEst();
			break;
		case 11://plus key
			costo= buscarMontoPlusKey();
			break;
		case 2:
		case 13:
		case 14:
		case 15:
			costo=buscarCostoAccesorio( idAccesorio);
			break;

		default:
			costo="0.0";
			break;
		}
		return costo;
	}
	
	private String buscarCostoAccesorio(int idAccesorio)throws FinanMadridException {
		
		String cond ="id.idOpcionAccesorio="+idAccesorio+" and fechaFinVig is null and plazo is not null ";
		
		String valor="";
		List<FmatfTRelCostosAccesorios>  list = (List<FmatfTRelCostosAccesorios> )findByWhere(cond, FmatfTRelCostosAccesorios.class);
		for(FmatfTRelCostosAccesorios element:list){
			valor=element.getCostoTotal().toString();
			break;
		}
		if(!valor.isEmpty()){
			return valor;
		}else{
			return "0.0";
		}
	}private String buscarCostoAccesorio(int idAccesorio, Long plazo)throws FinanMadridException {
		
		String cond ="id.idOpcionAccesorio="+idAccesorio+" and fechaFinVig is null";
		if(plazo !=null) {
			cond = cond + " and plazo is null";;
		}
		String valor="";
		List<FmatfTRelCostosAccesorios>  list = (List<FmatfTRelCostosAccesorios> )findByWhere(cond, FmatfTRelCostosAccesorios.class);
		for(FmatfTRelCostosAccesorios element:list){
			valor=element.getCostoTotal().toString();
			break;
		}
		if(!valor.isEmpty()){
			return valor;
		}else{
			return "0.0";
		}
	}
	public String  consultarMontoSeguroVida() throws Exception {
		try {
			String monto= buscarCostoAccesorio(2);
			
			if(monto!=null && !"".equals(monto))
				return monto;
			else 
				return "0.0";
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	public String  consultarMontoSeguroVidaExcepcion() throws Exception {
		try {
			String monto= buscarCostoAccesorio(2, new Long(12));;
			
			if(monto!=null && !"".equals(monto))
				return monto;
			else 
				return "0.0";
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	
	public String[] mkRange(Long modelo, Long tarifas, String usado )throws FinanMadridException {
		return super.mkRange(modelo , tarifas, usado);
	}
	public String buscarHabilita()throws FinanMadridException {
		CatParametros valorHabilita= (CatParametros) findUniqueByProperty("descripcion", "HABILITA_COTIZADOR", CatParametros.class);
		if(valorHabilita!=null){
			return valorHabilita.getValor();
		}else{
			return "NO";
		}
	}
	public int buscarTipoSegVidaXEdad(Long idProsOper)throws FinanMadridException {
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, " idPersona = ? ",vwClientesProspecto.getIdPersona());
		if(fisicas!=null) {
			Long edad = Parser.getMeses(fisicas.getFechaNacimiento());
			Long edadAnios = Parser.getAge(fisicas.getFechaNacimiento());
//			Long puntosEdad = SiafaConstantes.CERO_LONG;
			String condicion= "edadMin <= "+ edadAnios +" and edadMaxCot > "+ edadAnios;
			
			Long plazoMax=(Long) getMax(FmatFtCatSegVidaEdad.class,"plazoMax",condicion);
			
			if(plazoMax!=0) {
				return (plazoMax.intValue());
			}else {
				condicion= "edadMin > "+ edadAnios ;
				List<FmatFtCatSegVidaEdad> regs  =(List<FmatFtCatSegVidaEdad>) findByWhere(condicion, FmatFtCatSegVidaEdad.class);
				
				//es menor al rango de años del tabulador 
				if(regs.size()>0) {
					return 0;	
				}else {
					return 99;
				}
			}
		}else {
			return 99;
		}
	}
	public int buscarTipoSegVidaXEdad(Integer edad)throws FinanMadridException {
		String condicion= "edadMin <= "+ edad +" and edadMaxCot > "+ edad;
		
		Long plazoMax=(Long) getMax(FmatFtCatSegVidaEdad.class,"plazoMax",condicion);
		
		if(plazoMax!=0) {
			return (plazoMax.intValue());
		}else {
			condicion= "edadMin > "+ edad ;
			List<FmatFtCatSegVidaEdad> regs  =(List<FmatFtCatSegVidaEdad>) findByWhere(condicion, FmatFtCatSegVidaEdad.class);
			
			//es menor al rango de años del tabulador 
			if(regs.size()>0) {
				return 0;	
			}else {
				return 99;
			}
		}
//	}else {
//		return 99;
//	}
}
}
