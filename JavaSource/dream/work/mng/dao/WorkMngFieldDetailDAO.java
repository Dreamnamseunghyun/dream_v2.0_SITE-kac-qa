package dream.work.mng.dao;


import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngFieldDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public WorkMngFieldDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngCommonDTO workMngCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngCommonDTO workMngCommonDTO);
}