package dream.work.mng.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngErListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngErListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngErListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngErListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngErListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}