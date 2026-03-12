package enhance.kac.edu.user.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;

/**
 * LOV 초기교육완료목록 form
 * @author  hyosung
 * @version $Id: LovEduUserPlanListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduUserPlanListForm"
 */
public class LovEduUserPlanListForm extends MaFinderAcForm
{    
    private LovEduUserPlanListDTO lovEduUserPlanListDTO=new LovEduUserPlanListDTO();

    public LovEduUserPlanListDTO getLovEduUserPlanListDTO()
    {
        return lovEduUserPlanListDTO;
    }

    public void setLovEduUserPlanListDTO(LovEduUserPlanListDTO lovEduUserPlanListDTO)
    {
        this.lovEduUserPlanListDTO = lovEduUserPlanListDTO;
    }
}
