package dream.mgr.ptt.dao;

import java.util.List;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubListDTO;

/**
 * 파티션관리 파티션테이블  dao
 * @author  kim21017
 * @version $Id: MgrPttSubListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MgrPttSubListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MgrPttSubListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(MgrPttCommonDTO mgrPttCommonDTO, MgrPttSubListDTO mgrPttSubListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo);
    
}