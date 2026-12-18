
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
 *         &lt;element name="IdSubcanl" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idSubcanl"
})
@XmlRootElement(name = "Get_Agente_Aseguradoras_Subcanal")
public class GetAgenteAseguradorasSubcanal {

    @XmlElement(name = "IdSubcanl")
    protected int idSubcanl;

    /**
     * Gets the value of the idSubcanl property.
     * 
     */
    public int getIdSubcanl() {
        return idSubcanl;
    }

    /**
     * Sets the value of the idSubcanl property.
     * 
     */
    public void setIdSubcanl(int value) {
        this.idSubcanl = value;
    }

}
