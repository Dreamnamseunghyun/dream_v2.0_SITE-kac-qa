package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;

/**
 * 항공안전무선시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSafetyListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportSafetyListForm"
 */
public class AssetAirportSafetyListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
    /**  항공안전무선시설 목록  */
    private AssetAirportSafetyListDTO assetAirportSafetyListDTO =new AssetAirportSafetyListDTO();
    public AssetAirportCommonDTO getAssetAirportCommonDTO()
    {
        return assetAirportCommonDTO;
    }
    public void setAssetAirportCommonDTO(
            AssetAirportCommonDTO assetAirportCommonDTO)
    {
        this.assetAirportCommonDTO = assetAirportCommonDTO;
    }
    public AssetAirportSafetyListDTO getAssetAirportSafetyListDTO()
    {
        return assetAirportSafetyListDTO;
    }
    public void setAssetAirportSafetyListDTO(
            AssetAirportSafetyListDTO assetAirportSafetyListDTO)
    {
        this.assetAirportSafetyListDTO = assetAirportSafetyListDTO;
    }
    
}
