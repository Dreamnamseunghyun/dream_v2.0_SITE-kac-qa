package enhance.kac.kpi.equip.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;

/**
 * 시설목록
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacKpiEquipForm"
 */
public class KacKpiEquipForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private KacKpiEquipDTO kacKpiEquipDTO = new KacKpiEquipDTO();
    private KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO = new KacAssetSyntSaftyeqDTO();
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();

    public MaEqMstrCommonDTO getMaEqMstrCommonDTO()
    {
        return maEqMstrCommonDTO;
    }

    public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
        this.maEqMstrCommonDTO = maEqMstrCommonDTO;
    }

    public KacKpiEquipDTO getKacKpiEquipDTO()
    {
        return kacKpiEquipDTO;
    }

    public void setKacKpiEquipDTO(
            KacKpiEquipDTO kacKpiEquipDTO)
    {
        this.kacKpiEquipDTO = kacKpiEquipDTO;
    }

	public KacAssetSyntSaftyeqDTO getKacAssetSyntSaftyeqDTO() {
		return kacAssetSyntSaftyeqDTO;
	}

	public void setKacAssetSyntSaftyeqDTO(
			KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO) {
		this.kacAssetSyntSaftyeqDTO = kacAssetSyntSaftyeqDTO;
	}
}
