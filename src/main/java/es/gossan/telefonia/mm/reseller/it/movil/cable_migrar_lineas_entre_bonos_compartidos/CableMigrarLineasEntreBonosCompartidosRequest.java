
package es.gossan.telefonia.mm.reseller.it.movil.cable_migrar_lineas_entre_bonos_compartidos;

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
 *       &lt;sequence>
 *         &lt;element name="request">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="datosComunes">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="transactionId">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="21"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="timeStamp">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="23"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Cliente">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="12"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Cliente_Fact">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="12"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="usuario">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="30"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Bono">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="5"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Bono_Dest">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="5"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Unico_Bono">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="20"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Unico_Bono_Dest">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="20"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Id_Bono_Adic">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="100"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="listaLineas" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="datosLinea" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="MSISDN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "", propOrder = { "request" })
@XmlRootElement(name = "cableMigrarLineasEntreBonosCompartidosRequest")
public class CableMigrarLineasEntreBonosCompartidosRequest {

    @XmlElement(required = true)
    protected CableMigrarLineasEntreBonosCompartidosRequest.Request request;

    /**
     * Obtiene el valor de la propiedad request.
     * 
     * @return possible object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request }
     * 
     */
    public CableMigrarLineasEntreBonosCompartidosRequest.Request getRequest() {
        return request;
    }

