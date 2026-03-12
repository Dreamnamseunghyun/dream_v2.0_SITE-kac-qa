package dream.work.cal.pmmonth.form;

import common.struts.BaseForm;
import dream.work.cal.pmmonth.dto.MaWoMonthSchedCommonDTO;

/**
 * 월간예방일정 - 목록 form
 * @author  kim21017
 * @version $Id: MaWoMonthSchedListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoMonthSchedListForm"
 */
public class MaWoMonthSchedListForm extends BaseForm
{    
    //===============================================================
    /** 월간예방일정 공통 */
    private MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO = new MaWoMonthSchedCommonDTO();

	public MaWoMonthSchedCommonDTO getMaWoMonthSchedCommonDTO() {
		return maWoMonthSchedCommonDTO;
	}

	public void setMaWoMonthSchedCommonDTO(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO) {
		this.maWoMonthSchedCommonDTO = maWoMonthSchedCommonDTO;
	}

}
