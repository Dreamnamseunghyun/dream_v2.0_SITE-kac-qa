package dream.work.cal.pmyear.form;

import common.struts.BaseForm;
import dream.work.cal.pmyear.dto.MaWoYearSchedCommonDTO;

/**
 * 연간작업일정 - 목록 form
 * @author  kim21017
 * @version $Id: MaWoYearSchedListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoYearSchedListForm"
 */
public class MaWoYearSchedListForm extends BaseForm
{    
    //===============================================================
    /** 연간작업일정 공통 */
    private MaWoYearSchedCommonDTO maWoYearSchedCommonDTO = new MaWoYearSchedCommonDTO();

	public MaWoYearSchedCommonDTO getMaWoYearSchedCommonDTO() {
		return maWoYearSchedCommonDTO;
	}

	public void setMaWoYearSchedCommonDTO(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO) {
		this.maWoYearSchedCommonDTO = maWoYearSchedCommonDTO;
	}

}
