package enhance.kac.edu.trplan.basic.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;

/**
 * 초기교육훈련 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrplanBasicListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @return List
     */
    public List findList(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user);
   
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user);

   
}