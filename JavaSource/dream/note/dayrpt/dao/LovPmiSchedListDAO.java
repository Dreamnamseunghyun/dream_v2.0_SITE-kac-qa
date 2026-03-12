package dream.note.dayrpt.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovPmiSchedListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovPmiSchedListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovPmiSchedListDTO lovPmiSchedListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovPmiSchedListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findStdCheckPointAcList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap);

	public void mergePmList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap);

	public String findTotalCount(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap);
}