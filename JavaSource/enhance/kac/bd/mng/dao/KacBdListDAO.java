package enhance.kac.bd.mng.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 장애보고 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdCommonDTO
     * @return List
     */
    public List findBdList(KacBdCommonDTO kacBdCommonDTO, User user);
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteBd(String bdlsdId,String compNo);
    
    public String findTotalCount(KacBdCommonDTO kacBdCommonDTO,User user);

   
}