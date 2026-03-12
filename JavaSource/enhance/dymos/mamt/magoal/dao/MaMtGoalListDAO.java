package enhance.dymos.mamt.magoal.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;

/**
 * 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaMtGoalListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalCommonDTO
     * @return List
     */
    public List findList(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser);

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param partId
     * @return
     */
    public int deleteHeader(String key, User loginUser);
}