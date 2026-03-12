package dream.work.mng.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngBestListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngBestListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngBestListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngBestListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngBestListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}