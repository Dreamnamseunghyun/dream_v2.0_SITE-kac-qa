package dream.work.list.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.list.dto.LovPtsernrListDTO;

/**
 * 투입부품시리얼 - 목록 dao
 * @author  hyosung
 * @version PtsernriListDAO.java $Id:$
 * @since   1.0
 */
public interface LovPtsernrListDAO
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
    public List findList(LovPtsernrListDTO lovPtsernrListDTO, User user,Map<String, String> conditionMap);
}