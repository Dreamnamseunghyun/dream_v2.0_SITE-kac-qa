package intf.dream.android.offline.woreq.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnIfWoReqListDAO extends BaseJdbcDaoSupportIntf
{
    public List findWoReqList(Map map) throws Exception;
    public List findWoReqFileList(Map map) throws Exception;
    public List findWoReqResList(Map map) throws Exception;

    public int insertWoReqList(Map map, String woReqId) throws Exception;
    public int changeFileSeq(Map map, String woReqId) throws Exception;
    public int updateWoResList(Map map) throws Exception;
    public int insertWoReqResList(Map map) throws Exception;
}