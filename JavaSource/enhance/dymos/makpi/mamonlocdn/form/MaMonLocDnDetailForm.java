package enhance.dymos.makpi.mamonlocdn.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;

/**
 * 월간보전지표- 상세 Form
 * @author  kim21017
 * @version $Id: MaMonLocDnDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMonLocDnDetailForm"
 */
public class MaMonLocDnDetailForm extends BaseForm
{
    //========================================================================
    /** 월간보전지표 공통 */ 
    private MaMonLocDnChartDTO maMonLocDnChartDTO = new MaMonLocDnChartDTO();
    //========================================================================
    /** 월간보전지표 상세 */
    private MaMonLocDnDetailDTO maMonLocDnDetailDTO = new MaMonLocDnDetailDTO();
    
	public MaMonLocDnChartDTO getMaMonLocDnChartDTO() {
		return maMonLocDnChartDTO;
	}

	public void setMaMonLocDnChartDTO(MaMonLocDnChartDTO maMonLocDnChartDTO) {
		this.maMonLocDnChartDTO = maMonLocDnChartDTO;
	}

	public MaMonLocDnDetailDTO getMaMonLocDnDetailDTO() {
		return maMonLocDnDetailDTO;
	}

	public void setMaMonLocDnDetailDTO(MaMonLocDnDetailDTO maMonLocDnDetailDTO) {
		this.maMonLocDnDetailDTO = maMonLocDnDetailDTO;
	}
}
