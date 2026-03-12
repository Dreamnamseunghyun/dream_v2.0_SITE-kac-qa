package enhance.kac.edu.mng.dept.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;
import enhance.kac.edu.mng.dept.form.LovEduDeptListForm;

/**
 * 교육부서 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduDeptListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduDeptListService
{

    /**
     * 교육부서
     * @author  hyosung
     * @version $Id: LovEduDeptListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovEduDeptListDTO
     * @param loginUser
     * @param lovEduDeptListForm
     * @return
     */
    List findList(LovEduDeptListDTO lovEduDeptListDTO, User loginUser, LovEduDeptListForm lovEduDeptListForm);
   
}