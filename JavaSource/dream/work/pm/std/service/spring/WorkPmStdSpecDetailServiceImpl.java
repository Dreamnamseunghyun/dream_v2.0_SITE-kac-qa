package dream.work.pm.std.service.spring;

import dream.work.pm.std.dao.WorkPmStdSpecDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;
import dream.work.pm.std.service.WorkPmStdSpecDetailService;

/**
 * 설비제원(스펙)
 * @author kim2107
 * @version $Id: WorkPmStdSpecDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmStdSpecDetailServiceTarget"
 * @spring.txbn id="workPmStdSpecDetailService"
 * @spring.property name="workPmStdSpecDetailDAO" ref="workPmStdSpecDetailDAO"
 */
public class WorkPmStdSpecDetailServiceImpl implements WorkPmStdSpecDetailService
{
    private WorkPmStdSpecDetailDAO workPmStdSpecDetailDAO = null;
    
    public WorkPmStdSpecDetailDAO getWorkPmStdSpecDetailDAO() {
		return workPmStdSpecDetailDAO;
	}

	public void setWorkPmStdSpecDetailDAO(WorkPmStdSpecDetailDAO workPmStdSpecDetailDAO) {
		this.workPmStdSpecDetailDAO = workPmStdSpecDetailDAO;
	}

	public WorkPmStdSpecDetailDTO findDetail(String equipId, String eqSpecId, String compNo)throws Exception
    {
        return workPmStdSpecDetailDAO.findDetail(equipId, eqSpecId, compNo);
    }
    
	public int updateDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO) throws Exception
    {        
        return workPmStdSpecDetailDAO.updateDetail(workPmStdSpecDetailDTO, maStdPointCommonDTO);
    }
	public int insertDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO) throws Exception
    {        
        return workPmStdSpecDetailDAO.insertDetail( workPmStdSpecDetailDTO, maStdPointCommonDTO);
    }
}
