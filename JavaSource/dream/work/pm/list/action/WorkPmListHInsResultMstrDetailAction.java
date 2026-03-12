package dream.work.pm.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrDetailDTO;
import dream.work.pm.list.form.WorkPmListHInsResultMstrDetailForm;
import dream.work.pm.list.service.WorkPmListHInsResultMstrDetailService;

/**
 * WorkPmListHInsResultMstr Page - Detail Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrDetailAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmListHInsResultMstrDetail" name="workPmListHInsResultMstrDetailForm"
 *                input="/dream/work/pm/list/ins/workPmListHInsResultMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmListHInsResultMstrDetail" path="/dream/work/pm/list/ins/workPmListHInsResultMstrDetail.jsp"
 *                        redirect="false"
 */
public class WorkPmListHInsResultMstrDetailAction extends AuthAction
{
  //일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT                 = 1001;
    /** 저장 */
    public static final int DETAIL_INPUT                = 1002;
    /** 수정 */
    public static final int DETAIL_UPDATE               = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmListHInsResultMstrDetailForm workPmListHInsResultMstrDetailForm = (WorkPmListHInsResultMstrDetailForm) form;
        
        switch (workPmListHInsResultMstrDetailForm.getStrutsAction())
        {
            case WorkPmListHInsResultMstrDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workPmListHInsResultMstrDetailForm);
                returnActionForward = mapping.findForward("workPmListHInsResultMstrDetail");
                break;
            case WorkPmListHInsResultMstrDetailAction.DETAIL_INPUT:
                insertDetail(request, response, workPmListHInsResultMstrDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkPmListHInsResultMstrDetailAction.DETAIL_UPDATE:
                updateDetail(request, response, workPmListHInsResultMstrDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("workPmListHInsResultMstrDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * FIND DETAIL
     * @param request
     * @param response
     * @param workPmListHInsResultMstrDetailForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkPmListHInsResultMstrDetailForm workPmListHInsResultMstrDetailForm) throws Exception 
    {   
        WorkPmListHInsResultMstrDetailService workPmListHInsResultMstrDetailService = (WorkPmListHInsResultMstrDetailService)getBean("workPmListHInsResultMstrDetailService");
        
        WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO = workPmListHInsResultMstrDetailForm.getWorkPmListHInsResultMstrCommonDTO(); 

        User user = getUser(request);
        WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO = workPmListHInsResultMstrDetailService.findDetail(workPmListHInsResultMstrCommonDTO, user);
        workPmListHInsResultMstrDetailForm.setWorkPmListHInsResultMstrDetailDTO(workPmListHInsResultMstrDetailDTO);
    }

    /**
     * INSERT DETAIL
     * @param request
     * @param response
     * @param workPmListHInsResultMstrDetailForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, WorkPmListHInsResultMstrDetailForm workPmListHInsResultMstrDetailForm) throws Exception
    {
        WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO = workPmListHInsResultMstrDetailForm.getWorkPmListHInsResultMstrCommonDTO();
        WorkPmListHInsResultMstrDetailService workPmListHInsResultMstrDetailService = (WorkPmListHInsResultMstrDetailService)getBean("workPmListHInsResultMstrDetailService");
        WorkPmListHInsResultMstrDetailDTO  workPmListHInsResultMstrDetailDTO = workPmListHInsResultMstrDetailForm.getWorkPmListHInsResultMstrDetailDTO(); 
        
        User user = getUser(request);
        workPmListHInsResultMstrDetailService.insertDetail(workPmListHInsResultMstrCommonDTO, workPmListHInsResultMstrDetailDTO, user);
        setAjaxStatus(request);
    }

    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param workPmListHInsResultMstrDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, WorkPmListHInsResultMstrDetailForm workPmListHInsResultMstrDetailForm) throws Exception
    {
        WorkPmListHInsResultMstrDetailService workPmListHInsResultMstrDetailService = (WorkPmListHInsResultMstrDetailService)getBean("workPmListHInsResultMstrDetailService");
        WorkPmListHInsResultMstrDetailDTO  workPmListHInsResultMstrDetailDTO = workPmListHInsResultMstrDetailForm.getWorkPmListHInsResultMstrDetailDTO();
        
        User user = getUser(request);
        workPmListHInsResultMstrDetailService.updateDetail(workPmListHInsResultMstrDetailDTO, user);
        setAjaxStatus(request);
    }

}
