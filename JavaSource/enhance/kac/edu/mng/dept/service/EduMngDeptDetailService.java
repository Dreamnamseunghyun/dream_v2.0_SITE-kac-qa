package enhance.kac.edu.mng.dept.service;

import common.bean.User;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;

/**
 * 교육조직관리 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngDeptDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param deptNo
     * @return
     * @throws Exception
     */
    public EduMngDeptDetailDTO findDetail(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user)throws Exception;
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception;
    
    /**
     * valid deptNo
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     * @throws Exception
     */
    public String validDeptNo(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception;
}
