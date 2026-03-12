package enhance.dymos.makpi.mabmmonthline.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;

/**
 * 예방점검경향분석 FORM
 * @author  kim21017
 * @version $Id: MaBmMonthLineChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmMonthLineChartForm"
 */
public class MaBmMonthLineChartForm extends BaseForm
{    
    private MaBmMonthLineChartDTO maBmMonthLineChartDTO = new MaBmMonthLineChartDTO();

	public MaBmMonthLineChartDTO getMaBmMonthLineChartDTO() {
		return maBmMonthLineChartDTO;
	}

	public void setMaBmMonthLineChartDTO(MaBmMonthLineChartDTO maBmMonthLineChartDTO) {
		this.maBmMonthLineChartDTO = maBmMonthLineChartDTO;
	}

}
