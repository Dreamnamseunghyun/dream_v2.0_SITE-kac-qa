package enhance.kac.rpt.rins.edit.insreseditins.form;

import common.struts.BaseForm;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;

/**
 * @struts.form name="kacInsResEditInsListForm"
 */
public class KacInsResEditInsListForm extends BaseForm
{    
    //===============================================================
    /** 설비종류 공통 */
    private RptRinsEditDTO rptRinsEditDTO = new RptRinsEditDTO();
    private InsResEditInsListDTO insResEditInsListDTO = new InsResEditInsListDTO();
    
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

    public InsResEditInsListDTO getInsResEditInsListDTO()
    {
        return insResEditInsListDTO;
    }

    public void setInsResEditInsListDTO(InsResEditInsListDTO insResEditInsListDTO)
    {
        this.insResEditInsListDTO = insResEditInsListDTO;
    }

    public void getInsResEditInsListDTO(InsResEditInsListDTO insResEditInsListDTO)
    {
        this.insResEditInsListDTO = insResEditInsListDTO;       
    }
    
    
}
