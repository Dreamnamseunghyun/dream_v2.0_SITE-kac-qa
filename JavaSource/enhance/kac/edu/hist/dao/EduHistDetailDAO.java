package enhance.kac.edu.hist.dao;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;

/**
 * 교육훈련기록 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface EduHistDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param empId
     * @return
     */
    public EduHistDetailDTO findDetail(User user, String id);
}