package enhance.dymos.mamt.magoal.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;

/**
 * 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaMtGoalListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalCommonDTO
     * @param loginUser
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser);    
   
    /**
     * delete List
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param deleteRows
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
}
