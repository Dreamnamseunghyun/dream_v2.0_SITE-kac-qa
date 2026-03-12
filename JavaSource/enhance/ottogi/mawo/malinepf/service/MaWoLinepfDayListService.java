package enhance.ottogi.mawo.malinepf.service;

import java.util.List;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 작업결과 작업자  목록
 * @author  kim21017
 * @version $Id: MaWoLinepfDayListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoLinepfDayListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfDayListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @param maWoLinepfDayListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findCraftList(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User loginUser);

}
