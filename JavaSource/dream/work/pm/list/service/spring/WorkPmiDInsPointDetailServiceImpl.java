package dream.work.pm.list.service.spring;

import common.bean.User;
import dream.work.pm.list.dao.WorkPmiDInsPointDetailDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsPointDetailDTO;
import dream.work.pm.list.service.WorkPmiDInsPointDetailService;

/**
 * WorkPmiDInsPoint Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDInsPointDetailServiceTarget"
 * @spring.txbn id="workPmiDInsPointDetailService"
 * @spring.property name="workPmiDInsPointDetailDAO" ref="workPmiDInsPointDetailDAO"
 */
public class WorkPmiDInsPointDetailServiceImpl implements WorkPmiDInsPointDetailService
{
    private WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO = null;
    
    public WorkPmiDInsPointDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {
        return workPmiDInsPointDetailDAO.findDetail(workPmiDInsCommonDTO, user);
    }
    
    public int insertDetail(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user) throws Exception
    {
         return workPmiDInsPointDetailDAO.insertDetail(workPmiDInsPointDetailDTO, user);
    }
    
    public int updateDetail(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user) throws Exception
    {
    	int rtnValue = 0;
    	
        String id = "";
        
        id = workPmiDInsPointDetailDAO.getId(workPmiDInsPointDetailDTO, user);
        
        workPmiDInsPointDetailDTO.setEqAsmbId(id);
        
        rtnValue+=workPmiDInsPointDetailDAO.updateDetail(workPmiDInsPointDetailDTO, user);
        if("BD".equals(workPmiDInsPointDetailDTO.getPmPointRsltStatusId())){
        	rtnValue+=workPmiDInsPointDetailDAO.mergeNgPoint(workPmiDInsPointDetailDTO, user);
        }else{
        	rtnValue+=workPmiDInsPointDetailDAO.deleteNgPoint(workPmiDInsPointDetailDTO, user);
        }
         return rtnValue;
    }

    public WorkPmiDInsPointDetailDAO getWorkPmiDInsPointDetailDAO() {
        return workPmiDInsPointDetailDAO;
    }

    public void setWorkPmiDInsPointDetailDAO(WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO) {
        this.workPmiDInsPointDetailDAO = workPmiDInsPointDetailDAO;
    }
    
    public String getId(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user) throws Exception
    {
        return workPmiDInsPointDetailDAO.getId(workPmiDInsPointDetailDTO, user);
    }
}
