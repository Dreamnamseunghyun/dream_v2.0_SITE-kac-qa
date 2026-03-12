package enhance.dymos.makpi.mabmyear.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;

/**
 * 예방점검경향분석 FORM
 * @author  kim21017
 * @version $Id: MaBmYearChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmYearChartForm"
 */
public class MaBmYearChartForm extends BaseForm
{    
    private MaBmYearChartDTO maBmYearChartDTO = new MaBmYearChartDTO();

	public MaBmYearChartDTO getMaBmYearChartDTO() {
		return maBmYearChartDTO;
	}

	public void setMaBmYearChartDTO(MaBmYearChartDTO maBmYearChartDTO) {
		this.maBmYearChartDTO = maBmYearChartDTO;
	}

}
