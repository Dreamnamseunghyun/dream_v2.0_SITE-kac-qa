package enhance.kac.edu.mng.dept.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;

/**
 * 교육조직관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduMngDeptListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptCommonDTO
     * @return List
     */
    public List findList(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user);
    
    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deptId
     * @return
     */
    public int deleteDept(String compNo, String deptId);
}