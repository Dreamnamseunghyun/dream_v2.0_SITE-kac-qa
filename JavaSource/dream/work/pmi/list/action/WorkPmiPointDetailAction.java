package dream.work.pmi.list.action;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;
import dream.work.pmi.list.form.WorkPmiPointDetailForm;
import dream.work.pmi.list.service.WorkPmiPointDetailService;

/**
 * 점검작업 점검
 * @author  kim21017
 * @version $Id: WorkPmiPointDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workPmiPointDetail" name="workPmiPointDetailForm"
 *                input="/dream/work/pmi/list/workPmiPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmiPointDetail" path="/dream/work/pmi/list/workPmiPointDetail.jsp"
 *                        redirect="false"
 */
public class WorkPmiPointDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WORK_PMI_POINT_DETAIL_INIT 		= 8001;
    /** 수정 */
    public static final int WORK_PMI_POINT_DETAIL_UPDATE 	= 6002;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiPointDetailForm workPmiPointDetailForm = (WorkPmiPointDetailForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") workPmiPointDetailForm.setStrutsAction(Integer.parseInt(strutsAction));
        
        switch (workPmiPointDetailForm.getStrutsAction())
        {
            case WorkPmiPointDetailAction.WORK_PMI_POINT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workPmiPointDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case WorkPmiPointDetailAction.WORK_PMI_POINT_DETAIL_UPDATE:
            	updateDetail(workPmiPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 작업결과-검사항목 상세 조회
     * @author kim2107
     * @version $Id: WorkPmiPointDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmiPointDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkPmiPointDetailForm workPmiPointDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkPmiPointDetailService workPmiPointDetailService = (WorkPmiPointDetailService)getBean("workPmiPointDetailService");

    	// 작업결과Id 구함
        String pminslistId = workPmiPointDetailForm.getWorkPmiCommonDTO().getPminslistId();
        // 넘겨진 점검항목id 구함
        String pmInsPointId = workPmiPointDetailForm.getWorkPmiPointListDTO().getPmInsPointId();
        // 넘겨진 점검항목id 구함
        String pmPointId = workPmiPointDetailForm.getWorkPmiPointListDTO().getPmPointId();
        
        // 조회된 상세 부분
        WorkPmiPointDetailDTO workPmiPointDetailDTO = workPmiPointDetailService.findDetail(pminslistId, pmInsPointId, pmPointId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        workPmiPointDetailForm.setWorkPmiPointDetailDTO(workPmiPointDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkPmiPointDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiPointDetailForm
     * @param request
     */
    private void updateDetail(WorkPmiPointDetailForm workPmiPointDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmiPointDetailService workPmiPointDetailService = (WorkPmiPointDetailService) getBean("workPmiPointDetailService");
        
        WorkPmiPointDetailDTO workPmiPointDetailDTO = workPmiPointDetailForm.getWorkPmiPointDetailDTO();
        WorkPmiCommonDTO workPmiCommonDTO = workPmiPointDetailForm.getWorkPmiCommonDTO();
        workPmiPointDetailDTO.setEnterBy(getUser(request).getUserId());
        workPmiCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workPmiPointDetailService.updateDetail(workPmiPointDetailDTO,workPmiCommonDTO);
        
        setAjaxStatus(request);
    }
}