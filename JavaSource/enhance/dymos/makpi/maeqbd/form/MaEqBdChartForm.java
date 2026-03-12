package enhance.dymos.makpi.maeqbd.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;

/**
 * 설비별 BD 현황 FORM
 * @author  kim21017
 * @version $Id: MaEqBdChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqBdChartForm"
 */
public class MaEqBdChartForm extends BaseForm
{    
    private MaEqBdChartDTO maEqBdChartDTO = new MaEqBdChartDTO();

	public MaEqBdChartDTO getMaEqBdChartDTO() {
		return maEqBdChartDTO;
	}

	public void setMaEqBdChartDTO(MaEqBdChartDTO maEqBdChartDTO) {
		this.maEqBdChartDTO = maEqBdChartDTO;
	}

}
