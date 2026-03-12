package dream.pers.appreq.form;

import common.struts.BaseForm;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;

/**
 * 결제요청내역 상세 Form
 * @author  kim21017
 * @version $Id: AppReqPrcDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="appReqPrcDetailForm"
 */
public class AppReqPrcDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private AppReqPrcCommonDTO appReqPrcCommonDTO = new AppReqPrcCommonDTO();
    //========================================================================
    /** 상세 */
    private AppReqPrcDetailDTO appReqPrcDetailDTO = new AppReqPrcDetailDTO();


	public AppReqPrcCommonDTO getAppReqPrcCommonDTO() {
		return appReqPrcCommonDTO;
	}

	public void setAppReqPrcCommonDTO(AppReqPrcCommonDTO appReqPrcCommonDTO) {
		this.appReqPrcCommonDTO = appReqPrcCommonDTO;
	}

	public AppReqPrcDetailDTO getAppReqPrcDetailDTO() {
		return appReqPrcDetailDTO;
	}

	public void setAppReqPrcDetailDTO(AppReqPrcDetailDTO appReqPrcDetailDTO) {
		this.appReqPrcDetailDTO = appReqPrcDetailDTO;
	}
}