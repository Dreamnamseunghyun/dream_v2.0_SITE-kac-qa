package enhance.kac.edu.user.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;

/**
 * LOV 초기교육완료목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduUserPlanListDAO
{
    public List findList(LovEduUserPlanListDTO lovEduUserPlanListDTO, User user,Map<String, String> conditionMap);
}
