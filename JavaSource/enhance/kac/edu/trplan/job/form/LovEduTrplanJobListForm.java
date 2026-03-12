package enhance.kac.edu.trplan.job.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;

/**
 * LOV 직무교육훈련 form
 * @author  hyosung
 * @version $Id: LovEduTrplanJobListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduTrplanJobListForm"
 */
public class LovEduTrplanJobListForm extends MaFinderAcForm
{    
    private LovEduTrplanJobListDTO lovEduTrplanJobListDTO=new LovEduTrplanJobListDTO();

    public LovEduTrplanJobListDTO getLovEduTrplanJobListDTO()
    {
        return lovEduTrplanJobListDTO;
    }

    public void setLovEduTrplanJobListDTO(LovEduTrplanJobListDTO lovEduTrplanJobListDTO)
    {
        this.lovEduTrplanJobListDTO = lovEduTrplanJobListDTO;
    }
}
