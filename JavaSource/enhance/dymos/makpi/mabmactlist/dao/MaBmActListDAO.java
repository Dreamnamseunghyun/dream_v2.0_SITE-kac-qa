package enhance.dymos.makpi.mabmactlist.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;

/**
 * 고장조치작업DAO
 * @author  kim21017
 * @version $Id: MaBmActListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmActListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaBmActListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmActListDTO
     * @return List
     */
    public List findBmActList(MaBmActListDTO maBmActListDTO, User user);
}