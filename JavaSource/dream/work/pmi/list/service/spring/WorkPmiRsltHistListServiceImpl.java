package dream.work.pmi.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;
import dream.work.pmi.list.dao.WorkPmiRsltHistListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;
import dream.work.pmi.list.service.WorkPmiRsltHistListService;

/**
 * 점검결과이력 목록
 * @author kim21017
 * @version $Id: WorkPmiRsltHistListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiRsltHistListServiceTarget"
 * @spring.txbn id="workPmiRsltHistListService"
 * @spring.property name="workPmiRsltHistListDAO" ref="workPmiRsltHistListDAO"
 */
public class WorkPmiRsltHistListServiceImpl implements WorkPmiRsltHistListService
{
    private WorkPmiRsltHistListDAO workPmiRsltHistListDAO = null;

	public WorkPmiRsltHistListDAO getWorkPmiRsltHistListDAO() {
		return workPmiRsltHistListDAO;
	}
	public void setWorkPmiRsltHistListDAO(WorkPmiRsltHistListDAO workPmiRsltHistListDAO) {
		this.workPmiRsltHistListDAO = workPmiRsltHistListDAO;
	}
	
	public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser)
    {      
        return workPmiRsltHistListDAO.findPointList(workPmiCommonDTO,workPmiRsltHistListDTO, loginUser);
    }
	
	public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User user)
    {
        return workPmiRsltHistListDAO.findTotalCount(workPmiCommonDTO, workPmiRsltHistListDTO, user);
    }
}

