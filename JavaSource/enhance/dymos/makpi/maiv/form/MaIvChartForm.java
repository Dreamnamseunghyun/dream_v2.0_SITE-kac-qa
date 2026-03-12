package enhance.dymos.makpi.maiv.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;

/**
 * 투자지표 FORM
 * @author  kim21017
 * @version $Id: MaIvChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maIvChartForm"
 */
public class MaIvChartForm extends BaseForm
{    
    private MaIvChartDTO maIvChartDTO = new MaIvChartDTO();

	public MaIvChartDTO getMaIvChartDTO() {
		return maIvChartDTO;
	}

	public void setMaIvChartDTO(MaIvChartDTO maIvChartDTO) {
		this.maIvChartDTO = maIvChartDTO;
	}

}
