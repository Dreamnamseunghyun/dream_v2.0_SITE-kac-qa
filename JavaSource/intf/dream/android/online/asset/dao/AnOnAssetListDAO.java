package intf.dream.android.online.asset.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnOnAssetListDAO extends  BaseJdbcDaoSupportIntf
{
    public List findAssetList(Map map) throws Exception;
    public List findAssetPartList(Map map) throws Exception;
    public List findAssetSpecList(Map map) throws Exception;
    public List findDocumentList(Map map) throws Exception;
    public List findWoHistList(Map map) throws Exception;
}