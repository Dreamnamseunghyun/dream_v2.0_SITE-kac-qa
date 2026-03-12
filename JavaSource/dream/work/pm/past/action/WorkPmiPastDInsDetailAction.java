package dream.work.pm.past.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;
import dream.work.pm.past.form.WorkPmiPastDInsDetailForm;
import dream.work.pm.past.service.WorkPmiPastDInsDetailService;

/**
 * WorkPmiPastDIns Page - Detail Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmiPastDInsDetail" name="workPmiPastDInsDetailForm"
 *                input="/dream/work/pmi/past/workPmiPastDInsDetail.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiPastDInsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT                 = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiPastDInsDetailForm workPmiPastDInsDetailForm = (WorkPmiPastDInsDetailForm) form;
        
        switch (workPmiPastDInsDetailForm.getStrutsAction())
        {
            case WorkPmiPastDInsDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workPmiPastDInsDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsDetailForm workPmiPastDInsDetailForm) throws Exception 
    {   
        WorkPmiPastDInsDetailService workPmiPastDInsDetailService = (WorkPmiPastDInsDetailService)getBean("workPmiPastDInsDetailService");
        
        WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = workPmiPastDInsDetailForm.getWorkPmiPastDInsCommonDTO(); 

        User user = getUser(request);
        WorkPmiPastDInsDetailDTO workPmiPastDInsDetailDTO = workPmiPastDInsDetailService.findDetail(workPmiPastDInsCommonDTO, user);
        workPmiPastDInsDetailForm.setWorkPmiPastDInsDetailDTO(workPmiPastDInsDetailDTO);
    }
}
