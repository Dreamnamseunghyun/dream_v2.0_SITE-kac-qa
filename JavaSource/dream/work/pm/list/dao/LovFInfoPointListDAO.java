package dream.work.pm.list.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.pm.list.dto.LovFInfoPointListDTO;

/**
 * 기술성능기록부 점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovFInfoPointListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovFInfoPointListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovFInfoPointListDTO lovFInfoPointListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovFInfoPointListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findStdCheckPointAcList(LovFInfoPointListDTO lovFInfoPointListDTO, User user, Map<String, String> conditionMap);
}