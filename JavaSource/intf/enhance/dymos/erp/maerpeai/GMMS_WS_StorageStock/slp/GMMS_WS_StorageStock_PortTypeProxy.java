package intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp;

public class GMMS_WS_StorageStock_PortTypeProxy implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.GMMS_WS_StorageStock_PortType {
  private String _endpoint = null;
  private intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.GMMS_WS_StorageStock_PortType gMMS_WS_StorageStock_PortType = null;
  
  public GMMS_WS_StorageStock_PortTypeProxy() {
    _initGMMS_WS_StorageStock_PortTypeProxy();
  }
  
  public GMMS_WS_StorageStock_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_StorageStock_PortTypeProxy();
  }
  
  private void _initGMMS_WS_StorageStock_PortTypeProxy() {
    try {
      gMMS_WS_StorageStock_PortType = (new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.Dymos_GMMSD420GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator()).getDymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
      if (gMMS_WS_StorageStock_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_StorageStock_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_StorageStock_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_StorageStock_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_StorageStock_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.GMMS_WS_StorageStock_PortType getGMMS_WS_StorageStock_PortType() {
    if (gMMS_WS_StorageStock_PortType == null)
      _initGMMS_WS_StorageStock_PortTypeProxy();
    return gMMS_WS_StorageStock_PortType;
  }
  
  public void GMMS_StorageStock(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER[] HEADER, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.BODYArrayHolder BODY, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.RESULTHolder RESULT) throws java.rmi.RemoteException{
    if (gMMS_WS_StorageStock_PortType == null)
      _initGMMS_WS_StorageStock_PortTypeProxy();
    gMMS_WS_StorageStock_PortType.GMMS_StorageStock(HEADER, BODY, RESULT);
  }
  
  
}