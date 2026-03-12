package enhance.kac.mngins.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;

/**
 * 관리검사 dao
 * @author  kim21017
 * @version $Id: WorkMnginsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMnginsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMnginsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @return List
     */
    public List findBuyList(WorkMnginsCommonDTO workMnginsCommonDTO, User user);
    public String findTotalCount(WorkMnginsCommonDTO workMnginsCommonDTO, User user);
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMnginsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteBuy(String id, User user);
}