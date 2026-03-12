package enhance.dymos.makpi.mawkbd.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mawkbd.dto.MaWkBdChartDTO;

/**
 * 설비별 BD 현황 FORM
 * @author  kim21017
 * @version $Id: MaWkBdChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWkBdChartForm"
 */
public class MaWkBdChartForm extends BaseForm
{    
    private MaWkBdChartDTO maWkBdChartDTO = new MaWkBdChartDTO();

	public MaWkBdChartDTO getMaWkBdChartDTO() {
		return maWkBdChartDTO;
	}

	public void setMaWkBdChartDTO(MaWkBdChartDTO maWkBdChartDTO) {
		this.maWkBdChartDTO = maWkBdChartDTO;
	}

}
