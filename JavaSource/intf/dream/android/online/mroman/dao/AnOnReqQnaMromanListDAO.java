package intf.dream.android.online.mroman.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnOnReqQnaMromanListDAO extends  BaseJdbcDaoSupportIntf
{
    public List findReqQnaMromanList(Map map) throws Exception;
    public List findDocumentList(Map map) throws Exception;
}