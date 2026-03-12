package enhance.kac.edu.mng.dept.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;

/**
 * 교육부서- LOV form
 * @author  hyosung
 * @version $Id: LovEduDeptListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduDeptListForm"
 */
public class LovEduDeptListForm extends MaFinderAcForm
{    
        /** 교육부서DTO*/
        private LovEduDeptListDTO lovEduDeptListDTO=new LovEduDeptListDTO();

        public LovEduDeptListDTO getLovEduDeptListDTO()
        {
            return lovEduDeptListDTO;
        }

        public void setLovEduDeptListDTO(LovEduDeptListDTO lovEduDeptListDTO)
        {
            this.lovEduDeptListDTO = lovEduDeptListDTO;
        }
 
}
