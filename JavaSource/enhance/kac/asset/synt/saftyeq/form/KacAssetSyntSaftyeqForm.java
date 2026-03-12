package enhance.kac.asset.synt.saftyeq.form;

import common.struts.BaseForm;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;

/**
 * 항행안전시설관리
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacAssetSyntSaftyeqForm"
 */
public class KacAssetSyntSaftyeqForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO = new KacAssetSyntSaftyeqDTO();

    public KacAssetSyntSaftyeqDTO getKacAssetSyntSaftyeqDTO()
    {
        return kacAssetSyntSaftyeqDTO;
    }

    public void setKacAssetSyntSaftyeqDTO(
            KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO)
    {
        this.kacAssetSyntSaftyeqDTO = kacAssetSyntSaftyeqDTO;
    }
}
