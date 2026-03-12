package enhance.kac.dashboard.edu.work.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.edu.work.dto.DbEduWorkDTO;
import enhance.kac.dashboard.edu.work.form.DbEduWorkForm;
import enhance.kac.dashboard.edu.work.service.DbEduWorkService;


/**
 * 대시보드 - 유지보수자 현황
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbEduWork" name="dbEduWorkForm"
 *                input="/enhance/kac/dashboard/edu/work/dbEduWork.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbEduWork" path="/enhance/kac/dashboard/edu/work/dbEduWork.jsp"
 *                        redirect="false"
 */
public class DbEduWorkAction extends AuthAction
{
	 /** 조회 */
    public static final int DB_EDU_WORK_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbEduWorkForm dbEduWorkForm = (DbEduWorkForm) form;

        switch (dbEduWorkForm.getStrutsAction())
        {
        	case DbEduWorkAction.DB_EDU_WORK_FIND:
        		findData(request, response, dbEduWorkForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findData(HttpServletRequest request, HttpServletResponse response, DbEduWorkForm dbEduWorkForm) throws Exception
    {
    	DbEduWorkService dbEduWorkService = (DbEduWorkService) getBean("dbEduWorkService", request);        

    	DbEduWorkDTO dbEduWorkDTO = dbEduWorkForm.getDbEduWorkDTO();
    	String[][] resultList = dbEduWorkService.findData(dbEduWorkDTO,getUser(request));
    	
    	setAjaxData(request, resultList);
	}
}
