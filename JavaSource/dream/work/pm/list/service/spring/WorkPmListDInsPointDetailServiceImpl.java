package dream.work.pm.list.service.spring;

//import common.bean.ResponseDTO;
import common.bean.User;
import dream.work.pm.list.dao.WorkPmListDInsPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListDInsPointDetailDTO;
import dream.work.pm.list.service.WorkPmListDInsPointDetailService;

/**
 * WorkPmListDInsPoint Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmListDInsPointDetailServiceTarget"
 * @spring.txbn id="workPmListDInsPointDetailService"
 * @spring.property name="workPmListDInsPointDetailDAO" ref="workPmListDInsPointDetailDAO"
 */
public class WorkPmListDInsPointDetailServiceImpl implements WorkPmListDInsPointDetailService
{
    private WorkPmListDInsPointDetailDAO workPmListDInsPointDetailDAO = null;
    
    public WorkPmListDInsPointDetailDTO findDetail(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception
    {
        return workPmListDInsPointDetailDAO.findDetail(maPmMstrCommonDTO, user);
    }
    
    public int insertDetail(WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO, User user) throws Exception
    {
         return workPmListDInsPointDetailDAO.insertDetail(workPmListDInsPointDetailDTO, user);
    }
    
    public int updateDetail(WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO, User user) throws Exception
    {
         return workPmListDInsPointDetailDAO.updateDetail(workPmListDInsPointDetailDTO, user);
    }
    public WorkPmListDInsPointDetailDAO getWorkPmListDInsPointDetailDAO() {
        return workPmListDInsPointDetailDAO;
    }

    public void setWorkPmListDInsPointDetailDAO(WorkPmListDInsPointDetailDAO workPmListDInsPointDetailDAO) {
        this.workPmListDInsPointDetailDAO = workPmListDInsPointDetailDAO;
    }   

}
