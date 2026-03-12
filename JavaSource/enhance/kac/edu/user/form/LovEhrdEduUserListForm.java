package enhance.kac.edu.user.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;

/**
 * LOV EHRD Edu User form
 * @author  hyosung
 * @version $Id: LovEhrdEduUserListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEhrdEduUserListForm"
 */
public class LovEhrdEduUserListForm extends MaFinderAcForm
{    
    private LovEhrdEduUserListDTO lovEhrdEduUserListDTO=new LovEhrdEduUserListDTO();

    public LovEhrdEduUserListDTO getLovEhrdEduUserListDTO()
    {
        return lovEhrdEduUserListDTO;
    }

    public void setLovEhrdEduUserListDTO(LovEhrdEduUserListDTO lovEhrdEduUserListDTO)
    {
        this.lovEhrdEduUserListDTO = lovEhrdEduUserListDTO;
    }
}
