package enhance.dymos.makpi.matr.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;

/**
 * 교육지표 FORM
 * @author  kim21017
 * @version $Id: MaTrChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maTrChartForm"
 */
public class MaTrChartForm extends BaseForm
{    
    private MaTrChartDTO maTrChartDTO = new MaTrChartDTO();

	public MaTrChartDTO getMaTrChartDTO() {
		return maTrChartDTO;
	}

	public void setMaTrChartDTO(MaTrChartDTO maTrChartDTO) {
		this.maTrChartDTO = maTrChartDTO;
	}

}
