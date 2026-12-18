package finanmadrid.test.autorizaciones;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService;
import finanmadrid.persistencia.servicios.FilterService;


@SuppressWarnings("unchecked")
public class ScoringTest extends AbstractDependencyInjectionSpringContextTests{

	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private ScoringService scoringManejador = (ScoringService) getApplicationContext().getBean("scoringManejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
		
//	@Test
//	public void testConsulta() throws FinanMadridException {
//		List<ScoringBuro> scoringList = (List<ScoringBuro>) filterService.findBySqlFilter(new ScoringBuroSqlFilter(37494l, "0", "0","RACG710502H77"));
//		scoringList.size();
//		filterService.findBySqlFilter(new ScoringBuroSqlFilter());
//	}

//	@Test
//	public void testScoringConsumo() throws Exception{
//		String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Entrada NumeroContrato=\"000000001\"><PoliticaNoRevolving><FronteraAprobacion>14.0</FronteraAprobacion><FronteraDenegacion>19.0</FronteraDenegacion><AprobacionRatioCobertura>1.1</AprobacionRatioCobertura><DenegacionRatioCobertura>1.0</DenegacionRatioCobertura></PoliticaNoRevolving><Perfiles><Perfil ID=\"1\" IDName=\"44668\"><TipoTitular>T</TipoTitular><RelacionTitular>4</RelacionTitular><Nacionalidad>1</Nacionalidad><Sexo>2</Sexo><Edad>34</Edad><EstadoCivil>2</EstadoCivil><ComponentesUnidadFamiliar>1</ComponentesUnidadFamiliar><SituacionViviendaHabitual>1</SituacionViviendaHabitual><AntiguedadResidencia>20</AntiguedadResidencia><CodigoPostal>72460</CodigoPostal><SituacionLaboral>1</SituacionLaboral><AntiguedadEmpleo>99</AntiguedadEmpleo><Profesion>J</Profesion><ActividadEconomica>2D</ActividadEconomica><IngresosFijos>0</IngresosFijos><IngresosFijosConyuge>0</IngresosFijosConyuge><IngresosVariables>12000</IngresosVariables><IngresosNoJustificables>0</IngresosNoJustificables><GastosFijos>0</GastosFijos><GastosAlquiler>0</GastosAlquiler><ExperienciaOperacionesAnteriores>4</ExperienciaOperacionesAnteriores><DictamenBuroCredito>0</DictamenBuroCredito></Perfil></Perfiles><Propuesta Tipo=\"2\"><Autos><Procedencia>01</Procedencia><Destino>11</Destino><EstadoDestinoPrestamo>0</EstadoDestinoPrestamo><AntiguedadVehiculoFinPlazo>3</AntiguedadVehiculoFinPlazo><ImporteBienFinanciar>230000</ImporteBienFinanciar><ImportePrestamo>239835</ImportePrestamo><Plazo>48</Plazo><Cuota>6813</Cuota><TipoInteres>13.9</TipoInteres><TipoPrescriptor>B</TipoPrescriptor><DictamenBuroCredito>0</DictamenBuroCredito></Autos></Propuesta></Entrada>";
//		Scoring score = new  Scoring(xml);
//		xml = score.scoreXml();
//	}
	
//	@Test
//	public void testValorDatoBuro() {
//		
//			List<ProspectoOperaciones> solicitudesList = (List<ProspectoOperaciones>) siafaManejador.findByProperty("catStatusOperacion.cveStatus", 27L,ProspectoOperaciones.class);
//			for (ProspectoOperaciones solicitud : solicitudesList) {
//				try {
//					scoringManejador.ejecutarExtraccionScoringBuro(solicitud.getIdProsOper());;
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}	
//	}
	
	@Test
	public void testScoring() {
			Long[] solicitudesArray = {79913L,79842L,79714L,79619L,79578L,79573L,79516L,79448L,79445L,79434L,79389L,79368L,79281L,79266L,79175L,78976L,78834L,78796L,78769L,78759L,78705L,78555L
					,78546L,78518L,78488L,78279L,78228L,78228L,78161L,78058L,78051L,78044L,78038L,78031L,77805L,77767L,77733L,77626L,77598L,77595L,77559L,77522L,77512L,77469L
					,77428L,77273L,77219L,77203L,77167L,77049L,77013L,77000L,76942L,76905L,76801L,76690L,76646L,76546L,76499L,76400L,76338L,76279L,76257L,76208L,76181L,76140L
					,76051L,75859L,75852L,75759L,75673L,75576L,75496L,75434L,75301L,75301L,75231L,75110L,75105L,74982L,74899L,74889L,74822L};
			
//			Long[] solicitudesArray = {74899L};

			for (Long idProsOper : solicitudesArray) {
				try {
					scoringManejador.calificarScoring(idProsOper);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}	
		
	}
	
	
	
	
	@Override
	protected String[] getConfigLocations()
	{
		return new String[] { "applicationContext-business-test.xml","/applicationContext-business.xml","/applicationContext-db.xml","applicationContext-logger.xml" };
	}
}
