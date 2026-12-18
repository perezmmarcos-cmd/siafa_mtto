
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ReporteCotizacionActualizaResult" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "reporteCotizacionActualizaResult"
})
@XmlRootElement(name = "ReporteCotizacionActualizaResponse")
public class ReporteCotizacionActualizaResponse {

    @XmlElement(name = "ReporteCotizacionActualizaResult")
    protected int reporteCotizacionActualizaResult;

    /**
     * Gets the value of the reporteCotizacionActualizaResult property.
     * 
     */
    public int getReporteCotizacionActualizaResult() {
        return reporteCotizacionActualizaResult;
    }

    /**
     * Sets the value of the reporteCotizacionActualizaResult property.
     * 
     */
    public void setReporteCotizacionActualizaResult(int value) {
        this.reporteCotizacionActualizaResult = value;
    }

}
