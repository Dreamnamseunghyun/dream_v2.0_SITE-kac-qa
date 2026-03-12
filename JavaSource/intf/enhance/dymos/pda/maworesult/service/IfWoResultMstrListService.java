package intf.enhance.dymos.pda.maworesult.service;

import java.util.List;
import java.util.Map;

import org.json.simple.parser.ParseException;


/**
 * 작업결과 - 목록 service
 * @author  kim21017
 * @version $Id: IfWoResultMstrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfWoResultMstrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: IfWoResultMstrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWoResultMstrList(Map map);

    /**
     * Save Work Order Result
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param list
     * @return
     * @throws ParseException 
     */
    public int saveWoResult(List list) throws ParseException;

}
