package dream.note.dayrpt.service;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dto.LovPmiRstListDTO;
import dream.note.dayrpt.form.LovPmiRstListForm;

/**
 * 점검결과추가 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovPmiRstListService
{

    /**
     * 표준점검항목
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param loginUser
     * @param lovPmiRstListDTO
     * @return
     */
    List findStdCheckPointList(LovPmiRstListDTO lovPmiRstListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovPmiRstListDTO
	 * @param user
	 * @param lovPmiRstListForm
	 * @return
	 */
	List findStdCheckPointAcList(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm);

	void mergePmList(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm);

	String findTotalCount(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm);
}