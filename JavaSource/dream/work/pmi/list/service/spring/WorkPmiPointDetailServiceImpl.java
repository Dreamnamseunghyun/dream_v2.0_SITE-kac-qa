package dream.work.pmi.list.service.spring;

import common.bean.User;
import dream.work.pmi.list.dao.WorkPmiPointDetailDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;
import dream.work.pmi.list.service.WorkPmiPointDetailService;

/**
 * 점검작업 점검
 * @author kim2107
 * @version $Id: WorkPmiPointDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPointDetailServiceTarget"
 * @spring.txbn id="workPmiPointDetailService"
 * @spring.property name="workPmiPointDetailDAO" ref="workPmiPointDetailDAO"
 */
public class WorkPmiPointDetailServiceImpl implements WorkPmiPointDetailService
{
    private WorkPmiPointDetailDAO workPmiPointDetailDAO = null;
    
    public WorkPmiPointDetailDAO getWorkPmiPointDetailDAO() {
		return workPmiPointDetailDAO;
	}

	public void setWorkPmiPointDetailDAO(WorkPmiPointDetailDAO workPmiPointDetailDAO) {
		this.workPmiPointDetailDAO = workPmiPointDetailDAO;
	}

	public WorkPmiPointDetailDTO findDetail(String pminslistId, String pmInsPointId, String pmPointId, User user)throws Exception
    {
        return workPmiPointDetailDAO.findDetail(pminslistId, pmInsPointId, pmPointId, user);
    }
    
	public int updateDetail(WorkPmiPointDetailDTO workPmiPointDetailDTO, WorkPmiCommonDTO workPmiCommonDTO) throws Exception
    {        
		int rtnValue = 0;
		boolean inputFlag = false;
		
		if("".equals(workPmiPointDetailDTO.getPmInsPointId()) || workPmiPointDetailDTO.getPmInsPointId() == null )
		{
			workPmiPointDetailDTO.setPmInsPointId(workPmiPointDetailDAO.getNextSequence("SQAPMINSPOINT_ID"));
			inputFlag = true;
		}
		
		rtnValue += workPmiPointDetailDAO.updateDetail(workPmiPointDetailDTO, workPmiCommonDTO, inputFlag);
		if("BD".equals(workPmiPointDetailDTO.getPmPointRsltStatus())){
			rtnValue += workPmiPointDetailDAO.mergeNgPoint(workPmiPointDetailDTO, workPmiCommonDTO);
			return rtnValue;
		}else{
			rtnValue += workPmiPointDetailDAO.deleteNgPoint(workPmiPointDetailDTO, workPmiCommonDTO);
			return rtnValue;
		}
    }
}
