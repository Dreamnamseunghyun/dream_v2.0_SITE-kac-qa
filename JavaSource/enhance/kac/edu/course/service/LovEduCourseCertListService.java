package enhance.kac.edu.course.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;
import enhance.kac.edu.course.form.LovEduCourseCertListForm;

/**
 * 교육훈련과정 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduCourseCertListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduCourseCertListService
{

    /**
     * 교육훈련 자격증
     * @author  hyosung
     * @version $Id: LovEduCourseCertListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovEduCourseCertListDTO
     * @param loginUser
     * @param lovEduCourseCertListForm
     * @return
     */
    List findList(LovEduCourseCertListDTO lovEduCourseCertListDTO, User loginUser, LovEduCourseCertListForm lovEduCourseCertListForm);
     
    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param lovEduCourseCertListDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(LovEduCourseCertListDTO lovEduCourseCertListDTO,User user);
}