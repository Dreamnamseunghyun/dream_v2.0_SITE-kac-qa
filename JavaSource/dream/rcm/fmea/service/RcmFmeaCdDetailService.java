package dream.rcm.fmea.service;

import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * detail
 * @author  kim210117
 * @version $Id: RcmFmeaCdDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface RcmFmeaCdDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdListDTO
     * @param rcmFmeaCommonDTO
     * @return
     * @throws Exception
     */
    public RcmFmeaCdDetailDTO findDetail(RcmFmeaCdListDTO rcmFmeaCdListDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO) throws Exception;
}
