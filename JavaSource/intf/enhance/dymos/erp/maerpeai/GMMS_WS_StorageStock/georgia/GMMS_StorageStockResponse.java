/**
 * GMMS_StorageStockResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia;

public class GMMS_StorageStockResponse  implements java.io.Serializable {
    private intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY[] BODY;

    private intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT RESULT;

    public GMMS_StorageStockResponse() {
    }

    public GMMS_StorageStockResponse(
           intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY[] BODY,
           intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT RESULT) {
           this.BODY = BODY;
           this.RESULT = RESULT;
    }


    /**
     * Gets the BODY value for this GMMS_StorageStockResponse.
     * 
     * @return BODY
     */
    public intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY[] getBODY() {
        return BODY;
    }


    /**
     * Sets the BODY value for this GMMS_StorageStockResponse.
     * 
     * @param BODY
     */
    public void setBODY(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY[] BODY) {
        this.BODY = BODY;
    }

    public intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY getBODY(int i) {
        return this.BODY[i];
    }

    public void setBODY(int i, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY _value) {
        this.BODY[i] = _value;
    }


    /**
     * Gets the RESULT value for this GMMS_StorageStockResponse.
     * 
     * @return RESULT
     */
    public intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT getRESULT() {
        return RESULT;
    }


    /**
     * Sets the RESULT value for this GMMS_StorageStockResponse.
     * 
     * @param RESULT
     */
    public void setRESULT(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT RESULT) {
        this.RESULT = RESULT;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GMMS_StorageStockResponse)) return false;
        GMMS_StorageStockResponse other = (GMMS_StorageStockResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BODY==null && other.getBODY()==null) || 
             (this.BODY!=null &&
              java.util.Arrays.equals(this.BODY, other.getBODY()))) &&
            ((this.RESULT==null && other.getRESULT()==null) || 
             (this.RESULT!=null &&
              this.RESULT.equals(other.getRESULT())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getBODY() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBODY());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBODY(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRESULT() != null) {
            _hashCode += getRESULT().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GMMS_StorageStockResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D400/GMMS/StorageStock/Src/adpt/GMMS_WS_StorageStock", "GMMS_StorageStockResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BODY");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BODY"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D400/GMMS/StorageStock/Src/adpt/GMMS_WS_StorageStock", "BODY"));
        elemField.setNillable(true);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("RESULT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "RESULT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D400/GMMS/StorageStock/Src/adpt/GMMS_WS_StorageStock", "RESULT"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
