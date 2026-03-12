package enhance.ottogi.mawo.malinepf.dao;

import java.util.List;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인작동내역 일별 목록 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfDayListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoLinepfDayListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfDayListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @param maWoLinepfDayListDTO
     * @param loginUser
     * @return List
     */
    public List findCraftList(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User loginUser);
}