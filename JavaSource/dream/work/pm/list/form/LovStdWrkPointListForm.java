package dream.work.pm.list.form;

import dream.comm.form.MaFinderAcForm;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;

/**
 * 표준점검항목 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovStdWrkPointListForm"
 */
public class LovStdWrkPointListForm extends MaFinderAcForm
{
    /** 표준점검항목 DTO */
    private LovStdWrkPointListDTO lovStdWrkPointListDTO = new LovStdWrkPointListDTO();

    public LovStdWrkPointListDTO getLovStdWrkPointListDTO()
    {
        return lovStdWrkPointListDTO;
    }

    public void setLovStdWrkPointListDTO(LovStdWrkPointListDTO lovStdWrkPointListDTO)
    {
        this.lovStdWrkPointListDTO = lovStdWrkPointListDTO;
    }

}
