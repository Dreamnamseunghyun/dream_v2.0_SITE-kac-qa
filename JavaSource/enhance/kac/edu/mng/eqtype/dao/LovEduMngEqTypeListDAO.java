package enhance.kac.edu.mng.eqtype.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;

/**
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduMngEqTypeListDAO
{
    public List findList(LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO, User user,Map<String, String> conditionMap);
}
