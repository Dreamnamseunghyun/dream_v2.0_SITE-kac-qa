package enhance.dymos.makpi.mamonlocdn.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;

/**
 * 월간보전지표 FORM
 * @author  kim21017
 * @version $Id: MaMonLocDnChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMonLocDnChartForm"
 */
public class MaMonLocDnChartForm extends BaseForm
{    
    private MaMonLocDnChartDTO maMonLocDnChartDTO = new MaMonLocDnChartDTO();

	public MaMonLocDnChartDTO getMaMonLocDnChartDTO() {
		return maMonLocDnChartDTO;
	}

	public void setMaMonLocDnChartDTO(MaMonLocDnChartDTO maMonLocDnChartDTO) {
		this.maMonLocDnChartDTO = maMonLocDnChartDTO;
	}

}
