package enhance.dymos.makpi.mayearmttr.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;

/**
 * 연간Mttr,Mtbf지표 FORM
 * @author  kim21017
 * @version $Id: MaYearMttrChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maYearMttrChartForm"
 */
public class MaYearMttrChartForm extends BaseForm
{    
    private MaYearMttrChartDTO maYearMttrChartDTO = new MaYearMttrChartDTO();

	public MaYearMttrChartDTO getMaYearMttrChartDTO() {
		return maYearMttrChartDTO;
	}

	public void setMaYearMttrChartDTO(MaYearMttrChartDTO maYearMttrChartDTO) {
		this.maYearMttrChartDTO = maYearMttrChartDTO;
	}

}
