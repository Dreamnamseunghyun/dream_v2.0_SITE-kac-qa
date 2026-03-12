package enhance.dymos.makpi.mabmmonth.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;

/**
 * 예방점검경향분석 FORM
 * @author  kim21017
 * @version $Id: MaBmMonthChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmMonthChartForm"
 */
public class MaBmMonthChartForm extends BaseForm
{    
    private MaBmMonthChartDTO maBmMonthChartDTO = new MaBmMonthChartDTO();

	public MaBmMonthChartDTO getMaBmMonthChartDTO() {
		return maBmMonthChartDTO;
	}

	public void setMaBmMonthChartDTO(MaBmMonthChartDTO maBmMonthChartDTO) {
		this.maBmMonthChartDTO = maBmMonthChartDTO;
	}

}
