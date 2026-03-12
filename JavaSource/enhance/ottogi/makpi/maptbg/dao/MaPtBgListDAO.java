package enhance.ottogi.makpi.maptbg.dao;

import java.util.List;

import common.bean.User;
import enhance.ottogi.makpi.maptbg.dto.MaPtBgListDTO;

/**
 * DAO
 * @author  kim21017
 * @version $Id: MaPtBgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaPtBgListDAO
{
    /**
     *  find grid
     * @author  kim21017
     * @version $Id: MaPtBgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBgListDTO
     * @return List
     */
    public List findBmList(MaPtBgListDTO maPtBgListDTO, User user);    
}