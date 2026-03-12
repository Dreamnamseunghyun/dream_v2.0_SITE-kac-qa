package intf.dream.android.online.pmi.routine.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface AnOnPmiRoutineListDAO extends  BaseJdbcDaoSupportIntf
{
    public List findPmiRoutineList(Map map) throws Exception;
    public List findPointList(Map map) throws Exception;
    public List findPointHistList(Map map) throws Exception;
    public List findWoPointCount(Map map) throws Exception;
    public List findStatus(Map map) throws Exception;

    public int updateIsStarted(Map map) throws Exception;
    public int insertPoint(Map map) throws Exception;
    public int updatePoint(Map map) throws Exception;
    public int mergeAbnormalRslt(Map map) throws Exception;

    public int updateStartDate(Map map) throws Exception;
    public int updateEndDate(Map map) throws Exception;
    
    public String getWopointCount(Map map) throws Exception;
    public String getPmpointCount(Map map) throws Exception;

	public void updatePmSched(Map map);
	public void updatePmPointSchedStatus(Map map);
	public int executePmUpdate(Map map);
	public int updatePminsList(Map map);
	
	public int findRsltValueCnt(String compNo, String pminslistId) throws Exception;
	
	public String findWorkKind(String pmId) throws Exception;
}