package dream.part.iss.wo.dao;

import java.util.List;

import common.bean.User;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;

/**
 * 자재출고확정 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtIssListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssCommonDTO
     * @return List
     */
    public List findPtIssList(MaPtIssCommonDTO maPtIssCommonDTO, User user);
    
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
    public int deletePtIss(String compNo, String wcodeId, String partId, String partGrade);
    
    public int deletePtIss(String ptisslistId);

    public int deleteWoParts(String wopartId);
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(MaPtIssCommonDTO maPtIssCommonDTO, User user);

}