package dream.invt.list.dao;

import java.util.List;

import common.bean.User;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 일정 목록 dao
 * @author  kim21017
 * @version $Id: InvtSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface InvtSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param invtSchedListDTO
     * @param loginUser
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: InvtSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}