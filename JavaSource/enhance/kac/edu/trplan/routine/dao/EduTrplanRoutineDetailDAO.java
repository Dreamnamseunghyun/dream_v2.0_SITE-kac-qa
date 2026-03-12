package enhance.kac.edu.trplan.routine.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineDetailDTO;


/**
 * 정기교육훈련  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrplanRoutineDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrplanRoutineDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduTrplanRoutineDetailDTO findDetail(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTo, User user) throws Exception;
    public int updateDetail(EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO, User loginUser) throws Exception;
    
}