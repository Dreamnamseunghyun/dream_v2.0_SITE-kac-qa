package dream.work.pmi.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pmi.list.dao.WorkPmiPointListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointListDTO;
import dream.work.pmi.list.service.WorkPmiPointListService;

/**
 * 점검작업 점검 목록
 * @author kim21017
 * @version $Id: WorkPmiPointListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPointListServiceTarget"
 * @spring.txbn id="workPmiPointListService"
 * @spring.property name="workPmiPointListDAO" ref="workPmiPointListDAO"
 */
public class WorkPmiPointListServiceImpl implements WorkPmiPointListService
{
    private WorkPmiPointListDAO workPmiPointListDAO = null;


	public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser)
    {      
        return workPmiPointListDAO.findPointList(workPmiCommonDTO,workPmiPointListDTO, loginUser);
    }

	public WorkPmiPointListDAO getWorkPmiPointListDAO() {
		return workPmiPointListDAO;
	}

	public void setWorkPmiPointListDAO(WorkPmiPointListDAO workPmiPointListDAO) {
		this.workPmiPointListDAO = workPmiPointListDAO;
	}
	
	public int deletePointList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmiPointListDAO.deletePointList(id, compNo);
            }
        
        return result;
    }
	
	public String checkFlyRslt(String equipId, String compNo) throws Exception{
        return workPmiPointListDAO.checkFlyRslt(equipId, compNo);
    }
	
	public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser) {
		return workPmiPointListDAO.findTotalCount(workPmiCommonDTO, workPmiPointListDTO, loginUser);
	}
}

