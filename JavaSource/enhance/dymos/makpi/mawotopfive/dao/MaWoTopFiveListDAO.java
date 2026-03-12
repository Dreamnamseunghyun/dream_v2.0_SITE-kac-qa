package enhance.dymos.makpi.mawotopfive.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;

/**
 * top5 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoTopFiveListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoTopFiveListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoTopFiveListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoTopFiveCommonDTO
     * @return List
     */
    public List findWoTopFiveList(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO, User user);
}