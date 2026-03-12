package enhance.kac.edu.trplan.job.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;

/**
 * LOV 직무교육훈련 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduTrplanJobListDAO
{
    public List findList(LovEduTrplanJobListDTO lovEduTrplanJobListDTO, User user,Map<String, String> conditionMap);
}
