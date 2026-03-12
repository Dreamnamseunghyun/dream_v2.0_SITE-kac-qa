package dream.part.stk.service;

import java.util.List;

import common.bean.User;
import dream.part.stk.dto.LovChargListDTO;
import dream.part.stk.form.LovChargListForm;

/**
 * 배치번호LOV 팝업 Service
 * @author  hyosung
 * @version $Id: LovChargListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovChargListService
{

    /**
     * 교육훈련
     * @author  hyosung
     * @version $Id: LovChargListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovChargListDTO
     * @param loginUser
     * @param lovChargListForm
     * @return
     */
    List findList(LovChargListDTO lovChargListDTO, User loginUser, LovChargListForm lovChargListForm);

	String findTotalCount(LovChargListDTO lovChargListDTO, User user, LovChargListForm lovChargListForm);
}