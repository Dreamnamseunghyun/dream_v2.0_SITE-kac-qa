package dream.work.pmi.func.service.spring;

import common.bean.User;
import dream.work.pmi.func.dao.WorkPmiFuncUserDetailDAO;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;
import dream.work.pmi.func.form.WorkPmiFuncUserDetailForm;
import dream.work.pmi.func.service.WorkPmiFuncUserDetailService;

/**
 * WorkPmiFuncUser Page - Detail Service implements
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workPmiFuncUserDetailServiceTarget"
 * @spring.txbn id="workPmiFuncUserDetailService"
 * @spring.property name="workPmiFuncUserDetailDAO" ref="workPmiFuncUserDetailDAO"
 */
public class WorkPmiFuncUserDetailServiceImpl implements WorkPmiFuncUserDetailService
{
    private WorkPmiFuncUserDetailDAO workPmiFuncUserDetailDAO = null;
    
    public WorkPmiFuncUserDetailDAO getWorkPmiFuncUserDetailDAO() {
    	return workPmiFuncUserDetailDAO;
    }
    
    public void setWorkPmiFuncUserDetailDAO(WorkPmiFuncUserDetailDAO workPmiFuncUserDetailDAO) {
    	this.workPmiFuncUserDetailDAO = workPmiFuncUserDetailDAO;
    }
    
    
	public WorkPmiFuncUserDetailDTO findWorkPmiFuncUserDetail(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception
    {
    	return workPmiFuncUserDetailDAO.findWorkPmiFuncUserDetail(workPmiFuncUserCommonDTO, user);
    }
    
    public int insertWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception
    {
    	return workPmiFuncUserDetailDAO.insertWorkPmiFuncUserDetail(workPmiFuncUserDetailDTO, user);
    }
    
    public int updateWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception
    {
    	 return workPmiFuncUserDetailDAO.updateWorkPmiFuncUserDetail(workPmiFuncUserDetailDTO, user);
    }
    public String[][] valEqloc(WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm, User user) throws Exception
    {
    	return workPmiFuncUserDetailDAO.valEqloc(workPmiFuncUserDetailForm.getWorkPmiFuncUserDetailDTO(), user);
    }
}
