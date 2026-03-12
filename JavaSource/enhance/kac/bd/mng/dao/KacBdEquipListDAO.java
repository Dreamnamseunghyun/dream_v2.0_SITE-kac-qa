package enhance.kac.bd.mng.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 예방설비  dao
 * @author  kim21017
 * @version $Id: KacBdEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface KacBdEquipListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: KacBdEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdCommonDTO
     * @param loginUser
     * @return List
     */
    public List findEqList(KacBdCommonDTO kacBdCommonDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: KacBdEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqList(String id, String compNo);
}