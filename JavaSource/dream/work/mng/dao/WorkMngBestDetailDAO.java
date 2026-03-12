package dream.work.mng.dao;


import common.bean.User;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngBestDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMngBestDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public WorkMngBestDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngBestDetailDTO workMngBestDetailDTO, WorkMngCommonDTO workMngCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngBestDetailDTO workMngBestDetailDTO, WorkMngCommonDTO workMngCommonDTO);
}