package enhance.kac.edu.trplan.routine.service;

import common.bean.User;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineDetailDTO;


/**
 * 정기교육훈련 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrplanRoutineDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduTrplanRoutineDetailDTO findDetail(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user)throws Exception;
  
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO, User loginUser) throws Exception;

}
