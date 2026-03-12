package dream.work.mng.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.DateUtil;
import dream.work.mng.dao.WorkMngDetailDAO;
import dream.work.mng.dao.WorkMngFieldListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;
import dream.work.mng.service.WorkMngDetailService;
import dream.work.pm.list.service.MaPmMstrDetailService;

/**
 * WorkMng Page - Detail Service implements
 * @author hyosung
 * @version $Id: WorkMngDetailServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workMngDetailServiceTarget"
 * @spring.txbn id="workMngDetailService"
 * @spring.property name="workMngDetailDAO" ref="workMngDetailDAO"
 * @spring.property name="maPmMstrDetailService" ref="maPmMstrDetailService"
 */
public class WorkMngDetailServiceImpl implements WorkMngDetailService
{
    private WorkMngDetailDAO workMngDetailDAO = null;
    
    private MaPmMstrDetailService maPmMstrDetailService = null;

    
	public MaPmMstrDetailService getMaPmMstrDetailService() {
		return maPmMstrDetailService;
	}

	public void setMaPmMstrDetailService(MaPmMstrDetailService maPmMstrDetailService) {
		this.maPmMstrDetailService = maPmMstrDetailService;
	}

	public WorkMngDetailDTO findWorkMngDetail(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception
    {
    	return workMngDetailDAO.findWorkMngDetail(workMngCommonDTO, user);
    }
    
    public int insertWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception
    {
    	return workMngDetailDAO.insertWorkMngDetail(workMngDetailDTO, user);
    }
    
    public int updateWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception
    {
    	 return workMngDetailDAO.updateWorkMngDetail(workMngDetailDTO, user);
    }

	public WorkMngDetailDAO getWorkMngDetailDAO() {
		return workMngDetailDAO;
	}

	public void setWorkMngDetailDAO(WorkMngDetailDAO workMngDetailDAO) {
		this.workMngDetailDAO = workMngDetailDAO;
	}
	
	//Create Field
	public int fieldCreate(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception
	{
	    return workMngDetailDAO.fieldCreate(workMngDetailDTO, user);
	}
	
	//
	public int planCreate(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception
	{
		List<Map<String,String>> fieldList= workMngDetailDAO.findField(workMngDetailDTO,user);
		List<Map<String,String>> equipList = null;
		String tomDate = DateUtil.getDate(1);
		
		for(Map<String,String> fieldInfo : fieldList)
		{
			equipList = workMngDetailDAO.findEquip(fieldInfo.get("fdlocId")); //공항(aplocId), 현장(fdlocId)
			
			for(Map<String,String> equipMap : equipList)
			{
				String[] pminsSchedIdArr = maPmMstrDetailService.insertSchedDate(equipMap.get("equipId"), "RINS", "FUNCINS", tomDate, user);	
			
				for(String pminsSchedId : pminsSchedIdArr)
				{
					workMngDetailDAO.insertEquip(workMngDetailDTO.getMnginslstId(),equipMap.get("equipId"), fieldInfo.get("aplocId"),fieldInfo.get("fdlocId"),pminsSchedId, user);
				}
			}
		}
		
	    return workMngDetailDAO.planCreate(workMngDetailDTO, user);
	}
	
	//validCheck
	public String validCheck(WorkMngDetailDTO workMngDetailDTO, User user) throws Exception
	{
	    return workMngDetailDAO.validCheck(workMngDetailDTO, user);
	}
}
