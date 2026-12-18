package finanmadrid.test.cat;

import java.util.List;

import org.hibernate.criterion.Order;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CatMensualTest extends AbstractDependencyInjectionSpringContextTests {

	private Cat2015Service cat2015Manejador = (Cat2015Service) getApplicationContext().getBean("catsManejador");
//	private CalculoCatService calculoCatManejador = (CalculoCatService) getApplicationContext().getBean("calculoManejador");
	
//	private CalculoCatService calculoManejador = (CalculoCatService) getApplicationContext().getBean("calculoManejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	
//	@Test
//	public void testFinanciadoMultianual() throws FinanMadridException {
//		Long idOper = 22957L;  
//		Double cat = cat2015Manejador.mkCatOp(idOper);
//		System.out.println("CAT Mensual: "+cat);
//	}
	
//	@Test
//	public void testFinanciadoAnual() throws FinanMadridException {
//		Long[] idOperArray = {24695l,24702l,24706l,24712l,24715l,24718l,24720l,24721l,24722l,24723l,24730l,24736l,24738l,24739l,24740l,24742l,24744l,24745l,24747l,24748l,
//				24749l,24757l,24735l,24733l,24746l,24754l,24761l,24724l,24726l,24741l,24753l,24758l,24759l,24762l,24763l,24766l,24767l,24768l,24773l,24752l,
//				24755l,24756l,24764l,24769l,24771l,24774l,24776l,24778l,24787l,24691l,24751l,24772l,24788l,24789l,24792l,24795l,24797l,24765l,24777l,24779l,
//				24784l,24785l,24791l,24793l,24800l,24805l,24810l,24818l,24750l,24799l,24807l,24813l,24816l,24794l,24743l,24781l,24802l,24814l,24820l,24821l,
//				24825l,24826l,24819l};
//		
//		for (Long idOper : idOperArray) {
//			
//			Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
//			VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findById(operacion.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
//			
//			Double cat = cat2015Manejador.mkCatOp(idOper);
//			
//			Long idTipoPoliza = null;
//			if (operacion.getProspectoOperaciones() != null && operacion.getProspectoOperaciones().getFmatfTCatTipoPoliza() != null) {
//				idTipoPoliza = operacion.getProspectoOperaciones().getFmatfTCatTipoPoliza().getIdPoliza();
//			}
//			Double cat2 = cat2015Manejador.mkCatOp(idTipoPoliza,vehiculoCotizacion.getCotizaciones().getIdCotizacion(),operacion.getFechaFirma());
//			System.out.println(idOper+"\t"+DateUtil.formatDate(operacion.getFechaFirma(), "yyyy-MM-dd")+":\t"+cat +"\t-\t"+ cat2);	
//		}
//	}
	
	
	@Test
	public void testCATGenericoCotizaciones()  {
//			Long[] idOperArray = {22960l,22950l,22930l,22958l,22976l,22967l,22970l,22972l,22944l,22971l,22991l,22981l,22975l,23005l,22986l,22984l,23000l,23009l,23006l,23007l,23010l,23016l,23003l,22998l,23028l,23045l,
//					23053l,23019l,23048l,23037l,23056l,23060l,23084l,23068l,23061l,23097l,23104l,23094l,23086l,23105l,22999l,23115l,23121l,23160l,23130l,23155l,23152l,23168l,23143l,23173l,23183l,23191l,
//					23187l,23181l,23215l,23223l,23227l,23213l,23254l,23195l,23222l,23224l,23260l,23255l,23288l,23296l,23287l,23298l,23314l,23313l,23347l,23324l,23344l,23355l,23350l,23389l,23411l,23391l,
//					23405l,23434l,23445l,23451l,23456l,23461l,23471l,23495l,23506l,23523l,23520l,23535l,23511l,23540l,23525l,23547l,23553l,23551l,23533l,23554l,23567l,23563l,23581l,23591l,23585l,23586l,
//					23595l,23576l,23630l,23617l,23625l,23620l,23638l,23665l,23686l,23680l,23675l,23673l,23676l,23704l,23703l,23709l,23713l,23710l,23711l,23757l,23748l,23752l,23777l,23783l,23790l,23802l,
//					23826l,23804l,23824l,23819l,23831l,23789l,23808l,23833l,23856l,23860l,23862l,23813l,23763l,23872l,23878l,23876l,23902l,23889l,23914l,23921l,23890l,23932l,23936l,23937l,23925l,23940l,
//					23913l,23906l,23951l,23958l,23970l,23962l,23968l,23965l,23961l,23976l,23984l,23982l,24044l,24037l,24035l,24054l,24052l,24036l,24064l,24086l,24082l,24093l,24096l,24123l,24114l,24144l,
//					24127l,24139l,24153l,24154l,24152l,24166l,24161l,24158l,24177l,24178l,24160l,24185l,24188l,24193l,24192l,24156l,24217l,24231l,24209l,24248l,24246l,24233l,24269l,24254l,24264l,24259l,
//					24247l,24262l,24250l,24227l,24270l,24260l,24279l,24280l,24251l,24304l,24288l,24292l,24320l,24316l,24313l,24327l,24343l,24296l,24319l,24333l,24326l,24346l,24359l,24352l,24322l,24371l,
//					24325l,24347l,24394l,24400l,24391l,24399l,24393l,24409l,24420l,24429l,24401l,24383l,24457l,24447l,24443l,24465l,24486l,24472l,24508l,24506l,24493l,24502l,24498l,24485l,24501l,24500l,
//					24459l,24460l,24488l,24503l,24478l,24518l,24430l,24509l,24497l,24516l,24439l,24517l,24538l,24531l,24537l,24551l,24556l,24552l,24563l,24567l,24547l,24557l,24587l,24593l,24588l,24599l,
//					24603l,24615l,24620l,24616l,24622l,24621l,24634l,24632l,24627l,24628l,24633l,24654l,24664l,24663l,24670l,24660l,24656l,24676l,24651l,24693l,24658l,24686l,24683l,24649l,24642l,24729l,
//					24728l,24704l,24705l,24707l,24710l,24727l,24662l,24737l,24678l,24709l,24684l,24689l,24711l};
			
//			for (Long idOper : idOperArray) {
			
			List<Operaciones> solicitudesList = (List<Operaciones>) siafaManejador.findByProperty("fmatfTCatPropietario.idPropietario", 80L , Operaciones.class, Order.asc("idOper"));
			for (Operaciones operacion : solicitudesList) {
			
			
//			List<ProspectoOperaciones> solicitudesList = (List<ProspectoOperaciones>) siafaManejador.findByProperty("catStatusOperacion.cveStatus", 7L , ProspectoOperaciones.class, Order.desc("idProsOper"));
//			for (ProspectoOperaciones solicitud : solicitudesList) {
				try {
					
					Long idProsOper = operacion.getProspectoOperaciones().getIdProsOper();
//					Long idProsOper = 101231L;
					ProspectoOperaciones solucitud = (ProspectoOperaciones) siafaManejador.findUniqueByProperty("idProsOper", idProsOper, ProspectoOperaciones.class);
//					Operaciones operacion = (Operaciones) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, Operaciones.class);
//					Long idOper = operacion.getIdOper();
					VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findById(solucitud.getIdProsOper(), VwProsVehiculoCotizacion.class);
					
					
					Long idTipoPolizaAuto = null;
					if (solucitud != null && solucitud.getFmatfTCatTipoPoliza() != null) {
						idTipoPolizaAuto = solucitud.getFmatfTCatTipoPoliza().getIdTipoPoliza();
					}
					
					
					String tipoPoliza = "";
					Double importeSeguroVida = 0.0;
					Double importeSeguroAuto = 0.0;
					boolean seguroExterno = false;
					boolean seguroGratis = false;
					
					List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
						for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
								importeSeguroVida = element.getSeguroVida();
								importeSeguroAuto = element.getSeguroAuto();
								Double seguroExternoMonto = element.getOtrosGastos();
								if(seguroExternoMonto > 0.0){
									seguroExterno = true;
								}else{
									seguroExterno = false;
								}
								
						}
					}
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
					FmatfTCatTipoPoliza fmatfTCatTipoPoliza = (FmatfTCatTipoPoliza) siafaManejador.findUniqueByProperties(FmatfTCatTipoPoliza.class, "idTipoPoliza = ? ", prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
					tipoPoliza = fmatfTCatTipoPoliza.getDescripcion();

					if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
						seguroGratis = true;
					}else{
						seguroGratis = false;
					}
					
					boolean seguroContado = false;
					VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",idProsOper);
					List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

					if(!residenciaMovtosCotizacionList.isEmpty()){
						seguroContado = true;
					}else{
						seguroContado = false;
					}
					
//					Double cat = cat2015Manejador.mkCatOp(idTipoPolizaAuto,vehiculoCotizacion.getCotizaciones().getIdCotizacion(),operacion.getFechaFirma());
//					Double cat2 = cat2015Manejador.mkCatOpGenerico(idTipoPolizaAuto,vehiculoCotizacion.getCotizaciones().getIdCotizacion(),operacion.getFechaFirma());
					Double cat3 = cat2015Manejador.mkCatOpGenerico(vehiculoCotizacion.getCotizaciones().getIdCotizacion(),operacion.getFechaFirma(),null,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
					System.out.println(idProsOper+"\t"+"\t"+cat3);	
//					System.out.println(idProsOper+"\t"+"\t"+cat +"\t"+ cat3);	
				} catch (Exception e) {
					e.printStackTrace();
				}
		
			}
		
	}
	
	
