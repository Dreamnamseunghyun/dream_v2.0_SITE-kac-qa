package enhance.dymos.mareport.maslovakreport.form;

import common.struts.BaseForm;
import enhance.dymos.mareport.maslovakreport.dto.MaSlovakReportCommonDTO;

/**
 * 슬로박 레포트 form
 * @author  kim21017
 * @version $Id: MaSlovakReportForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maSlovakReportForm"
 */
public class MaSlovakReportForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaSlovakReportCommonDTO maSlovakReportCommonDTO = new MaSlovakReportCommonDTO();

	public MaSlovakReportCommonDTO getMaSlovakReportCommonDTO() {
		return maSlovakReportCommonDTO;
	}

	public void setMaSlovakReportCommonDTO(MaSlovakReportCommonDTO maSlovakReportCommonDTO) {
		this.maSlovakReportCommonDTO = maSlovakReportCommonDTO;
	}
    
}
