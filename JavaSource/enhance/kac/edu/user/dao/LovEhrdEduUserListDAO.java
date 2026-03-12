package enhance.kac.edu.user.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;

/**
 * LOV EHRD Edu User dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEhrdEduUserListDAO
{
    public List findList(LovEhrdEduUserListDTO lovEhrdEduUserListDTO, User user,Map<String, String> conditionMap);
}
