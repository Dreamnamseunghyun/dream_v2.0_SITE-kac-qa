package dream.org.wrkgrp.form;

import dream.comm.form.MaFinderAcForm;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;

/**
 * WrkgrpLOV Form
 * @author  hyosung
 * @version $Id: LovWrkgrpListForm.java,v 1.0 2016/01/18 09:12:46 hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovWrkgrpListForm"
 */
public class LovWrkgrpListForm extends MaFinderAcForm
{
    /** WrkgrpLOV DTO */
    private LovWrkgrpListDTO lovWrkgrpListDTO = new LovWrkgrpListDTO();

    public LovWrkgrpListDTO getLovWrkgrpListDTO()
    {
        return lovWrkgrpListDTO;
    }
    public void setLovWrkgrpListDTO(LovWrkgrpListDTO lovWrkgrpListDTO)
    {
        this.lovWrkgrpListDTO = lovWrkgrpListDTO;
    }
}
