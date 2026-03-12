package dream.mgr.ptt.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;
import dream.mgr.ptt.form.MgrPttDetailForm;
import dream.mgr.ptt.form.MgrPttSubDetailForm;
import dream.mgr.ptt.service.MgrPttDetailService;
import dream.mgr.ptt.service.MgrPttSubDetailService;

/**
 * 파티션관리 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/mgrPttDetail" name="mgrPttDetailForm"
 *                input="/dream/mgr/ptt/mgrPttDetail.jsp" scope="request"
 *                validate="false"
 */
public class MgrPttDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MGR_PTT_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int MGR_PTT_DETAIL_UPDATE 		= 1002;
    /** 적용 */
    public static final int MGR_PTT_DETAIL_APPLY 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MgrPttDetailForm mgrPttDetailForm = (MgrPttDetailForm) form;
        
        switch (mgrPttDetailForm.getStrutsAction())
        {
            case MgrPttDetailAction.MGR_PTT_DETAIL_INIT:
                this.findDetail(request, mgrPttDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MgrPttDetailAction.MGR_PTT_DETAIL_UPDATE:
            	updateDetail(mgrPttDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MgrPttDetailAction.MGR_PTT_DETAIL_APPLY:
            	applyDetail(mgrPttDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 사원 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param mgrPttDetailForm
     */
    private void findDetail(HttpServletRequest request, MgrPttDetailForm mgrPttDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MgrPttDetailService mgrPttDetailService = (MgrPttDetailService)getBean("mgrPttDetailService");

        // 조회된 상세 부분
        MgrPttDetailDTO mgrPttDetailDTO = mgrPttDetailService.findDetail(mgrPttDetailForm, getUser(request));
        
        // 조회된 상세  셋팅한다.
        mgrPttDetailForm.setMgrPttDetailDTO(mgrPttDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MgrPttDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailForm
     * @param request
     */
    private void updateDetail(MgrPttDetailForm mgrPttDetailForm, HttpServletRequest request) throws Exception
    {
    	MgrPttDetailService mgrPttDetailService = (MgrPttDetailService)getBean("mgrPttDetailService");
        
        MgrPttDetailDTO mgrPttDetailDTO = mgrPttDetailForm.getMgrPttDetailDTO();
        MgrPttCommonDTO mgrPttCommonDTO = mgrPttDetailForm.getMgrPttCommonDTO();
        mgrPttDetailDTO.setEnterBy(getUser(request).getUserId());
        mgrPttCommonDTO.setCompNo(getUser(request).getCompNo());
        
        mgrPttDetailService.updateDetail(mgrPttDetailDTO,mgrPttCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail apply
     * @author  kim21017
     * @version $Id: MgrPttDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailForm
     * @param request
     */
    private void applyDetail(MgrPttDetailForm mgrPttDetailForm, HttpServletRequest request) throws Exception
    {
    	MgrPttDetailService mgrPttDetailService = (MgrPttDetailService)getBean("mgrPttDetailService");
        
        MgrPttDetailDTO mgrPttDetailDTO = mgrPttDetailForm.getMgrPttDetailDTO();
        MgrPttCommonDTO mgrPttCommonDTO = mgrPttDetailForm.getMgrPttCommonDTO();
        mgrPttDetailDTO.setEnterBy(getUser(request).getUserId());
        mgrPttCommonDTO.setCompNo(getUser(request).getCompNo());
        
        mgrPttDetailService.applyDetail(mgrPttDetailDTO,mgrPttCommonDTO);
        
        setAjaxStatus(request);
    }
}