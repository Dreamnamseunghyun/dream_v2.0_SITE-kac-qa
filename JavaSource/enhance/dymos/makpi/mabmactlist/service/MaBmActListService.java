package enhance.dymos.makpi.mabmactlist.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;

/**
 * 고장조치작업 service
 * @author  kim21017
 * @version $Id: MaBmActListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmActListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaBmActListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmActListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findBmActList(MaBmActListDTO maBmActListDTO, User user);    
}
