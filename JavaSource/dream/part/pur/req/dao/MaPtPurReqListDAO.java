package dream.part.pur.req.dao;

import java.util.List;

import common.bean.User;
import dream.part.pur.req.dto.MaPtReqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 부품수리 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtPurReqListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtReqCommonDTO
     * @return List
     */
    public List findList(MaPtReqCommonDTO maPtReqCommonDTO, User user);
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String compNo, String ptPnListId);
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtReqCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(MaPtReqCommonDTO maPtReqCommonDTO, User user);

}