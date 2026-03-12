package enhance.kac.edu.mng.prof.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;

/**
 * 교수관리 LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduMngProfListDAO
{
    public List findList(LovEduMngProfListDTO lovEduMngProfListDTO, User user,Map<String, String> conditionMap);
   
}