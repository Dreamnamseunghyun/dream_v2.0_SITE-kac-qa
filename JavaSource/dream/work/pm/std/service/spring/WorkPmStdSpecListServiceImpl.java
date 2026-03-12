package dream.work.pm.std.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.std.dao.WorkPmStdSpecListDAO;
import dream.work.pm.std.dto.MaStdPartListDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;
import dream.work.pm.std.service.WorkPmStdSpecListService;

/**
 * 설비제원(스펙) 목록
 * @author kim21017
 * @version $Id: WorkPmStdSpecListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmStdSpecListServiceTarget"
 * @spring.txbn id="workPmStdSpecListService"
 * @spring.property name="workPmStdSpecListDAO" ref="workPmStdSpecListDAO"
 */
public class WorkPmStdSpecListServiceImpl implements WorkPmStdSpecListService
{
    private WorkPmStdSpecListDAO workPmStdSpecListDAO = null;


	public List findSpecList(MaStdPointCommonDTO maStdPointCommonDTO, WorkPmStdSpecListDTO workPmStdSpecListDTO, User loginUser)
    {      
        return workPmStdSpecListDAO.findSpecList(maStdPointCommonDTO, workPmStdSpecListDTO, loginUser);
    }

	public WorkPmStdSpecListDAO getWorkPmStdSpecListDAO() {
		return workPmStdSpecListDAO;
	}

	public void setWorkPmStdSpecListDAO(WorkPmStdSpecListDAO workPmStdSpecListDAO) {
		this.workPmStdSpecListDAO = workPmStdSpecListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmStdSpecListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }

}

