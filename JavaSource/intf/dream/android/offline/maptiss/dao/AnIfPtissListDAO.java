package intf.dream.android.offline.maptiss.dao;

import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnIfPtissListDAO extends BaseJdbcDaoSupportIntf
{
	public int savePtiss(Map map, String ptEmgIssListId) throws Exception;
	public int savePtissLog(Map map, String ptEmgIssListId) throws Exception;
}