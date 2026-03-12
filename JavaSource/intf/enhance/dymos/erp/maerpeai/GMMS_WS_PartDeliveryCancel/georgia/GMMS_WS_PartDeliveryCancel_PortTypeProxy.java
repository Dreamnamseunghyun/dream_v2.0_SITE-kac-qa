package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia;

public class GMMS_WS_PartDeliveryCancel_PortTypeProxy implements GMMS_WS_PartDeliveryCancel_PortType {
  private String _endpoint = null;
  private GMMS_WS_PartDeliveryCancel_PortType gMMS_WS_PartDeliveryCancel_PortType = null;
  
  public GMMS_WS_PartDeliveryCancel_PortTypeProxy() {
    _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
  }
  
  public GMMS_WS_PartDeliveryCancel_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
  }
  
  private void _initGMMS_WS_PartDeliveryCancel_PortTypeProxy() {
    try {
      gMMS_WS_PartDeliveryCancel_PortType = (new Dymos_GMMSD400GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator()).getDymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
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
  
  public GMMS_WS_PartDeliveryCancel_PortType getGMMS_WS_PartDeliveryCancel_PortType() {
    if (gMMS_WS_PartDeliveryCancel_PortType == null)
      _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
    return gMMS_WS_PartDeliveryCancel_PortType;
  }
  
  public RESULT[] GMMS_PartDeliveryCancel(HEADER[] parameters) throws java.rmi.RemoteException{
    if (gMMS_WS_PartDeliveryCancel_PortType == null)
      _initGMMS_WS_PartDeliveryCancel_PortTypeProxy();
    return gMMS_WS_PartDeliveryCancel_PortType.GMMS_PartDeliveryCancel(parameters);
  }
  
  
}