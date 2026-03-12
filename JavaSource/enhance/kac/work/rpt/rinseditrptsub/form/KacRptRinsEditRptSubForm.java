package enhance.kac.work.rpt.rinseditrptsub.form;

import common.struts.BaseForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacRptRinsEditRptSubForm"
 */
public class KacRptRinsEditRptSubForm extends BaseForm
{    
    //===============================================================
	/** 근무보고(본사) */
    private KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO = new KacRptRinsEditRptSubDTO();
    
    private RptRinsEditDTO rptRinsEditDTO = new RptRinsEditDTO();
    
    private KacRptRinsEditRptDTO kacRptRinsEditRptDTO = new KacRptRinsEditRptDTO();

    public KacRptRinsEditRptSubDTO getKacRptRinsEditRptSubDTO()
    {
        return kacRptRinsEditRptSubDTO;
    }

    public void setKacRptRinsEditRptSubDTO(
            KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO)
    {
        this.kacRptRinsEditRptSubDTO = kacRptRinsEditRptSubDTO;
    }

	public RptRinsEditDTO getRptRinsEditDTO() {
		return rptRinsEditDTO;
	}

	public void setRptRinsEditDTO(RptRinsEditDTO rptRinsEditDTO) {
		this.rptRinsEditDTO = rptRinsEditDTO;
	}

	public KacRptRinsEditRptDTO getKacRptRinsEditRptDTO() {
		return kacRptRinsEditRptDTO;
	}

	public void setKacRptRinsEditRptDTO(KacRptRinsEditRptDTO kacRptRinsEditRptDTO) {
		this.kacRptRinsEditRptDTO = kacRptRinsEditRptDTO;
	}
}
