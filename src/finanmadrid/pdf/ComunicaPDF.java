package finanmadrid.pdf;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfImportedPage;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.forms.BaseForm;

public class ComunicaPDF extends Action 
{
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		BaseForm baseForm = (BaseForm) form;
		baseForm.setForward(SiafaConstantes.EXITO);
		try 
		{
			List<InputStream> lmerge = getComunicas();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			Document doc = new Document();
			PdfWriter writer = PdfWriter.getInstance(doc, baos);	
			doc.open();
			merge(lmerge, writer, doc);
			doc.close();
			response.setContentType("application/pdf");
			response.setContentLength(baos.size());
			ServletOutputStream out = response.getOutputStream();
			baos.writeTo(out);
			out.flush();
			baseForm.setForward(null);
		} catch (Exception e) {			
			baseForm.setForward("PRNTERROR");
		}
		return mapping.findForward(baseForm.getForward());
	}	
	
	private void merge(List<InputStream> lmerge, PdfWriter writer, Document doc) throws Exception
	{
		List<PdfReader> reads = new ArrayList<PdfReader>();
		for(InputStream pdf : lmerge)
		{
			reads.add(new PdfReader(pdf));
		}
		doc.open();
	    PdfContentByte cb = writer.getDirectContent();
	    for(PdfReader rpdf : reads)
	    {
	    	for(int cpage = 1; cpage <= rpdf.getNumberOfPages() ; ++cpage)
	    	{
	    		doc.newPage();
	    		PdfImportedPage ipage = writer.getImportedPage(rpdf, cpage);
	    		cb.addTemplate(ipage, 0, 0);
	    	}
	    }
	}
	
	private List<InputStream> getComunicas() throws Exception
	{
		Parser par = new Parser();
		List<InputStream> merge = new ArrayList<InputStream>();
		String path = par.getPathApp("media") + "\\comunica\\";
		File dcomun = new File(path);
		for(String name : dcomun.list())
		{
			if(name.indexOf(".pdf")< 0 && name.indexOf(".PDF")< 0)
				continue;
			merge.add(new FileInputStream(path + name));
		}
		return merge;
	}
}