//	public void testCATGenericoOperaciones()  {
//		try {
//			Long[] idOperArray = {26174l};
//			
//			for (Long idOper : idOperArray) {
//			
//			
////			List<ProspectoOperaciones> solicitudesList = (List<ProspectoOperaciones>) siafaManejador.findByProperty("catStatusOperacion.cveStatus", /*ConstantesContable.CARTERA_COMPLETA*/ 7L , ProspectoOperaciones.class, Order.desc("idProsOper"));
////			for (ProspectoOperaciones solicitud : solicitudesList) {
//				try {
////					
////					Long idProsOper = solicitud.getIdProsOper();
////					Operaciones operacion = (Operaciones) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, Operaciones.class);
////					Long idOper = operacion.getIdOper();
//					
//					
//							
//					RegistroTiempos registro = new RegistroTiempos("1", "CAT"); 
//					Double cat = cat2015Manejador.mkCatOp(idOper);	
////					Double cat = cat2015Manejador.mkCatOpGenerico(idOper);
//					registro.imprimir();
//					
//					registro = new RegistroTiempos("2", "CAT");
//					Double cat3 = cat2015Manejador.mkCatOpGenerico(idOper);
//					registro.imprimir();
//					
//					System.out.println(idOper+"\t"+"\t"+cat +"\t"+ cat3+"\n");	
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//		
//			}
//		} catch (Exception e) {
//			
//			e.printStackTrace();
//		}
//		
//	}
	
