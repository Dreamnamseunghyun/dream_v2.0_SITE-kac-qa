package enhance.kac.edu.trplan.routine.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineDetailDTO;
import enhance.kac.edu.trplan.routine.form.EduTrplanRoutineDetailForm;
import enhance.kac.edu.trplan.routine.service.EduTrplanRoutineDetailService;


/**
 * 정기교육훈련 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrplanRoutineDetail" name="eduTrplanRoutineDetailForm"
 *                input="/enhance/kac/edu/trplan/routine/eduTrplanRoutineDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduTrplanRoutineDetail" path="/enhance/kac/edu/trplan/routine/eduTrplanRoutineDetail.jsp"
 *                        redirect="false"
 */
public class EduTrplanRoutineDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_DETAIL_INIT         = 1001;
   /** 수정 */
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanRoutineDetailForm eduTrplanRoutineDetailForm = (EduTrplanRoutineDetailForm) form;
        
        switch (eduTrplanRoutineDetailForm.getStrutsAction())
        {
            case EduTrplanRoutineDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrplanRoutineDetailForm);
                returnActionForward = mapping.findForward("eduTrplanRoutineDetail");
                break;
           case EduTrplanRoutineDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduTrplanRoutineDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduTrplanRoutineDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 정기교육훈련 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduTrplanRoutineDetailForm
     */
    private void findDetail(HttpServletRequest request, EduTrplanRoutineDetailForm eduTrplanRoutineDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduTrplanRoutineDetailService eduTrplanRoutineDetailService = (EduTrplanRoutineDetailService)getBean("eduTrplanRoutineDetailService");
    	
    	EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO = eduTrplanRoutineDetailForm.getEduTrplanRoutineCommonDTO();
    	
    	eduTrplanRoutineCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        // 조회된 상세 부분
        EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO = eduTrplanRoutineDetailService.findDetail(eduTrplanRoutineCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduTrplanRoutineDetailForm.setEduTrplanRoutineDetailDTO(eduTrplanRoutineDetailDTO);
    }
  
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineDetailForm
     * @param request
     */
    private void updateDetail(EduTrplanRoutineDetailForm eduTrplanRoutineDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanRoutineDetailService eduTrplanRoutineDetailService = (EduTrplanRoutineDetailService) getBean("eduTrplanRoutineDetailService");
        
    	EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO = eduTrplanRoutineDetailForm.getEduTrplanRoutineDetailDTO();
        
        eduTrplanRoutineDetailDTO.setEnterBy(getUser(request).getUserId());
        eduTrplanRoutineDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduTrplanRoutineDetailService.updateDetail(eduTrplanRoutineDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}