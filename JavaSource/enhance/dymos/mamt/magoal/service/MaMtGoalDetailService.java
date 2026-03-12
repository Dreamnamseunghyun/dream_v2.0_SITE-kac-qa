package enhance.dymos.mamt.magoal.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;


/**
 *  상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface MaMtGoalDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMtGoalCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public MaMtGoalDetailDTO findDetail(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser);
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser) throws Exception;

}
