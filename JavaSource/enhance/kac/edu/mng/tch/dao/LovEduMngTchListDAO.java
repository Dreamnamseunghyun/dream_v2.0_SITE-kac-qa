package enhance.kac.edu.mng.tch.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;

/**
 * 교관관리 LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduMngTchListDAO
{
    public List findList(LovEduMngTchListDTO lovEduMngTchListDTO, User user,Map<String, String> conditionMap);
   
}