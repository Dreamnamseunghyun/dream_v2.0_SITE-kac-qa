package enhance.dymos.mareport.magareport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.magareport.dto.MaGaDailyReportCommonDTO;

/**
 * ga 레포트 form
 * @author  kim21017
 * @version $Id: MaGaDailyReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maGaDailyReportForm"
 */
public class MaGaDailyReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaGaDailyReportCommonDTO maGaDailyReportCommonDTO = new MaGaDailyReportCommonDTO();

	public MaGaDailyReportCommonDTO getMaGaDailyReportCommonDTO() {
		return maGaDailyReportCommonDTO;
	}

	public void setMaGaDailyReportCommonDTO(MaGaDailyReportCommonDTO maGaDailyReportCommonDTO) {
		this.maGaDailyReportCommonDTO = maGaDailyReportCommonDTO;
	}
    
}
