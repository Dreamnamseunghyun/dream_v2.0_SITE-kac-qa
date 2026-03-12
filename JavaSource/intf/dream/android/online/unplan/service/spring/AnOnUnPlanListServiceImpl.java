package intf.dream.android.online.unplan.service.spring;

import java.util.List;
import java.util.Map;

import intf.dream.android.online.pmwork.dao.AnOnPmworkListDAO;
import intf.dream.android.online.unplan.dao.AnOnUnPlanListDAO;
import intf.dream.android.online.unplan.service.AnOnUnPlanListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnUnPlanListServiceTarget"
 * @spring.txbn id="anOnUnPlanListService"
 * @spring.property name="anOnUnPlanListDAO" ref="anOnUnPlanListDAO"
 * @spring.property name="anOnPmworkListDAO" ref="anOnPmworkListDAO"
 */
public class AnOnUnPlanListServiceImpl implements AnOnUnPlanListService
{
    private AnOnUnPlanListDAO anOnUnPlanListDAO = null;
    private AnOnPmworkListDAO anOnPmworkListDAO = null;
    
	public AnOnPmworkListDAO getAnOnPmworkListDAO() {
		return anOnPmworkListDAO;
	}
	public void setAnOnPmworkListDAO(AnOnPmworkListDAO anOnPmworkListDAO) {
		this.anOnPmworkListDAO = anOnPmworkListDAO;
	}
	public AnOnUnPlanListDAO getAnOnUnPlanListDAO() {
		return anOnUnPlanListDAO;
	}
	public void setAnOnUnPlanListDAO(AnOnUnPlanListDAO anOnUnPlanListDAO) {
		this.anOnUnPlanListDAO = anOnUnPlanListDAO;
	}
	
	public List findUnPlanList(Map map) throws Exception
	{      
		return anOnUnPlanListDAO.findUnPlanList(map);
	}
	public int deleteUnPlan(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.deleteWoFail(map);
			anOnPmworkListDAO.deleteWoCraft(map);
			anOnPmworkListDAO.deleteWoParts(map);
			anOnPmworkListDAO.deleteWoequip(map);
			anOnUnPlanListDAO.deleteUnPlan(map);
		}
		return resultQty;
	}
	public int insertUnPlan(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.insertUnPlan(map);
			anOnPmworkListDAO.insertWoequip(map);
		}
		return resultQty;
	}
	public int updateUnPlan(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.updateUnPlan(map);
			anOnPmworkListDAO.updateWoequip(map);
		}
		return resultQty;
	}
	
	public List findWoFailList(Map map) throws Exception
	{      
		return anOnUnPlanListDAO.findWoFailList(map);
	}
	public int deleteWoFail(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.deleteWoFail(map);
		}
		return resultQty;
	}
	public int insertWoFailList(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.insertWoFailList(map);
		}
		return resultQty;
	}
	public int updateWoFailList(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnUnPlanListDAO.updateWoFailList(map);
		}
		return resultQty;
	}
}
