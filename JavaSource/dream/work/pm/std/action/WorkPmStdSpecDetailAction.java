package dream.work.pm.std.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;
import dream.work.pm.std.form.WorkPmStdSpecDetailForm;
import dream.work.pm.std.service.WorkPmStdSpecDetailService;


/**
 * 설비제원(스펙)
 * @author  kim21017
 * @version $Id: WorkPmStdSpecDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workPmStdSpecDetail" name="workPmStdSpecDetailForm"
 *                input="/dream/work/pm/std/workPmStdSpecDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmStdSpecDetail" path="/dream/work/pm/std/workPmStdSpecDetail.jsp"
 *                        redirect="false"
 */
public class WorkPmStdSpecDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_SPEC_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_MSTR_SPEC_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_SPEC_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmStdSpecDetailForm workPmStdSpecDetailForm = (WorkPmStdSpecDetailForm) form;
        switch (workPmStdSpecDetailForm.getStrutsAction())
        {
            case WorkPmStdSpecDetailAction.EQ_MSTR_SPEC_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workPmStdSpecDetailForm);
                returnActionForward = mapping.findForward("workPmStdSpecDetail");
                break;
            case WorkPmStdSpecDetailAction.EQ_MSTR_SPEC_DETAIL_UPDATE:
            	updateDetail(workPmStdSpecDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmStdSpecDetailAction.EQ_MSTR_SPEC_DETAIL_INPUT:
            	insertDetail(workPmStdSpecDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workPmStdSpecDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: WorkPmStdSpecDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmStdSpecDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkPmStdSpecDetailForm workPmStdSpecDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkPmStdSpecDetailService workPmStdSpecDetailService = (WorkPmStdSpecDetailService)getBean("workPmStdSpecDetailService");

    	// 설비Id 구함
        String equipId = workPmStdSpecDetailForm.getMaStdPointCommonDTO().getStWrkId();
        // 제원id 구함
        String eqSpecId = workPmStdSpecDetailForm.getWorkPmStdSpecListDTO().getStdeqSpecId();
        
        // 조회된 상세 부분
        WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO = workPmStdSpecDetailService.findDetail(equipId, eqSpecId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        workPmStdSpecDetailForm.setWorkPmStdSpecDetailDTO(workPmStdSpecDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkPmStdSpecDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailForm
     * @param request
     */
    private void updateDetail(WorkPmStdSpecDetailForm workPmStdSpecDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmStdSpecDetailService workPmStdSpecDetailService = (WorkPmStdSpecDetailService) getBean("workPmStdSpecDetailService");
        
        WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO = workPmStdSpecDetailForm.getWorkPmStdSpecDetailDTO();
        MaStdPointCommonDTO workPmStdCommonDTO = workPmStdSpecDetailForm.getMaStdPointCommonDTO();
        workPmStdSpecDetailDTO.setEnterBy(getUser(request).getUserId());
        workPmStdCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workPmStdSpecDetailService.updateDetail(workPmStdSpecDetailDTO,workPmStdCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkPmStdSpecDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailForm
     * @param request
     */
    private void insertDetail(WorkPmStdSpecDetailForm workPmStdSpecDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmStdSpecDetailService workPmStdSpecDetailService = (WorkPmStdSpecDetailService) getBean("workPmStdSpecDetailService");
        
        WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO = workPmStdSpecDetailForm.getWorkPmStdSpecDetailDTO();
        
        MaStdPointCommonDTO workPmStdCommonDTO = workPmStdSpecDetailForm.getMaStdPointCommonDTO();
        workPmStdSpecDetailDTO.setEnterBy(getUser(request).getUserId());
        workPmStdCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workPmStdSpecDetailService.insertDetail(workPmStdSpecDetailDTO, workPmStdCommonDTO);
        
        setAjaxStatus(request);
    }
}