package enhance.kac.edu.user.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;
import enhance.kac.edu.user.form.LovEduUserPlanListForm;

/**
 * LOV 초기교육완료목록 Service
 * @author  hyosung
 * @version $Id: LovEduUserPlanListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduUserPlanListService
{
    List findList(LovEduUserPlanListDTO lovEduUserPlanListDTO, User loginUser, LovEduUserPlanListForm lovEduUserPlanListForm);
}
