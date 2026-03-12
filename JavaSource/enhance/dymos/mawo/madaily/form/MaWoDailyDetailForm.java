package enhance.dymos.mawo.madaily.form;

import common.struts.BaseForm;
import dream.pers.appreq.dto.AppReqCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;

/**
 * - 상세 Form
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="maWoDailyDetailForm"
 */
public class MaWoDailyDetailForm extends BaseForm
{
    private AppReqCommonDTO appReqCommonDTO = new AppReqCommonDTO();
    
    //========================================================================
    /**  공통 */ 
    private MaWoDailyCommonDTO maWoDailyCommonDTO = new MaWoDailyCommonDTO();
    //========================================================================
    /**  상세 */
    private MaWoDailyDetailDTO maWoDailyDetailDTO = new MaWoDailyDetailDTO();

    
    public AppReqCommonDTO getAppReqCommonDTO()
    {
        return appReqCommonDTO;
    }

    public void setAppReqCommonDTO(AppReqCommonDTO appReqCommonDTO)
    {
        this.appReqCommonDTO = appReqCommonDTO;
    }

    public MaWoDailyCommonDTO getMaWoDailyCommonDTO() {
		return maWoDailyCommonDTO;
	}

    public void setMaWoDailyCommonDTO(MaWoDailyCommonDTO maWoDailyCommonDTO) {
		this.maWoDailyCommonDTO = maWoDailyCommonDTO;
	}

	public MaWoDailyDetailDTO getMaWoDailyDetailDTO() {
		return maWoDailyDetailDTO;
	}

	public void setMaWoDailyDetailDTO(MaWoDailyDetailDTO maWoDailyDetailDTO) {
		this.maWoDailyDetailDTO = maWoDailyDetailDTO;
	}
}
