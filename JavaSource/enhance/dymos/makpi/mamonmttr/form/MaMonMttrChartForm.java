package enhance.dymos.makpi.mamonmttr.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;

/**
 * 월간Mttr,Mtbf지표 FORM
 * @author  kim21017
 * @version $Id: MaMonMttrChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMonMttrChartForm"
 */
public class MaMonMttrChartForm extends BaseForm
{    
    private MaMonMttrChartDTO maMonMttrChartDTO = new MaMonMttrChartDTO();

	public MaMonMttrChartDTO getMaMonMttrChartDTO() {
		return maMonMttrChartDTO;
	}

	public void setMaMonMttrChartDTO(MaMonMttrChartDTO maMonMttrChartDTO) {
		this.maMonMttrChartDTO = maMonMttrChartDTO;
	}

}
