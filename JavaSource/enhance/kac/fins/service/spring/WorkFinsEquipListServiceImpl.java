package enhance.kac.fins.service.spring;

import java.util.List;

import common.bean.User;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.fins.dao.WorkFinsEquipListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;
import enhance.kac.fins.service.WorkFinsEquipListService;

/**
 * 비행검사item 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkFinsEquipListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workFinsEquipListServiceTarget"
 * @spring.txbn id="workFinsEquipListService"
 * @spring.property name="workFinsEquipListDAO" ref="workFinsEquipListDAO"
 */
public class WorkFinsEquipListServiceImpl implements WorkFinsEquipListService
{
    private WorkFinsEquipListDAO workFinsEquipListDAO = null;

    public WorkFinsEquipListDAO getWorkFinsEquipListDAO() {
		return workFinsEquipListDAO;
	}
	public void setWorkFinsEquipListDAO(WorkFinsEquipListDAO workFinsEquipListDAO) {
		this.workFinsEquipListDAO = workFinsEquipListDAO;
	}
	
	public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO,User user)
    {      
        return workFinsEquipListDAO.findItemList(workFinsCommonDTO, workFinsEquipListDTO, user);
    }
	
	public int deleteItemList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + workFinsEquipListDAO.deleteItemList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
	
	public int inputList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO)
    {   
		int result = 0;
		
		String[] multiKey = workFinsEquipListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			workFinsEquipListDTO.setFinsEqLstId(workFinsEquipListDAO.getNextSequence("SQAFINSEQLST_ID"));
			result += workFinsEquipListDAO.inputList(workFinsCommonDTO, workFinsEquipListDTO, multiKey[i]);
		}
		
		return result;
    }
}

