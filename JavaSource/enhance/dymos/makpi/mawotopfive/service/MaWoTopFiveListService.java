package enhance.dymos.makpi.mawotopfive.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;

/**
 * top5 - 목록 service
 * @author  kim21017
 * @version $Id: MaWoTopFiveListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoTopFiveListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaWoTopFiveListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maWoTopFiveCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWoTopFiveList(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO,User user);
    

}
