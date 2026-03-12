package intf.dream.android.offline.pmi.daycomb.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnIfPmiDayCombListDAO extends BaseJdbcDaoSupportIntf
{
    public List findSchedList(Map map);
    public List findPmlstList(Map map);
    public List findPmequipList(Map map);
    public List findPmpointList(Map map);

    public int saveInsdpoint(Map<String,String> map, String pminsdpointId);
    public String getInsdpoint(Map<String,String> map);

	public int mergeAbnormalRslt(Map map, String pminsdpointId);
	public void deleteAbnormalRslt(Map map);
	
	public void updatePmSched(Map map);
	public void updatePmPointSchedStatus(Map map);
	public int executePmUpdate(Map map);
	public int updatePminsdList(Map map);
    
}