    /**
     * Define el valor de la propiedad request.
     * 
     * @param value
     *            allowed object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request }
     * 
     */
    public void setRequest(CableMigrarLineasEntreBonosCompartidosRequest.Request value) {
        this.request = value;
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
     *         &lt;element name="datosComunes">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="transactionId">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="21"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="timeStamp">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="23"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Cliente">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="12"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Cliente_Fact">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="12"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="usuario">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="30"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Bono">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="5"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Bono_Dest">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="5"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Unico_Bono">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="20"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Unico_Bono_Dest">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="20"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Id_Bono_Adic">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="100"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="listaLineas" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="datosLinea" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="MSISDN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "datosComunes", "listaLineas" })
    public static class Request {

        @XmlElement(required = true)
        protected CableMigrarLineasEntreBonosCompartidosRequest.Request.DatosComunes datosComunes;
        protected CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas listaLineas;

        /**
         * Obtiene el valor de la propiedad datosComunes.
         * 
         * @return possible object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request.DatosComunes }
         * 
         */
        public CableMigrarLineasEntreBonosCompartidosRequest.Request.DatosComunes getDatosComunes() {
            return datosComunes;
        }

        /**
         * Define el valor de la propiedad datosComunes.
         * 
         * @param value
         *            allowed object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request.DatosComunes }
         * 
         */
        public void setDatosComunes(CableMigrarLineasEntreBonosCompartidosRequest.Request.DatosComunes value) {
            this.datosComunes = value;
        }

        /**
         * Obtiene el valor de la propiedad listaLineas.
         * 
         * @return possible object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas }
         * 
         */
        public CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas getListaLineas() {
            return listaLineas;
        }

        /**
         * Define el valor de la propiedad listaLineas.
         * 
         * @param value
         *            allowed object is {@link CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas }
         * 
         */
        public void setListaLineas(CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas value) {
            this.listaLineas = value;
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
         *         &lt;element name="transactionId">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="21"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="timeStamp">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="23"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Cliente">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="12"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Cliente_Fact">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="12"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="usuario">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="30"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Bono">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="5"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Bono_Dest">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="5"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Unico_Bono">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="20"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Unico_Bono_Dest">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="20"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Id_Bono_Adic">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="100"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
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
        @XmlType(name = "", propOrder = { "transactionId", "timeStamp", "idCliente", "idClienteFact", "usuario", "idBono", "idBonoDest",
                "idUnicoBono", "idUnicoBonoDest", "idBonoAdic" })
        public static class DatosComunes {

            @XmlElement(required = true)
            protected String transactionId;
            @XmlElement(required = true)
            protected String timeStamp;
            @XmlElement(name = "Id_Cliente", required = true)
            protected String idCliente;
            @XmlElement(name = "Id_Cliente_Fact", required = true)
            protected String idClienteFact;
            @XmlElement(required = true)
            protected String usuario;
            @XmlElement(name = "Id_Bono", required = true)
            protected String idBono;
            @XmlElement(name = "Id_Bono_Dest", required = true)
            protected String idBonoDest;
            @XmlElement(name = "Id_Unico_Bono", required = true)
            protected String idUnicoBono;
            @XmlElement(name = "Id_Unico_Bono_Dest", required = true)
            protected String idUnicoBonoDest;
            @XmlElement(name = "Id_Bono_Adic", required = true)
            protected String idBonoAdic;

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
             * Obtiene el valor de la propiedad timeStamp.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getTimeStamp() {
                return timeStamp;
            }

            /**
             * Define el valor de la propiedad timeStamp.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setTimeStamp(String value) {
                this.timeStamp = value;
            }

            /**
             * Obtiene el valor de la propiedad idCliente.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdCliente() {
                return idCliente;
            }

            /**
             * Define el valor de la propiedad idCliente.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdCliente(String value) {
                this.idCliente = value;
            }

            /**
             * Obtiene el valor de la propiedad idClienteFact.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdClienteFact() {
                return idClienteFact;
            }

            /**
             * Define el valor de la propiedad idClienteFact.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdClienteFact(String value) {
                this.idClienteFact = value;
            }

            /**
             * Obtiene el valor de la propiedad usuario.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getUsuario() {
                return usuario;
            }

            /**
             * Define el valor de la propiedad usuario.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setUsuario(String value) {
                this.usuario = value;
            }

            /**
             * Obtiene el valor de la propiedad idBono.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdBono() {
                return idBono;
            }

            /**
             * Define el valor de la propiedad idBono.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdBono(String value) {
                this.idBono = value;
            }

            /**
             * Obtiene el valor de la propiedad idBonoDest.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdBonoDest() {
                return idBonoDest;
            }

            /**
             * Define el valor de la propiedad idBonoDest.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdBonoDest(String value) {
                this.idBonoDest = value;
            }

            /**
             * Obtiene el valor de la propiedad idUnicoBono.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdUnicoBono() {
                return idUnicoBono;
            }

            /**
             * Define el valor de la propiedad idUnicoBono.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdUnicoBono(String value) {
                this.idUnicoBono = value;
            }

            /**
             * Obtiene el valor de la propiedad idUnicoBonoDest.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdUnicoBonoDest() {
                return idUnicoBonoDest;
            }

            /**
             * Define el valor de la propiedad idUnicoBonoDest.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdUnicoBonoDest(String value) {
                this.idUnicoBonoDest = value;
            }

            /**
             * Obtiene el valor de la propiedad idBonoAdic.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getIdBonoAdic() {
                return idBonoAdic;
            }

            /**
             * Define el valor de la propiedad idBonoAdic.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setIdBonoAdic(String value) {
                this.idBonoAdic = value;
            }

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
         *         &lt;element name="datosLinea" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="MSISDN" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlType(name = "", propOrder = { "datosLinea" })
        public static class ListaLineas {

            @XmlElement(required = true)
            protected List<CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas.DatosLinea> datosLinea;

            /**
             * Gets the value of the datosLinea property.
             * 
             * <p>
             * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list
             * will be present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the datosLinea property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * 
             * <pre>
             * getDatosLinea().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas.DatosLinea }
             * 
             * 
             */
            public List<CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas.DatosLinea> getDatosLinea() {
                if (datosLinea == null) {
                    datosLinea = new ArrayList<CableMigrarLineasEntreBonosCompartidosRequest.Request.ListaLineas.DatosLinea>();
                }
                return this.datosLinea;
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
             *         &lt;element name="MSISDN" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdn", "porcentaje" })
            public static class DatosLinea {

                @XmlElement(name = "MSISDN", required = true)
                protected String msisdn;
                @XmlElement(name = "Porcentaje", required = true)
                protected String porcentaje;

                /**
                 * Obtiene el valor de la propiedad msisdn.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getMSISDN() {
                    return msisdn;
                }

                /**
                 * Define el valor de la propiedad msisdn.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setMSISDN(String value) {
                    this.msisdn = value;
                }

                /**
                 * Obtiene el valor de la propiedad porcentaje.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPorcentaje() {
                    return porcentaje;
                }

                /**
                 * Define el valor de la propiedad porcentaje.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPorcentaje(String value) {
                    this.porcentaje = value;
                }

            }

        }

    }

}
