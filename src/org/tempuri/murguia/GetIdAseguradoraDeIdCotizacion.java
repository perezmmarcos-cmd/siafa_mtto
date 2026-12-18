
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
 *         &lt;element name="CotizacionID" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "cotizacionID"
})
@XmlRootElement(name = "Get_IdAseguradoraDeIdCotizacion")
public class GetIdAseguradoraDeIdCotizacion {

    @XmlElement(name = "CotizacionID")
    protected int cotizacionID;

    /**
     * Gets the value of the cotizacionID property.
     * 
     */
    public int getCotizacionID() {
        return cotizacionID;
    }

    /**
     * Sets the value of the cotizacionID property.
     * 
     */
    public void setCotizacionID(int value) {
        this.cotizacionID = value;
    }

}
