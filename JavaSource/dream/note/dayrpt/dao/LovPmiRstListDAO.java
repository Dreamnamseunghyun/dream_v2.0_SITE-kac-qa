package dream.note.dayrpt.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.note.dayrpt.dto.LovPmiRstListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovPmiRstListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovPmiRstListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovPmiRstListDTO lovPmiRstListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovPmiRstListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findStdCheckPointAcList(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap);

	/**
	 * LOV Insert
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param lovPmiRstListDTO
	 * @param user
	 * @param conditionMap
	 */
	public void mergePmList(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap);

	public String findTotalCount(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap);
}