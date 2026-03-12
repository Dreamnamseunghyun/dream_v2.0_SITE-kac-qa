package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설
 * @author  kim2107
 * @version $Id: AssetAirportSerDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportSerDetailForm"
 */
public class AssetAirportSerDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
	/** 항공정보통신시설 목록 DTO  */
    private AssetAirportSerListDTO assetAirportSerListDTO = new AssetAirportSerListDTO();
	/** 항공정보통신시설 상세 DTO  */
    private AssetAirportSerDetailDTO assetAirportSerDetailDTO = new AssetAirportSerDetailDTO();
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
    public AssetAirportSerDetailDTO getAssetAirportSerDetailDTO()
    {
        return assetAirportSerDetailDTO;
    }
    public void setAssetAirportSerDetailDTO(
            AssetAirportSerDetailDTO assetAirportSerDetailDTO)
    {
        this.assetAirportSerDetailDTO = assetAirportSerDetailDTO;
    }
}
