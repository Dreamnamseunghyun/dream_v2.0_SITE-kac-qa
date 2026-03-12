package enhance.kac.rpt.rins.edit.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;

/**
 * 점검결과추가 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovKacRptRinsEditListForm"
 */
public class LovKacRptRinsEditListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO = new LovKacRptRinsEditListDTO();

    public LovKacRptRinsEditListDTO getLovKacRptRinsEditListDTO()
    {
        return lovKacRptRinsEditListDTO;
    }

    public void setLovKacRptRinsEditListDTO(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO)
    {
        this.lovKacRptRinsEditListDTO = lovKacRptRinsEditListDTO;
    }

}
