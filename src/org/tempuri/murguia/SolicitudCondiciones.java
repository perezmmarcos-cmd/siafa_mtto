
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Solicitud_Condiciones complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Solicitud_Condiciones">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id_Deducible" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Udi" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Indemnizacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="SumaAsegurada" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Solicitud_Condiciones", propOrder = {
    "idDeducible",
    "idUdi",
    "idIndemnizacion",
    "sumaAsegurada"
})
public class SolicitudCondiciones {

    @XmlElement(name = "Id_Deducible")
    protected int idDeducible;
    @XmlElement(name = "Id_Udi")
    protected int idUdi;
    @XmlElement(name = "Id_Indemnizacion")
    protected int idIndemnizacion;
    @XmlElement(name = "SumaAsegurada")
    protected double sumaAsegurada;

    /**
     * Gets the value of the idDeducible property.
     * 
     */
    public int getIdDeducible() {
        return idDeducible;
    }

    /**
     * Sets the value of the idDeducible property.
     * 
     */
    public void setIdDeducible(int value) {
        this.idDeducible = value;
    }

    /**
     * Gets the value of the idUdi property.
     * 
     */
    public int getIdUdi() {
        return idUdi;
    }

    /**
     * Sets the value of the idUdi property.
     * 
     */
    public void setIdUdi(int value) {
        this.idUdi = value;
    }

    /**
     * Gets the value of the idIndemnizacion property.
     * 
     */
    public int getIdIndemnizacion() {
        return idIndemnizacion;
    }

    /**
     * Sets the value of the idIndemnizacion property.
     * 
     */
    public void setIdIndemnizacion(int value) {
        this.idIndemnizacion = value;
    }

    /**
     * Gets the value of the sumaAsegurada property.
     * 
     */
    public double getSumaAsegurada() {
        return sumaAsegurada;
    }

    /**
     * Sets the value of the sumaAsegurada property.
     * 
     */
    public void setSumaAsegurada(double value) {
        this.sumaAsegurada = value;
    }

}
