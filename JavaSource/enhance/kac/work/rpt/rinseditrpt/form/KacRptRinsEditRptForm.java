package enhance.kac.work.rpt.rinseditrpt.form;

import common.struts.BaseForm;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacRptRinsEditRptForm"
 */
public class KacRptRinsEditRptForm extends BaseForm
{    
    //===============================================================
	/** 근무보고(본사) */
    private KacRptRinsEditRptDTO kacRptRinsEditRptDTO = new KacRptRinsEditRptDTO();

    public KacRptRinsEditRptDTO getKacRptRinsEditRptDTO()
    {
        return kacRptRinsEditRptDTO;
    }

    public void setKacRptRinsEditRptDTO(
            KacRptRinsEditRptDTO kacRptRinsEditRptDTO)
    {
        this.kacRptRinsEditRptDTO = kacRptRinsEditRptDTO;
    }
}
