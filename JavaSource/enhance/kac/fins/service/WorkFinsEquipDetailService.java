package enhance.kac.fins.service;

import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사item - detail
 * @author  kim21017
 * @version $Id: WorkFinsEquipDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkFinsEquipDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipListDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public WorkFinsEquipDetailDTO findDetail(WorkFinsEquipListDTO workFinsEquipListDTO, WorkFinsCommonDTO workFinsCommonDTO)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception;
}
