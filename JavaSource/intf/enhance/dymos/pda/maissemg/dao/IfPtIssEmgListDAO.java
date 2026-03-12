package intf.enhance.dymos.pda.maissemg.dao;

import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfPtIssEmgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface IfPtIssEmgListDAO extends BaseJdbcDaoSupportIntf
{
    
    /**
     * Work Order 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     *
     * @param map
     * @param wkorId
     * @return
     */
    public int insertPtEmgIssList(Map map, String ptEmgIssListId);
    
    /**
     * Work Order LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     *
     * @param map
     * @param wkorId
     * @return
     */
    public int insertTxPtEmgIssList(Map map, String ptEmgIssListId);
    
    public String convertString(Object obj);
}