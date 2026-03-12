package enhance.kac.edu.mng.tch.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;

/**
 * 교관관리- LOV form
 * @author  hyosung
 * @version $Id: LovEduMngTchListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduMngTchListForm"
 */
public class LovEduMngTchListForm extends MaFinderAcForm
{    
        /** 교관관리DTO*/
        private LovEduMngTchListDTO lovEduMngTchListDTO=new LovEduMngTchListDTO();

        public LovEduMngTchListDTO getLovEduMngTchListDTO()
        {
            return lovEduMngTchListDTO;
        }

        public void setLovEduMngTchListDTO(LovEduMngTchListDTO lovEduMngTchListDTO)
        {
            this.lovEduMngTchListDTO = lovEduMngTchListDTO;
        }
 
}
