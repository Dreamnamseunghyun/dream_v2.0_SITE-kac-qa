package enhance.dymos.makpi.mabmdaily.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;

/**
 * 일별 BD 지표 FORM
 * @author  kim21017
 * @version $Id: MaBmDailyChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmDailyChartForm"
 */
public class MaBmDailyChartForm extends BaseForm
{    
    private MaBmDailyChartDTO maBmDailyChartDTO = new MaBmDailyChartDTO();

	public MaBmDailyChartDTO getMaBmDailyChartDTO() {
		return maBmDailyChartDTO;
	}

	public void setMaBmDailyChartDTO(MaBmDailyChartDTO maBmDailyChartDTO) {
		this.maBmDailyChartDTO = maBmDailyChartDTO;
	}

}
