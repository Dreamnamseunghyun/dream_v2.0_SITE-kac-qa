package enhance.dymos.mareport.maczechreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.maczechreport.dto.MaCzechReportCommonDTO;

/**
 * 체코 레포트 form
 * @author  kim21017
 * @version $Id: MaCzechReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maCzechReportForm"
 */
public class MaCzechReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaCzechReportCommonDTO maCzechReportCommonDTO = new MaCzechReportCommonDTO();

	public MaCzechReportCommonDTO getMaCzechReportCommonDTO() {
		return maCzechReportCommonDTO;
	}

	public void setMaCzechReportCommonDTO(MaCzechReportCommonDTO maCzechReportCommonDTO) {
		this.maCzechReportCommonDTO = maCzechReportCommonDTO;
	}
    
}
