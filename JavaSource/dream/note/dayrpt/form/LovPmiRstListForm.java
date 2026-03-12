package dream.note.dayrpt.form;

import dream.comm.form.MaFinderAcForm;
import dream.note.dayrpt.dto.LovPmiRstListDTO;

/**
 * 점검결과추가 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovPmiRstListForm"
 */
public class LovPmiRstListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovPmiRstListDTO lovPmiRstListDTO = new LovPmiRstListDTO();

    public LovPmiRstListDTO getLovPmiRstListDTO()
    {
        return lovPmiRstListDTO;
    }

    public void setLovPmiRstListDTO(LovPmiRstListDTO lovPmiRstListDTO)
    {
        this.lovPmiRstListDTO = lovPmiRstListDTO;
    }

}
