package enhance.kac.work.rpt.rinseditrptsubcheck.form;

import common.struts.BaseForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacRptRinsEditRptSubCheckForm"
 */
public class KacRptRinsEditRptSubCheckForm extends BaseForm
{    
    //===============================================================
	/** 근무보고(본사) */
    private KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO = new KacRptRinsEditRptSubCheckDTO();

    private RptRinsEditDTO rptRinsEditDTO = new RptRinsEditDTO();
        
    
    public KacRptRinsEditRptSubCheckDTO getKacRptRinsEditRptSubCheckDTO()
    {
        return kacRptRinsEditRptSubCheckDTO;
    }

    public void setKacRptRinsEditRptSubCheckDTO(
            KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO)
    {
        this.kacRptRinsEditRptSubCheckDTO = kacRptRinsEditRptSubCheckDTO;
    }

	public RptRinsEditDTO getRptRinsEditDTO() {
		return rptRinsEditDTO;
	}

	public void setRptRinsEditDTO(RptRinsEditDTO rptRinsEditDTO) {
		this.rptRinsEditDTO = rptRinsEditDTO;
	}
    
}
