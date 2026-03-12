package dream.work.mng.er.dao;


import common.bean.User;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * 지적사항 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngErMngDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public WorkMngErDetailDTO findDetail(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErMngDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO);
}