package enhance.kac.fins.service;

import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사item - detail
 * @author  kim21017
 * @version $Id: WorkFinsExDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkFinsExDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsExDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExListDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public WorkFinsExDetailDTO findDetail(WorkFinsExListDTO workFinsExListDTO, WorkFinsCommonDTO workFinsCommonDTO)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsExDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsExDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception;
}
