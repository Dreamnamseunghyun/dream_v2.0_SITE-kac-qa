package enhance.dymos.mareport.mabzreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.mabzreport.dto.MaBzDailyReportCommonDTO;

/**
 * 몬테레이 레포트 form
 * @author  kim21017
 * @version $Id: MaBzDailyReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBzDailyReportForm"
 */
public class MaBzDailyReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaBzDailyReportCommonDTO maBzDailyReportCommonDTO = new MaBzDailyReportCommonDTO();

	public MaBzDailyReportCommonDTO getMaBzDailyReportCommonDTO() {
		return maBzDailyReportCommonDTO;
	}

	public void setMaBzDailyReportCommonDTO(MaBzDailyReportCommonDTO maBzDailyReportCommonDTO) {
		this.maBzDailyReportCommonDTO = maBzDailyReportCommonDTO;
	}
    
}
