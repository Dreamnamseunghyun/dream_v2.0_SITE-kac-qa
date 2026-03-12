package dream.work.mng.service;

import common.bean.User;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 상세
 * @author  kim210117
 * @version $Id: WorkMngBestDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkMngBestDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngBestDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public WorkMngBestDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngBestDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkMngBestDetailDTO workMngBestDetailDTO,WorkMngCommonDTO workMngCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngBestDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkMngBestDetailDTO workMngBestDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception;
}
