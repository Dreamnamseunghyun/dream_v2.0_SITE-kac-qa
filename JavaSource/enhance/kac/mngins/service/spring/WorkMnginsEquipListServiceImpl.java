package enhance.kac.mngins.service.spring;

import java.util.List;

import common.bean.User;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.mngins.dao.WorkMnginsEquipListDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;
import enhance.kac.mngins.service.WorkMnginsEquipListService;

/**
 * 관리검사item 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkMnginsEquipListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMnginsEquipListServiceTarget"
 * @spring.txbn id="workMnginsEquipListService"
 * @spring.property name="workMnginsEquipListDAO" ref="workMnginsEquipListDAO"
 */
public class WorkMnginsEquipListServiceImpl implements WorkMnginsEquipListService
{
    private WorkMnginsEquipListDAO workMnginsEquipListDAO = null;

    public WorkMnginsEquipListDAO getWorkMnginsEquipListDAO() {
		return workMnginsEquipListDAO;
	}
	public void setWorkMnginsEquipListDAO(WorkMnginsEquipListDAO workMnginsEquipListDAO) {
		this.workMnginsEquipListDAO = workMnginsEquipListDAO;
	}
	
	public List findItemList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO,User user)
    {      
        return workMnginsEquipListDAO.findItemList(workMnginsCommonDTO, workMnginsEquipListDTO, user);
    }
	
	public int deleteItemList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + workMnginsEquipListDAO.deleteItemList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
	
	public int inputList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO)
    {   
		int result = 0;
		
		String[] multiKey = workMnginsEquipListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			workMnginsEquipListDTO.setMnginsEqLstId(workMnginsEquipListDAO.getNextSequence("SQAFINSEQLST_ID"));
			result += workMnginsEquipListDAO.inputList(workMnginsCommonDTO, workMnginsEquipListDTO, multiKey[i]);
		}
		
		return result;
    }
}

