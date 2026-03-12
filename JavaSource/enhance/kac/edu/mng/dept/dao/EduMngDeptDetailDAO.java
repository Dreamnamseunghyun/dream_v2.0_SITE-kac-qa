package enhance.kac.edu.mng.dept.dao;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;

/**
 * 교육조직관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface EduMngDeptDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param deptNo
     * @return
     */
    public EduMngDeptDetailDTO findDetail(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user);
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public int insertDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public int updateDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO);
    
    /**
     * valid deptNo
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public String validDeptNo(EduMngDeptDetailDTO eduMngDeptDetailDTO);
}