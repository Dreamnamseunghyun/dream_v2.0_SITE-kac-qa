package dream.part.rec.dao;

import java.util.List;

import common.bean.User;
import dream.part.rec.dto.MaPtRecCommonDTO;

/**
 * 구매입고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtRecListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecCommonDTO
     * @return List
     */
    public List findList(MaPtRecCommonDTO maPtRecCommonDTO, User user);
    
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
    public int deleteList(String compNo, String prRecListId);
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(MaPtRecCommonDTO maPtRecCommonDTO, User user);

}