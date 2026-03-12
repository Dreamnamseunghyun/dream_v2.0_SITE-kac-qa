package dream.work.mng.service;

import common.bean.User;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장 상세
 * @author  kim210117
 * @version $Id: WorkMngFieldDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkMngFieldDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngFieldDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public WorkMngFieldDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngFieldDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO,WorkMngCommonDTO workMngCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngFieldDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception;
}
