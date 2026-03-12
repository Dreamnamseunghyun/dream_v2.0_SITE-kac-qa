package intf.enhance.dymos.pda.mapmschedlist.service;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;

/**
 * 월간예방일정 - 목록 service
 * @author  kim21017
 * @version $Id: IfPmSchedListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfPmSchedListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: IfPmSchedListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findSchedList(Map map) throws Exception;
    
    

    public List findAllSchedList(Map map) throws Exception;
    /**
     * 점검결과 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param list
     * @return
     * @throws Exception 
     */
    public int updatePoint(List list) throws Exception;    
}
