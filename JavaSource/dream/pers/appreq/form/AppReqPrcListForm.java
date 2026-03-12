package dream.pers.appreq.form;

import common.struts.BaseForm;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;

/**
 * 결제요청내역 목록 form
 * @author  kim21017
 * @version $Id: AppReqPrcListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="appReqPrcListForm"
 */
public class AppReqPrcListForm extends BaseForm
{    
    //===============================================================
    /** 질의 공통 */
    private AppReqPrcCommonDTO appReqPrcCommonDTO = new AppReqPrcCommonDTO();
    
	public AppReqPrcCommonDTO getAppReqPrcCommonDTO() {
		return appReqPrcCommonDTO;
	}

	public void setAppReqPrcCommonDTO(AppReqPrcCommonDTO appReqPrcCommonDTO) {
		this.appReqPrcCommonDTO = appReqPrcCommonDTO;
	}
}
