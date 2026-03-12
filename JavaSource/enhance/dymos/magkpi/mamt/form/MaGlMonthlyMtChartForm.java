package enhance.dymos.magkpi.mamt.form;

import common.struts.BaseForm;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;

/**
 * 글로벌 월간보전지표 FORM
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maGlMonthlyMtChartForm"
 */
public class MaGlMonthlyMtChartForm extends BaseForm
{    
    private MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO = new MaGlMonthlyMtChartDTO();

	public MaGlMonthlyMtChartDTO getMaGlMonthlyMtChartDTO() {
		return maGlMonthlyMtChartDTO;
	}

	public void setMaGlMonthlyMtChartDTO(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO) {
		this.maGlMonthlyMtChartDTO = maGlMonthlyMtChartDTO;
	}
}
