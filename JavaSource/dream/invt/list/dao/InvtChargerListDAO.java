package dream.invt.list.dao;

import java.util.List;

import common.bean.User;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 감독관 목록 dao
 * @author  kim21017
 * @version $Id: InvtChargerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface InvtChargerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtChargerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param invtChargerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: InvtChargerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}