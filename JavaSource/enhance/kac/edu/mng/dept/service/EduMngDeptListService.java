package enhance.kac.edu.mng.dept.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;

/**
 * 교육조직관리 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduMngDeptListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @param eduMngDeptCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user);    
   
    /**
     * delete List
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deleteRows
     * @return
     * @throws Exception
     */
    public int deleteList(String compNo, String[] deleteRows) throws Exception;
}
