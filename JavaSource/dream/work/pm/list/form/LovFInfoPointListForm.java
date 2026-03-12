package dream.work.pm.list.form;

import dream.comm.form.MaFinderAcForm;
import dream.work.pm.list.dto.LovFInfoPointListDTO;

/**
 * 기술성능기록부 점검항목 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovFInfoPointListForm"
 */
public class LovFInfoPointListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovFInfoPointListDTO lovFInfoPointListDTO = new LovFInfoPointListDTO();

    public LovFInfoPointListDTO getLovFInfoPointListDTO()
    {
        return lovFInfoPointListDTO;
    }

    public void setLovFInfoPointListDTO(LovFInfoPointListDTO lovFInfoPointListDTO)
    {
        this.lovFInfoPointListDTO = lovFInfoPointListDTO;
    }

}
