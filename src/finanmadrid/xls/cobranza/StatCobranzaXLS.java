package finanmadrid.xls.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.HashMap;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.cobranza.CobranzaRptManejador.DatosRpt;
import finanmadrid.dominio.cobranza.CobranzaRptService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.xls.comun.ComunItems;

public class StatCobranzaXLS extends SiafaBaseAction
{
	private static final long serialVersionUID = 1L;
	private CobranzaRptService cobranzaRptManejador;// = new CarteraManejador();

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		try 
		{
			Logger.log(Logger.INFO, getClass().getName() + " generaRelacion");
			response.setContentType("application/vnd.ms-excel");
			response.setHeader("Content-Disposition", "attachment; filename=EstadisticaCobranza.xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			ServletOutputStream soStream = response.getOutputStream();
			HashMap<String, Long>sheetMap= new HashMap<String, Long>();
			for(Cartera carte : cobranzaRptManejador.getCartesData(DatosRpt.SHORT_ALL)) //for(Cartera carte : cartes)
			{
				int iRow = 1;
				HSSFSheet sheet = null;
				if(sheetMap.containsKey(carte.getDescripcion()))
				{
					sheet = wb.getSheet(carte.getDescripcion());
					iRow = sheetMap.get(carte.getDescripcion()).intValue();
				}else{
					sheet = wb.createSheet(carte.getDescripcion());
					ComunItems.mkRowTitles(
						sheet, 
						wb, 
						cobranzaRptManejador.getTitlesCobra(carte.getIdCartera() == null ? DatosRpt.SHORT_ALL : DatosRpt.SHORT), 
						0);
				}
			//	iRow = cobranzaRptManejador.mkRptCobranzaStat(iRow, form.getUser(), carte, wb, sheet);
				sheetMap.put(carte.getDescripcion(), new Long(iRow));
			}
			wb.write(soStream);
			soStream.close();
			form.setForward(null);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacion " + e.getMessage());
			e.printStackTrace();
			form.setForward("PRNTERROR");
		}
	
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public CobranzaRptService getCobranzaRptManejador() {
		return cobranzaRptManejador;
	}

	public void setCobranzaRptManejador(CobranzaRptService cobranzaRptManejador) {
		this.cobranzaRptManejador = cobranzaRptManejador;
	}
}