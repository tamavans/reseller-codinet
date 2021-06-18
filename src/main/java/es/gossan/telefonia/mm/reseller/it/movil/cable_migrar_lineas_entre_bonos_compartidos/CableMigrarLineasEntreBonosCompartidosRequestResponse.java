
package es.gossan.telefonia.mm.reseller.it.movil.cable_migrar_lineas_entre_bonos_compartidos;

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
 *         &lt;element name="response">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="datosRespuesta">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="codigo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlRootElement(name = "cableMigrarLineasEntreBonosCompartidosRequestResponse")
public class CableMigrarLineasEntreBonosCompartidosRequestResponse {

    @XmlElement(required = true)
    protected CableMigrarLineasEntreBonosCompartidosRequestResponse.Response response;

    /**
     * Obtiene el valor de la propiedad response.
     * 
     * @return possible object is {@link CableMigrarLineasEntreBonosCompartidosRequestResponse.Response }
     * 
     */
    public CableMigrarLineasEntreBonosCompartidosRequestResponse.Response getResponse() {
        return response;
    }

    /**
     * Define el valor de la propiedad response.
     * 
     * @param value
     *            allowed object is {@link CableMigrarLineasEntreBonosCompartidosRequestResponse.Response }
     * 
     */
    public void setResponse(CableMigrarLineasEntreBonosCompartidosRequestResponse.Response value) {
        this.response = value;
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
     *         &lt;element name="datosRespuesta">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="codigo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    @XmlType(name = "", propOrder = { "datosRespuesta" })
    public static class Response {

        @XmlElement(required = true)
        protected CableMigrarLineasEntreBonosCompartidosRequestResponse.Response.DatosRespuesta datosRespuesta;

        /**
         * Obtiene el valor de la propiedad datosRespuesta.
         * 
         * @return possible object is {@link CableMigrarLineasEntreBonosCompartidosRequestResponse.Response.DatosRespuesta }
         * 
         */
        public CableMigrarLineasEntreBonosCompartidosRequestResponse.Response.DatosRespuesta getDatosRespuesta() {
            return datosRespuesta;
        }

        /**
         * Define el valor de la propiedad datosRespuesta.
         * 
         * @param value
         *            allowed object is {@link CableMigrarLineasEntreBonosCompartidosRequestResponse.Response.DatosRespuesta }
         * 
         */
        public void setDatosRespuesta(CableMigrarLineasEntreBonosCompartidosRequestResponse.Response.DatosRespuesta value) {
            this.datosRespuesta = value;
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
         *         &lt;element name="codigo" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = { "codigo", "descripcion", "transactionId" })
        public static class DatosRespuesta {

            @XmlElement(required = true)
            protected String codigo;
            @XmlElement(required = true)
            protected String descripcion;
            @XmlElement(required = true)
            protected String transactionId;

            /**
             * Obtiene el valor de la propiedad codigo.
             * 
             * @return possible object is {@link String }
             * 
             */
            public String getCodigo() {
                return codigo;
            }

            /**
             * Define el valor de la propiedad codigo.
             * 
             * @param value
             *            allowed object is {@link String }
             * 
             */
            public void setCodigo(String value) {
                this.codigo = value;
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

        }

    }

}
