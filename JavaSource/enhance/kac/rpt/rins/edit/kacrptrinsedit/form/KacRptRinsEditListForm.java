package enhance.kac.rpt.rins.edit.kacrptrinsedit.form;

import common.struts.BaseForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;

/**
 * @struts.form name="kacRptRinsEditListForm"
 */
public class KacRptRinsEditListForm extends BaseForm
{    
    //===============================================================
    /** 설비종류 공통 */
    private RptRinsEditDTO rptRinsEditDTO = new RptRinsEditDTO();
    
	public RptRinsEditDTO getRptRinsEditDTO() {
		return rptRinsEditDTO;
	}

	public void setRptRinsEditDTO(RptRinsEditDTO rptRinsEditDTO) {
		this.rptRinsEditDTO = rptRinsEditDTO;
	}

    public void getRptRinsEditDTO(RptRinsEditDTO rptRinsEditDTO)
    {
        this.rptRinsEditDTO = rptRinsEditDTO;    
    }
}
