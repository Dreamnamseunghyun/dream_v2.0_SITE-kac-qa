package enhance.kac.mngins.service;

import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사item - detail
 * @author  kim21017
 * @version $Id: WorkMnginsEquipDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkMnginsEquipDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipListDTO
     * @param workMnginsCommonDTO
     * @return
     * @throws Exception
     */
    public WorkMnginsEquipDetailDTO findDetail(WorkMnginsEquipListDTO workMnginsEquipListDTO, WorkMnginsCommonDTO workMnginsCommonDTO)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO) throws Exception;
}
