package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;

/**
 * 장착품 목록
 * @author  kim21017
 * @version $Id: AssetListSerialListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetListSerialListForm"
 */
public class AssetListSerialListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  장착품 목록  */
    private AssetListSerialListDTO assetListSerialListDTO = new AssetListSerialListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public AssetListSerialListDTO getAssetListSerialListDTO() {
		return assetListSerialListDTO;
	}

	public void setAssetListSerialListDTO(AssetListSerialListDTO assetListSerialListDTO) {
		this.assetListSerialListDTO = assetListSerialListDTO;
	}
}
