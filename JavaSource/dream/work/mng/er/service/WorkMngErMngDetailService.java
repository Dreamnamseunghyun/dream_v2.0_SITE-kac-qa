package dream.work.mng.er.service;

import common.bean.User;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * 지적사항 상세
 * @author  kim210117
 * @version $Id: WorkMngErMngDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkMngErMngDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngErMngDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public WorkMngErDetailDTO findDetail(WorkMngErMngCommonDTO workMngErMngCommonDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngErMngDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErMngDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO) throws Exception;
}
