package enhance.dymos.mareport.mabzreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.mabzreport.dto.MaBzReportCommonDTO;

/**
 * 몬테레이 레포트 form
 * @author  kim21017
 * @version $Id: MaBzReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBzReportForm"
 */
public class MaBzReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaBzReportCommonDTO maBzReportCommonDTO = new MaBzReportCommonDTO();

	public MaBzReportCommonDTO getMaBzReportCommonDTO() {
		return maBzReportCommonDTO;
	}

	public void setMaBzReportCommonDTO(MaBzReportCommonDTO maBzReportCommonDTO) {
		this.maBzReportCommonDTO = maBzReportCommonDTO;
	}
    
}
