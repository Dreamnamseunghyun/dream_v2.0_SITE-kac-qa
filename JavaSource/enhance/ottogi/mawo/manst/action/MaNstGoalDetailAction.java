package enhance.ottogi.mawo.manst.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;
import enhance.ottogi.mawo.manst.form.MaNstGoalDetailForm;
import enhance.ottogi.mawo.manst.service.MaNstGoalDetailService;

/**
 * 무정지목표율 - 상세
 * 
 * @author kim2107
 * @version $Id: MaNstGoalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maNstGoalDetail" name="maNstGoalDetailForm"
 *                input="/enhance/ottogi/mawo/manst/maNstGoalDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maNstGoalDetail" path="/enhance/ottogi/mawo/manst/maNstGoalDetail.jsp"
 *                        redirect="false"
 */
public class MaNstGoalDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int NST_GOAL_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int NST_GOAL_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int NST_GOAL_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaNstGoalDetailForm maNstGoalDetailForm = (MaNstGoalDetailForm) form;
        
        switch (maNstGoalDetailForm.getStrutsAction())
        {
            case MaNstGoalDetailAction.NST_GOAL_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maNstGoalDetailForm);
                returnActionForward = mapping.findForward("maNstGoalDetail");
                break;
            case MaNstGoalDetailAction.NST_GOAL_DETAIL_INPUT:
            	insertDetail(maNstGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaNstGoalDetailAction.NST_GOAL_DETAIL_UPDATE:
            	updateDetail(maNstGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maNstGoalDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비위치 상세 조회
     * @author kim2107
     * @version $Id: MaNstGoalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstGoalDetailForm
     */
    private void findDetail(HttpServletRequest request, MaNstGoalDetailForm maNstGoalDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaNstGoalDetailService maNstGoalDetailService = (MaNstGoalDetailService)getBean("maNstGoalDetailService");
        
        // 조회된 상세 부분
        MaNstGoalDetailDTO maNstGoalDetailDTO = maNstGoalDetailService.findDetail(maNstGoalDetailForm.getMaNstGoalCommonDTO(),getUser(request));
        
        // 조회된 상세  셋팅한다.
        maNstGoalDetailForm.setMaNstGoalDetailDTO(maNstGoalDetailDTO);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaNstGoalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailForm
     * @param request
     */
    private void insertDetail(MaNstGoalDetailForm maNstGoalDetailForm, HttpServletRequest request) throws Exception
    {
        MaNstGoalDetailService maNstGoalDetailService = (MaNstGoalDetailService) getBean("maNstGoalDetailService");
        
        MaNstGoalDetailDTO maNstGoalDetailDTO = maNstGoalDetailForm.getMaNstGoalDetailDTO();
        
        maNstGoalDetailDTO.setEnterBy(getUser(request).getUserId());
        maNstGoalDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maNstGoalDetailService.insertDetail(maNstGoalDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaNstGoalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailForm
     * @param request
     */
    private void updateDetail(MaNstGoalDetailForm maNstGoalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaNstGoalDetailService maNstGoalDetailService = (MaNstGoalDetailService) getBean("maNstGoalDetailService");
        
        MaNstGoalDetailDTO maNstGoalDetailDTO = maNstGoalDetailForm.getMaNstGoalDetailDTO();
        
        maNstGoalDetailDTO.setEnterBy(getUser(request).getUserId());
        maNstGoalDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maNstGoalDetailService.updateDetail(maNstGoalDetailDTO);
        
        setAjaxStatus(request);
    }
}