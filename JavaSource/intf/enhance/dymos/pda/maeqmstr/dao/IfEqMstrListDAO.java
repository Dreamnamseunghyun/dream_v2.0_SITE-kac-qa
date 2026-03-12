package intf.enhance.dymos.pda.maeqmstr.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;

/**
 * 설비마스터 - 목록 dao
 * @author  kim21017
 * @version $Id: IfEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface IfEqMstrListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param map
     * @return List
     */
    public List findEqMstrList(Map map);
    
    public List findEqMstrMoldList(Map map);
    
    public int insertTxTaEqStrLoc(Map map, String eqTaEqStrLocId, User loginUser);
    
    public int insertTaEqStrLocHist(Map map, String eqStrLocHistId, User loginUser);

    public int updateTaEqStrLoc(Map map, User loginUser);
}