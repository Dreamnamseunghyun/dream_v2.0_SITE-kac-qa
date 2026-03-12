package enhance.kac.edu.mng.dept.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;

/**
 * 교육부서 LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduDeptListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduDeptCommonDTO
     * @return List
     */
    public List findList(LovEduDeptListDTO lovEduDeptListDTO, User user,Map<String, String> conditionMap);
   
}