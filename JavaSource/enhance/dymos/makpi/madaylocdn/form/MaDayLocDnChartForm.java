package enhance.dymos.makpi.madaylocdn.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;

/**
 * 일일보전지표 FORM
 * @author  kim21017
 * @version $Id: MaDayLocDnChartForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maDayLocDnChartForm"
 */
public class MaDayLocDnChartForm extends BaseForm
{    
    private MaDayLocDnChartDTO maDayLocDnChartDTO = new MaDayLocDnChartDTO();

	public MaDayLocDnChartDTO getMaDayLocDnChartDTO() {
		return maDayLocDnChartDTO;
	}

	public void setMaDayLocDnChartDTO(MaDayLocDnChartDTO maDayLocDnChartDTO) {
		this.maDayLocDnChartDTO = maDayLocDnChartDTO;
	}

}
