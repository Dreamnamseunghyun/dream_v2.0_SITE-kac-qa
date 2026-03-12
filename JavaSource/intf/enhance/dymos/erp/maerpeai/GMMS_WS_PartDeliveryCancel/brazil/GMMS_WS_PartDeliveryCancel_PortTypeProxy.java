package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil;

public class GMMS_WS_PartDeliveryCancel_PortTypeProxy implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.GMMS_WS_PartDeliveryCancel_PortType {
  private String _endpoint = null;
  private intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.GMMS_WS_PartDeliveryCancel_PortType gMMS_WS_PartDeliveryCancel_PortType = null;
  
  public GMMS_WS_PartDeliveryCancel_PortTypeProxy() {
    _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
  }
  
  public GMMS_WS_PartDeliveryCancel_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
  }
  
  private void _initGMMS_WS_PartDeliveryCancel_PortTypeProxy() {
    try {
      gMMS_WS_PartDeliveryCancel_PortType = (new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.Dymos_GMMSD500GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator()).getDymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
      if (gMMS_WS_PartDeliveryCancel_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryCancel_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryCancel_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_PartDeliveryCancel_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryCancel_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.GMMS_WS_PartDeliveryCancel_PortType getGMMS_WS_PartDeliveryCancel_PortType() {
    if (gMMS_WS_PartDeliveryCancel_PortType == null)
      _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
    return gMMS_WS_PartDeliveryCancel_PortType;
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.RESULT[] GMMS_PartDeliveryCancel(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER[] parameters) throws java.rmi.RemoteException{
    if (gMMS_WS_PartDeliveryCancel_PortType == null)
      _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
    return gMMS_WS_PartDeliveryCancel_PortType.GMMS_PartDeliveryCancel(parameters);
  }
  
  
}