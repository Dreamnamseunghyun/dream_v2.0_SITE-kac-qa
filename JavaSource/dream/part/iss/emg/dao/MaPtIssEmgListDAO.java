package dream.part.iss.emg.dao;

import java.util.List;

import common.bean.User;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;

/**
 * 자재출고확정 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtIssEmgListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @return List
     */
    public List findPtIssEmgList(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user);

    public int deletePtIssEmg(String ptemgisslist_id);
    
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

    public String findTotalCount(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user);

}