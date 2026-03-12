package enhance.kac.bd.safety.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;

/**
 * 안전컨설팅-수행자 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdSafetyUsrListDAO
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
    public List findSafetyList(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user);
    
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
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrCommonDTO
     * @param user
     * @return
     */
    public String findTotalCount(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user);

   
}