package dream.note.dayrpt.service;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;
import dream.note.dayrpt.form.LovPmiSchedListForm;

/**
 * 점검결과추가 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovPmiSchedListService
{

    /**
     * 표준점검항목
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param loginUser
     * @param lovPmiSchedListDTO
     * @return
     */
    List findStdCheckPointList(LovPmiSchedListDTO lovPmiSchedListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovPmiSchedListDTO
	 * @param user
	 * @param lovPmiSchedListForm
	 * @return
	 */
	List findStdCheckPointAcList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, LovPmiSchedListForm lovPmiSchedListForm);

	/**
	 * 조건으로 All Insert Select
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param lovPmiSchedListDTO
	 * @param user
	 * @param lovPmiSchedListForm
	 */
	void mergePmList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, LovPmiSchedListForm lovPmiSchedListForm);

	String findTotalCount(LovPmiSchedListDTO lovPmiSchedListDTO, User user, LovPmiSchedListForm lovPmiSchedListForm);
}