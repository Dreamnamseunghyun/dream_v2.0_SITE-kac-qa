package dream.rcm.fmea.dao;

import java.util.List;

import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;


/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCdListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface RcmFmeaCdListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmFmeaCdListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCommonDTO
     * @param rcmFmeaCdListDTO
     * @return List
     */
    public List findList(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCdListDTO rcmFmeaCdListDTO);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmFmeaCdListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteList(String deleteRow);
}