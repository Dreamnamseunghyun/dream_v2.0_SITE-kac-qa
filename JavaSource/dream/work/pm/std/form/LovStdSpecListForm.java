package dream.work.pm.std.form;

import dream.comm.form.MaFinderAcForm;
import dream.work.pm.std.dto.LovStdSpecListDTO;

/**
 * 표준 재원 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovStdSpecListForm"
 */
public class LovStdSpecListForm extends MaFinderAcForm
{
    /** 표준 제원 DTO */
    private LovStdSpecListDTO lovStdSpecListDTO = new LovStdSpecListDTO();

    public LovStdSpecListDTO getLovStdSpecListDTO()
    {
        return lovStdSpecListDTO;
    }

    public void setLovStdSpecListDTO(LovStdSpecListDTO lovStdSpecListDTO)
    {
        this.lovStdSpecListDTO = lovStdSpecListDTO;
    }

}
