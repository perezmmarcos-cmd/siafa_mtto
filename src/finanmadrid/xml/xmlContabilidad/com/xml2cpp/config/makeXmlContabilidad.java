package finanmadrid.xml.xmlContabilidad.com.xml2cpp.config;

import java.io.Writer;
import java.util.List;

import javax.xml.bind.JAXB;
import javax.xml.bind.JAXBElement;


public class makeXmlContabilidad {

	/**
	 * 
	 * @param lines
	 */
	public static void makeXml(List<LineType> lines, Writer writer) {
		SSCType SSCT = new SSCType();
		PayLoadType payLoadType= new PayLoadType();
		LedgerType ledgerType= new LedgerType();
		
		SSCT.setPayLoad(payLoadType);
		payLoadType.setLedger(ledgerType);
		
		for(LineType line:lines){
			ledgerType.getLine().add(line);
		}

		JAXBElement<SSCType> poElement = (new ObjectFactory()).createSSC(SSCT);
    	JAXB.marshal( poElement, writer );

	}

}
