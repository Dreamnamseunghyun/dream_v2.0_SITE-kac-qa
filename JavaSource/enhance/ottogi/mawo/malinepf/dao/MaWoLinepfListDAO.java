package enhance.ottogi.mawo.malinepf.dao;

import java.util.List;

import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인가동내역 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoLinepfListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return List
     */
    public List findWoLinepfList(MaWoLinepfCommonDTO maWoLinepfCommonDTO);
}