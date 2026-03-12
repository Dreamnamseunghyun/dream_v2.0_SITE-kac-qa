package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;

/**
 * 공항현황 - 목록
 * @author  kim21017
 * @version $Id: AssetAirportListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportListForm"
 */
public class AssetAirportListForm extends BaseForm
{    
    //===============================================================
    /** 설비위치 공통 */
    private AssetAirportCommonDTO assetAirportCommonDTO = new AssetAirportCommonDTO();

	public AssetAirportCommonDTO getAssetAirportCommonDTO() {
		return assetAirportCommonDTO;
	}

	public void setAssetAirportCommonDTO(AssetAirportCommonDTO assetAirportCommonDTO) {
		this.assetAirportCommonDTO = assetAirportCommonDTO;
	}

}
