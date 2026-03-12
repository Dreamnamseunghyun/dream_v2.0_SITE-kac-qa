package dream.work.pm.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dao.WorkPmListEquipListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.service.WorkPmListEquipListService;

/**
 * 예방설비 목록
 * @author kim21017
 * @version $Id: WorkPmListEquipListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListEquipListServiceTarget"
 * @spring.txbn id="workPmListEquipListService"
 * @spring.property name="workPmListEquipListDAO" ref="workPmListEquipListDAO"
 */
public class WorkPmListEquipListServiceImpl implements WorkPmListEquipListService
{
    private WorkPmListEquipListDAO workPmListEquipListDAO = null;


	public List findEqList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {      
        return workPmListEquipListDAO.findEqList(maPmMstrCommonDTO, loginUser);
    }

	public WorkPmListEquipListDAO getWorkPmListEquipListDAO() {
		return workPmListEquipListDAO;
	}

	public void setWorkPmListEquipListDAO(WorkPmListEquipListDAO workPmListEquipListDAO) {
		this.workPmListEquipListDAO = workPmListEquipListDAO;
	}
	
	public int deleteEqList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmListEquipListDAO.deleteEqList(id, compNo);
            }
        
        return result;
    }
}

