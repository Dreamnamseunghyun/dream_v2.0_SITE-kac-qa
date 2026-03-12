package enhance.kac.bd.safety.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;

/**
 * 안전컨설팅 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdSafetyListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @return List
     */
    public List findSafetyList(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user);
    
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
    public int deleteBd(String id,String compNo);
    /**
     * delete 수행자
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteUsr(String id,String compNo) ;
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user);

   
}