//	@Test
//	public void testFinanciadoAnual2() throws FinanMadridException {
//		Long idOper = 20201L;
//		
//		Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
//		VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findById(operacion.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
//		Double cat = cat2015Manejador.mkCatOp(idOper);
//		
//		Long idTipoPoliza = null;
//		if (operacion.getProspectoOperaciones() != null && operacion.getProspectoOperaciones().getFmatfTCatTipoPoliza() != null) {
//			idTipoPoliza = operacion.getProspectoOperaciones().getFmatfTCatTipoPoliza().getIdPoliza();
//		}	
//		Double cat2 = cat2015Manejador.mkCatOp(idTipoPoliza,vehiculoCotizacion.getCotizaciones().getIdCotizacion(),operacion.getFechaFirma());
//		System.out.println("CAT "+idOper+": "+cat +" - "+ cat2);	
//	}

	
//	@Test
//	public void testSolicitud() throws FinanMadridException {
//		Long idProsOper = 805261L;
//		
//		ProspectoOperaciones solicitud = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
//		VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findById(idProsOper, VwProsVehiculoCotizacion.class);
//		Long idTipoPoliza = null;
//		if (solicitud != null && solicitud.getFmatfTCatTipoPoliza() != null) {
//			idTipoPoliza = solicitud.getFmatfTCatTipoPoliza().getIdPoliza();
//		}
//		Double cat2 = cat2015Manejador.mkCatOp(idTipoPoliza,vehiculoCotizacion.getCotizaciones().getIdCotizacion(), new Date());
//		System.out.println("CAT "+idProsOper+": " + cat2);	
//	}
	
	
//	@Test
//	public void testConsultaUltimoCat() throws FinanMadridException {
//		Long idOper = 24710L;
//		Long idPeriodo = 89L;
//		Double cat = calculoCatManejador.consultarUltimoCAT(idOper, idPeriodo);
//		System.out.println("CAT "+idOper+": " + cat);	
//	}

	
	
//	@Test
//	public void testDeContadoAnual() throws FinanMadridException {
//		Long idOper = 21925L; 
//		Double cat = cat2015Manejador.mkCatOp(idOper);
//		System.out.println("CAT Mensual: "+cat);
//	}

	
//	@Test
//	public void testGuardar() throws FinanMadridException {
//		calculoManejador.guardarPromedioCat(2.0, 1.0);
//	}
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/finanmadrid/test/cat/applicationContext-business-test.xml","/applicationContext-logger.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
