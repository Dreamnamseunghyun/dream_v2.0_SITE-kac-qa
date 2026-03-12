package enhance.kac.rpt.rins.edit.rpt.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;

/**
 * 점검결과추가 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovKacRptRinsEditRptListForm"
 */
public class LovKacRptRinsEditRptListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO = new LovKacRptRinsEditRptListDTO();

    public LovKacRptRinsEditRptListDTO getLovKacRptRinsEditRptListDTO()
    {
        return lovKacRptRinsEditRptListDTO;
    }

    public void setLovKacRptRinsEditRptListDTO(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO)
    {
        this.lovKacRptRinsEditRptListDTO = lovKacRptRinsEditRptListDTO;
    }

}
