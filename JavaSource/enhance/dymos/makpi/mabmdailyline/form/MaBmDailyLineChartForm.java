package enhance.dymos.makpi.mabmdailyline.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;

/**
 * 일별BD지표(라인별) FORM
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maBmDailyLineChartForm"
 */
public class MaBmDailyLineChartForm extends BaseForm
{    
    private MaBmDailyLineChartDTO maBmDailyLineChartDTO = new MaBmDailyLineChartDTO();

	public MaBmDailyLineChartDTO getMaBmDailyLineChartDTO() {
		return maBmDailyLineChartDTO;
	}

	public void setMaBmDailyLineChartDTO(MaBmDailyLineChartDTO maBmDailyLineChartDTO) {
		this.maBmDailyLineChartDTO = maBmDailyLineChartDTO;
	}

}
