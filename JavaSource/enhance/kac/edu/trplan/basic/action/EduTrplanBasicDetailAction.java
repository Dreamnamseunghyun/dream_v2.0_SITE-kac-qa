package enhance.kac.edu.trplan.basic.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;
import enhance.kac.edu.trplan.basic.form.EduTrplanBasicDetailForm;
import enhance.kac.edu.trplan.basic.service.EduTrplanBasicDetailService;


/**
 * 초기교육훈련 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrplanBasicDetail" name="eduTrplanBasicDetailForm"
 *                input="/enhance/kac/edu/trplan/basic/eduTrplanBasicDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduTrplanBasicDetail" path="/enhance/kac/edu/trplan/basic/eduTrplanBasicDetail.jsp"
 *                        redirect="false"
 */
public class EduTrplanBasicDetailAction extends AuthAction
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
        EduTrplanBasicDetailForm eduTrplanBasicDetailForm = (EduTrplanBasicDetailForm) form;
        
        switch (eduTrplanBasicDetailForm.getStrutsAction())
        {
            case EduTrplanBasicDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrplanBasicDetailForm);
                returnActionForward = mapping.findForward("eduTrplanBasicDetail");
                break;
            case EduTrplanBasicDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduTrplanBasicDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduTrplanBasicDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 초기교육훈련 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduTrplanBasicDetailForm
     */
    private void findDetail(HttpServletRequest request, EduTrplanBasicDetailForm eduTrplanBasicDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduTrplanBasicDetailService eduTrplanBasicDetailService = (EduTrplanBasicDetailService)getBean("eduTrplanBasicDetailService");
    	
    	EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO = eduTrplanBasicDetailForm.getEduTrplanBasicCommonDTO();
    	
    	eduTrplanBasicCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        // 조회된 상세 부분
        EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO = eduTrplanBasicDetailService.findDetail(eduTrplanBasicCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduTrplanBasicDetailForm.setEduTrplanBasicDetailDTO(eduTrplanBasicDetailDTO);
    }
   
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicDetailForm
     * @param request
     */
    private void updateDetail(EduTrplanBasicDetailForm eduTrplanBasicDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanBasicDetailService eduTrplanBasicDetailService = (EduTrplanBasicDetailService) getBean("eduTrplanBasicDetailService");
        
    	EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO = eduTrplanBasicDetailForm.getEduTrplanBasicDetailDTO();
        
        eduTrplanBasicDetailDTO.setEnterBy(getUser(request).getUserId());
        eduTrplanBasicDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduTrplanBasicDetailService.updateDetail(eduTrplanBasicDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}