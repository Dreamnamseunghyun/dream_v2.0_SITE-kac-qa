package intf.enhance.dymos.pda.maeqmstr.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import intf.enhance.dymos.pda.maeqmstr.dto.IfEqMstrCommonDTO;



/**
 * 설비마스터 - 목록 service
 * @author  kim21017
 * @version $Id: IfEqMstrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfEqMstrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: IfEqMstrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findEqMstrList(Map map);
    
    public List findEqMstrMoldList(Map map);
    
    
    public int saveEqStrLocList(List list, User loginUser);    
    

}
