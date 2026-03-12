package dream.rcm.fmea.dao;

import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 상세 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface RcmFmeaCdDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdListDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public RcmFmeaCdDetailDTO findDetail(RcmFmeaCdListDTO rcmFmeaCdListDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int updateDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int insertDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO);
}