package finanmadrid.dominio.consultas;

import hildebrando.framework.util.Fechas;

import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.consulta.ConsultaCobrosForm;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwResumenCobrosExtDAO;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.CobrosAmortizacionId;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwResumenCobros;

public class ConsultaCobrosManejador extends Manejador 
{
	private transient final OperacionesExtDAO operDAO = new OperacionesExtDAO();
	private transient final VwClientesProspectoExtDAO clientesDAO = new VwClientesProspectoExtDAO();

	public ConsultaCobrosManejador() 
	{
		super();
	}

	public void cargaDatos(Object obj)
	{
		ConsultaCobrosForm forma = (ConsultaCobrosForm) obj;
		cargarCombo(forma);
		Long idProsOper = Parser.mkLong(forma.getIdPrOper());
		if(idProsOper == null)
			return;
		Operaciones oper = operDAO.findByIdProsOper(idProsOper); 
		if (oper != null)
		{
			forma.setTxtContrato(oper.getNumeroContrato());
		}
		VwClientesProspecto nombre = clientesDAO.findById(idProsOper);
			forma.setTxtNombre(nombre.getNombre());
			forma.setTxtMaterno(nombre.getMaterno());
			forma.setTxtPaterno(nombre.getPaterno());
		forma.setLstRecibos(doConsultaCompleta(forma));
		
		
	}

	public void cargarCombo(Object obj) {
		ConsultaCobrosForm forma = (ConsultaCobrosForm) obj;
		CatalogosManejador catalogos = new CatalogosManejador();
		forma.setLstBancos((catalogos.lstBancosbyPropertyNotIn("idBanco",catalogos.obtenIdsBancos())));
	}

	public void doSearch(Object obj) {
		ConsultaCobrosForm form = (ConsultaCobrosForm) obj;
		form.setLstRecibos((doConsultaCompleta(form)));
	}

	private List<VwResumenCobros> doConsultaCompleta(ConsultaCobrosForm obj) 
	{
		VwResumenCobrosExtDAO rcdao = new VwResumenCobrosExtDAO();
		VwResumenCobros pojo = new VwResumenCobros();
		pojo.setOperaciones(new Operaciones());
		if (Parser.isCad(obj.getTxtContrato()))
		{
			pojo.getOperaciones().setNumeroContrato(obj.getTxtContrato());
		}

		Date fechaInicio = null;
		Date fechaFin = null;
		obj.setMsg("");

		if (Parser.isCad(obj.getTxtFechaFin()) && Parser.isCad(obj.getTxtFechaInicio()))
		{
			if (Fechas.comparaFechasFinMayor(obj.getTxtFechaInicio(), obj.getTxtFechaFin())) {
				fechaInicio = Parser.mkDate(obj.getTxtFechaInicio());
				fechaFin = Parser.mkDate(obj.getTxtFechaFin());
			} else {
				obj.setMsg("La fecha de inicio no puede ser mayor que la fecha final");
			}
		}

		pojo.setVwClientesProspecto(new VwClientesProspecto());
		if (Parser.isCad(obj.getTxtNombre()))
			pojo.getVwClientesProspecto().setNombre(obj.getTxtNombre());
		

		if (Parser.isCad(obj.getTxtPaterno()))
			pojo.getVwClientesProspecto().setPaterno(obj.getTxtPaterno());
		
		if (Parser.isCad(obj.getTxtMaterno()))
			pojo.getVwClientesProspecto().setMaterno(obj.getTxtMaterno());
		
		//if (Parser.isCad(obj.getTxtImporte()))pojo.setImporte(new Double(obj.getTxtImporte()));
		pojo.setId(new CobrosAmortizacionId());
		pojo.getId().setDetCobros(new DetCobros());
		pojo.getId().getDetCobros().setCobros(new Cobros());
		pojo.getId().getDetCobros().getCobros().setCatBancos(new CatBancos());
		pojo.getId().getDetCobros().getCobros().getCatBancos().setIdBanco(Parser.mkLong(obj.getCboBanco()));
		
		return rcdao.consulta(pojo, fechaInicio, fechaFin);		
	}
}