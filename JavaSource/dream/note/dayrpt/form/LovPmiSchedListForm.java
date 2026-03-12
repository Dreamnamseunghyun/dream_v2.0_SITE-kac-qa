package dream.note.dayrpt.form;

import dream.comm.form.MaFinderAcForm;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;

/**
 * 점검계획 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovPmiSchedListForm"
 */
public class LovPmiSchedListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovPmiSchedListDTO lovPmiSchedListDTO = new LovPmiSchedListDTO();

    public LovPmiSchedListDTO getLovPmiSchedListDTO()
    {
        return lovPmiSchedListDTO;
    }

    public void setLovPmiSchedListDTO(LovPmiSchedListDTO lovPmiSchedListDTO)
    {
        this.lovPmiSchedListDTO = lovPmiSchedListDTO;
    }

}
