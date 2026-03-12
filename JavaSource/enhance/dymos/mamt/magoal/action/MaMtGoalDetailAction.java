package enhance.dymos.mamt.magoal.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;
import enhance.dymos.mamt.magoal.form.MaMtGoalDetailForm;
import enhance.dymos.mamt.magoal.service.MaMtGoalDetailService;

/**
 * 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maMtGoalDetail" name="maMtGoalDetailForm"
 *                input="/enhance/dymos/mamt/magoal/maMtGoalDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMtGoalDetail" path="/enhance/dymos/mamt/magoal/maMtGoalDetail.jsp"
 *                        redirect="false"
 */
public class MaMtGoalDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MTGOAL_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int MTGOAL_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int MTGOAL_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMtGoalDetailForm maMtGoalDetailForm = (MaMtGoalDetailForm) form;
        
        switch (maMtGoalDetailForm.getStrutsAction())
        {
            case MaMtGoalDetailAction.MTGOAL_DETAIL_INIT:
                this.findDetail(request, maMtGoalDetailForm);
                returnActionForward = mapping.findForward("maMtGoalDetail");
                break;
            case MaMtGoalDetailAction.MTGOAL_DETAIL_INPUT:
            	insertDetail(maMtGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaMtGoalDetailAction.MTGOAL_DETAIL_UPDATE:
            	updateDetail(maMtGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maMtGoalDetail");
                break;
        }

        return returnActionForward;
    }

    /**
     * 보전자재분류(마스터) 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMtGoalDetailForm
     */
    private void findDetail(HttpServletRequest request, MaMtGoalDetailForm maMtGoalDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaMtGoalDetailService maMtGoalDetailService = (MaMtGoalDetailService)getBean("maMtGoalDetailService");

        // 넘겨진 부서코드 구함
//        String compNo = maMtGoalDetailForm.getMaMtGoalCommonDTO().getCompNo();
//        String partId = maMtGoalDetailForm.getMaMtGoalCommonDTO().getPartId();
        
        // 조회된 상세 부분
        MaMtGoalDetailDTO maMtGoalDetailDTO = maMtGoalDetailService.findDetail(maMtGoalDetailForm.getMaMtGoalCommonDTO(), getUser(request));

        // 조회된 상세  셋팅한다.
        maMtGoalDetailForm.setMaMtGoalDetailDTO(maMtGoalDetailDTO);
    }
    
    
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maMtGoalDetailForm
     * @param request
     */
    private void insertDetail(MaMtGoalDetailForm maMtGoalDetailForm, HttpServletRequest request) throws Exception
    {
        MaMtGoalDetailService maMtGoalDetailService = (MaMtGoalDetailService) getBean("maMtGoalDetailService");
        
        MaMtGoalDetailDTO maMtGoalDetailDTO = maMtGoalDetailForm.getMaMtGoalDetailDTO();
        
        maMtGoalDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maMtGoalDetailService.insertDetail(maMtGoalDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalDetailForm
     * @param request
     */
    private void updateDetail(MaMtGoalDetailForm maMtGoalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMtGoalDetailService maMtGoalDetailService = (MaMtGoalDetailService) getBean("maMtGoalDetailService");
        
        MaMtGoalDetailDTO maMtGoalDetailDTO = maMtGoalDetailForm.getMaMtGoalDetailDTO();
        
        maMtGoalDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maMtGoalDetailService.updateDetail(maMtGoalDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}