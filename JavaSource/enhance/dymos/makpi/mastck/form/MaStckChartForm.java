package enhance.dymos.makpi.mastck.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;

/**
 * 재고지표 FORM
 * @author  kim21017
 * @version $Id: MaStckChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maStckChartForm"
 */
public class MaStckChartForm extends BaseForm
{    
    private MaStckChartDTO maStckChartDTO = new MaStckChartDTO();

	public MaStckChartDTO getMaStckChartDTO() {
		return maStckChartDTO;
	}

	public void setMaStckChartDTO(MaStckChartDTO maStckChartDTO) {
		this.maStckChartDTO = maStckChartDTO;
	}

}
