package enhance.ottogi.mawo.malinepf.service;

import java.util.List;

import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인가동내역 - 목록 service
 * @author  kim21017
 * @version $Id: MaWoLinepfListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoLinepfListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maWoLinepfCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWoLinepfList(MaWoLinepfCommonDTO maWoLinepfCommonDTO);

}
