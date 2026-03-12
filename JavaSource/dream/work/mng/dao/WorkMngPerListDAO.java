package dream.work.mng.dao;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;

/**
 * 성능검사 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngPerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngPerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngPerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngPerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngPerListDTO workMngPerListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngPerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}