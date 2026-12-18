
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
 *         &lt;element name="IdAseguradora" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idSubcanl",
    "idAseguradora"
})
@XmlRootElement(name = "Get_Agente_Aseguradoras_Agentes_Subcanal")
public class GetAgenteAseguradorasAgentesSubcanal {

    @XmlElement(name = "IdSubcanl")
    protected int idSubcanl;
    @XmlElement(name = "IdAseguradora")
    protected int idAseguradora;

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

    /**
     * Gets the value of the idAseguradora property.
     * 
     */
    public int getIdAseguradora() {
        return idAseguradora;
    }

    /**
     * Sets the value of the idAseguradora property.
     * 
     */
    public void setIdAseguradora(int value) {
        this.idAseguradora = value;
    }

}
