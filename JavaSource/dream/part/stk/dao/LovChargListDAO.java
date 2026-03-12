package dream.part.stk.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.part.stk.dto.LovChargListDTO;

/**
 * 배치번호LOV LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovChargListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return List
     */
    public List findList(LovChargListDTO lovChargListDTO, User user,Map<String, String> conditionMap);

	public String findTotalCount(LovChargListDTO lovChargListDTO, User loginUser, Map<String, String> conditionMap);

}