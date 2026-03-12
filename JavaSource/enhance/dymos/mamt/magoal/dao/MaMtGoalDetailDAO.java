package enhance.dymos.mamt.magoal.dao;

import common.bean.User;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;

/**
 * 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MaMtGoalDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param deptNo
     * @return
     */
    public MaMtGoalDetailDTO findDetail(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @return
     */
    public int insertDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @return
     */
    public int updateDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser);
}