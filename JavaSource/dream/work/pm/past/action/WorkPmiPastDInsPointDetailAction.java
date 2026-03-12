package dream.work.pm.past.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsPointDetailDTO;
import dream.work.pm.past.form.WorkPmiPastDInsPointDetailForm;
import dream.work.pm.past.service.WorkPmiPastDInsPointDetailService;

/**
 * WorkPmiPastDInsPoint Page - Detail Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointDetailAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmiPastDInsPointDetail" name="workPmiPastDInsPointDetailForm"
 *                input="/dream/work/pmi/past/workPmiPastDInsPointDetail.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiPastDInsPointDetailAction extends AuthAction
{
  //일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT                 = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiPastDInsPointDetailForm workPmiPastDInsPointDetailForm = (WorkPmiPastDInsPointDetailForm) form;
        
        switch (workPmiPastDInsPointDetailForm.getStrutsAction())
        {
            case WorkPmiPastDInsPointDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workPmiPastDInsPointDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsPointDetailForm workPmiPastDInsPointDetailForm) throws Exception 
    {   
        WorkPmiPastDInsPointDetailService workPmiPastDInsPointDetailService = (WorkPmiPastDInsPointDetailService)getBean("workPmiPastDInsPointDetailService");
        
        WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = workPmiPastDInsPointDetailForm.getWorkPmiPastDInsCommonDTO(); 

        User user = getUser(request);
        WorkPmiPastDInsPointDetailDTO workPmiPastDInsPointDetailDTO = workPmiPastDInsPointDetailService.findDetail(workPmiPastDInsCommonDTO, user);
        workPmiPastDInsPointDetailForm.setWorkPmiPastDInsPointDetailDTO(workPmiPastDInsPointDetailDTO);
    }
}
