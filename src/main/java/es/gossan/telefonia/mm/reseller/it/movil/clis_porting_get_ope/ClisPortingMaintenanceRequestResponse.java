
package es.gossan.telefonia.mm.reseller.it.movil.clis_porting_get_ope;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Clase Java para anonymous complex type.
 * 
 * <p>
 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="return" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;all>
 *                   &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Operadores" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Operador" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id_Operador" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/all>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {

})
@XmlRootElement(name = "clisPortingMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class ClisPortingMaintenanceRequestResponse {

    @XmlElement(name = "return", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
    protected ClisPortingMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link ClisPortingMaintenanceRequestResponse.Return }
     * 
     */
    public ClisPortingMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link ClisPortingMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(ClisPortingMaintenanceRequestResponse.Return value) {
        this._return = value;
    }

    /**
     * <p>
     * Clase Java para anonymous complex type.
     * 
     * <p>
     * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;all>
     *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Operadores" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Operador" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id_Operador" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/all>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {

    })
    public static class Return {

        @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
        protected String transactionId;
        @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
        protected String activationCode;
        @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
        protected String activateDescription;
        @XmlElement(name = "Operadores", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
        protected List<ClisPortingMaintenanceRequestResponse.Return.Operadores> operadores;

        /**
         * Obtiene el valor de la propiedad transactionId.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getTransactionId() {
            return transactionId;
        }

        /**
         * Define el valor de la propiedad transactionId.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setTransactionId(String value) {
            this.transactionId = value;
        }

        /**
         * Obtiene el valor de la propiedad activationCode.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivationCode() {
            return activationCode;
        }

        /**
         * Define el valor de la propiedad activationCode.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivationCode(String value) {
            this.activationCode = value;
        }

        /**
         * Obtiene el valor de la propiedad activateDescription.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivateDescription() {
            return activateDescription;
        }

        /**
         * Define el valor de la propiedad activateDescription.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivateDescription(String value) {
            this.activateDescription = value;
        }

        /**
         * Gets the value of the operadores property.
         * 
         * <p>
         * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list will be
         * present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the operadores property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * 
         * <pre>
         * getOperadores().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list {@link ClisPortingMaintenanceRequestResponse.Return.Operadores }
         * 
         * 
         */
        public List<ClisPortingMaintenanceRequestResponse.Return.Operadores> getOperadores() {
            if (operadores == null) {
                operadores = new ArrayList<ClisPortingMaintenanceRequestResponse.Return.Operadores>();
            }
            return this.operadores;
        }

        /**
         * <p>
         * Clase Java para anonymous complex type.
         * 
         * <p>
         * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="Operador" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id_Operador" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = { "operador" })
        public static class Operadores {

            @XmlElement(name = "Operador", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
            protected List<ClisPortingMaintenanceRequestResponse.Return.Operadores.Operador> operador;

            /**
             * Gets the value of the operador property.
             * 
             * <p>
             * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list
             * will be present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the operador property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * 
             * <pre>
             * getOperador().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list {@link ClisPortingMaintenanceRequestResponse.Return.Operadores.Operador }
             * 
             * 
             */
            public List<ClisPortingMaintenanceRequestResponse.Return.Operadores.Operador> getOperador() {
                if (operador == null) {
                    operador = new ArrayList<ClisPortingMaintenanceRequestResponse.Return.Operadores.Operador>();
                }
                return this.operador;
            }

            /**
             * <p>
             * Clase Java para anonymous complex type.
             * 
             * <p>
             * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="Id_Operador" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "idOperador", "descripcion" })
            public static class Operador {

                @XmlElement(name = "Id_Operador", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String idOperador;
                @XmlElement(name = "Descripcion", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String descripcion;

                /**
                 * Obtiene el valor de la propiedad idOperador.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIdOperador() {
                    return idOperador;
                }

                /**
                 * Define el valor de la propiedad idOperador.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIdOperador(String value) {
                    this.idOperador = value;
                }

                /**
                 * Obtiene el valor de la propiedad descripcion.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDescripcion() {
                    return descripcion;
                }

                /**
                 * Define el valor de la propiedad descripcion.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDescripcion(String value) {
                    this.descripcion = value;
                }

            }

        }

    }

}
