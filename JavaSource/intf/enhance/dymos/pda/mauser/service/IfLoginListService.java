package intf.enhance.dymos.pda.mauser.service;

import java.util.List;
import java.util.Map;


/**
 * 작업결과 - 목록 service
 * @author  kim21017
 * @version $Id: IfLoginListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfLoginListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: IfLoginListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public int saveLoginLog(Map map);

    

}
