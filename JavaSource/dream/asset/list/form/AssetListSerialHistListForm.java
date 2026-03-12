package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialHistListDTO;

/**
 * 장착품이력 목록 목록
 * @author  kim21017
 * @version $Id: AssetListSerialHistListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetListSerialHistListForm"
 */
public class AssetListSerialHistListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비제원(스펙) 목록  */
    private AssetListSerialHistListDTO assetListSerialHistListDTO = new AssetListSerialHistListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public AssetListSerialHistListDTO getAssetListSerialHistListDTO() {
		return assetListSerialHistListDTO;
	}

	public void setAssetListSerialHistListDTO(AssetListSerialHistListDTO assetListSerialHistListDTO) {
		this.assetListSerialHistListDTO = assetListSerialHistListDTO;
	}
}
