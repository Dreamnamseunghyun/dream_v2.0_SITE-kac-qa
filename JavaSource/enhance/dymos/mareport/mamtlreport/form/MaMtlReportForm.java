package enhance.dymos.mareport.mamtlreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.mamtlreport.dto.MaMtlReportCommonDTO;

/**
 * 몬테레이 레포트 form
 * @author  kim21017
 * @version $Id: MaMtlReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMtlReportForm"
 */
public class MaMtlReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaMtlReportCommonDTO maMtlReportCommonDTO = new MaMtlReportCommonDTO();

	public MaMtlReportCommonDTO getMaMtlReportCommonDTO() {
		return maMtlReportCommonDTO;
	}

	public void setMaMtlReportCommonDTO(MaMtlReportCommonDTO maMtlReportCommonDTO) {
		this.maMtlReportCommonDTO = maMtlReportCommonDTO;
	}
    
}
