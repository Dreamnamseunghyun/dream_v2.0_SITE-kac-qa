package intf.enhance.dymos.pda.mastck.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;

/**
 * 자재재고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface IfPtStckListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifPtStckCommonDTO
     * @return List
     */
    public List findPtStckList(Map map, User loginUser) throws Exception;
    
    public int savePartStockBinNo(Map map) throws Exception;
    
    public int insertTxPartStockAdj(Map map, String ptStockAdjId) throws Exception;
    
    public int insertPtIssHistory(String ptIssHistId, int issQty, Map map) throws Exception;
    
    public int executeSpPtOutStock(String ptIssHistId, Map map) throws Exception;
    
    public int insertPtRecHistory(String ptRecHistId, int recQty, Map map) throws Exception;
    
    public int executeSpPtInStock(String ptRecHistId, Map map) throws Exception;
}