package dream.pers.appreq.form;

import common.struts.BaseForm;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;

/**
 * 결재요청목록 결재선 목록
 * @author  kim21017
 * @version $Id: AppReqPrcLineListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="appReqPrcLineListForm"
 */
public class AppReqPrcLineListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AppReqPrcCommonDTO appReqPrcCommonDTO = new AppReqPrcCommonDTO();
    /**   */
    private AppReqPrcLineListDTO appReqPrcLineListDTO = new AppReqPrcLineListDTO();
    
	public AppReqPrcCommonDTO getAppReqPrcCommonDTO() {
		return appReqPrcCommonDTO;
	}

	public void setAppReqPrcCommonDTO(AppReqPrcCommonDTO appReqPrcCommonDTO) {
		this.appReqPrcCommonDTO = appReqPrcCommonDTO;
	}

	public AppReqPrcLineListDTO getAppReqPrcLineListDTO() {
		return appReqPrcLineListDTO;
	}

	public void setAppReqPrcLineListDTO(AppReqPrcLineListDTO appReqPrcLineListDTO) {
		this.appReqPrcLineListDTO = appReqPrcLineListDTO;
	}
}
