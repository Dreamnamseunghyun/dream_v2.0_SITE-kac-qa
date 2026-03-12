package enhance.kac.edu.trplan.routine.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;

/**
 * 정기교육훈련 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrplanRoutineListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @return List
     */
    public List findList(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user);
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user);

}