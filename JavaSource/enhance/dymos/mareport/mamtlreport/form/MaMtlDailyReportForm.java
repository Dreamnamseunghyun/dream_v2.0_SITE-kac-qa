package enhance.dymos.mareport.mamtlreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.mamtlreport.dto.MaMtlDailyReportCommonDTO;

/**
 * 몬테레이 레포트 form
 * @author  kim21017
 * @version $Id: MaMtlDailyReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMtlDailyReportForm"
 */
public class MaMtlDailyReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaMtlDailyReportCommonDTO maMtlDailyReportCommonDTO = new MaMtlDailyReportCommonDTO();

	public MaMtlDailyReportCommonDTO getMaMtlDailyReportCommonDTO() {
		return maMtlDailyReportCommonDTO;
	}

	public void setMaMtlDailyReportCommonDTO(MaMtlDailyReportCommonDTO maMtlDailyReportCommonDTO) {
		this.maMtlDailyReportCommonDTO = maMtlDailyReportCommonDTO;
	}
    
}
