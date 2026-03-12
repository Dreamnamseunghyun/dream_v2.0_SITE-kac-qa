package dream.work.mng.dao;


import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngErDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngErDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public WorkMngErDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO, WorkMngCommonDTO workMngCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngErDetailDTO workMngErDetailDTO, WorkMngCommonDTO workMngCommonDTO);
}