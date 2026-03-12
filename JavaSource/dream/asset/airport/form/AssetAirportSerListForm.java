package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSerListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportSerListForm"
 */
public class AssetAirportSerListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
    /**  항공정보통신시설 목록  */
    private AssetAirportSerListDTO assetAirportSerListDTO =new AssetAirportSerListDTO();
    public AssetAirportCommonDTO getAssetAirportCommonDTO()
    {
        return assetAirportCommonDTO;
    }
    public void setAssetAirportCommonDTO(
            AssetAirportCommonDTO assetAirportCommonDTO)
    {
        this.assetAirportCommonDTO = assetAirportCommonDTO;
    }
    public AssetAirportSerListDTO getAssetAirportSerListDTO()
    {
        return assetAirportSerListDTO;
    }
    public void setAssetAirportSerListDTO(
            AssetAirportSerListDTO assetAirportSerListDTO)
    {
        this.assetAirportSerListDTO = assetAirportSerListDTO;
    }
    
}
