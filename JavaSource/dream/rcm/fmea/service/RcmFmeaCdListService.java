package dream.rcm.fmea.service;

import java.util.List;

import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;


/**
 * 답변 목록
 * @author  kim21017
 * @version $Id: RcmFmeaCdListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface RcmFmeaCdListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: RcmFmeaCdListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCommonDTO
     * @param rcmFmeaCdListDTO
     * @throws Exception
     */
    public List findList(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCdListDTO rcmFmeaCdListDTO);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: RcmFmeaCdListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param strings
     * @param d_id 
     * @throws Exception
     */
    public int deleteList(String[] m_id) throws Exception;
}
