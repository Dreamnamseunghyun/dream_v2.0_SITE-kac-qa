package dream.mgr.ptt.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;
import dream.mgr.ptt.form.MgrPttSubDetailForm;
import dream.mgr.ptt.service.MgrPttSubDetailService;

/**
 * 파티션관리 파티션테이블 자격
 * @author  kim21017
 * @version $Id: MgrPttSubDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/mgrPttSubDetail" name="mgrPttSubDetailForm"
 *                input="/dream/mgr/ptt/mgrPttSubDetail.jsp" scope="request"
 *                validate="false"
 */
public class MgrPttSubDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MGR_PTT_SUB_DETAIL_INIT 		= 1001;
    /** 입력 */
    public static final int MGR_PTT_SUB_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int MGR_PTT_SUB_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MgrPttSubDetailForm mgrPttSubDetailForm = (MgrPttSubDetailForm) form;
        switch (mgrPttSubDetailForm.getStrutsAction())
        {
            case MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, mgrPttSubDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_UPDATE:
            	updateDetail(mgrPttSubDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_INPUT:
            	insertDetail(mgrPttSubDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 상세 조회
     * @author kim2107
     * @version $Id: MgrPttSubDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param mgrPttSubDetailForm
     */
    private void findDetail(HttpServletRequest request, MgrPttSubDetailForm mgrPttSubDetailForm)throws Exception 
    {   
    	MgrPttSubDetailService mgrPttSubDetailService = (MgrPttSubDetailService)getBean("mgrPttSubDetailService");

        String tablePttSubId = mgrPttSubDetailForm.getMgrPttSubListDTO().getTablePttSubId();
        
        // 조회된 상세 부분
        MgrPttSubDetailDTO mgrPttSubDetailDTO = mgrPttSubDetailService.findDetail(tablePttSubId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        mgrPttSubDetailForm.setMgrPttSubDetailDTO(mgrPttSubDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MgrPttSubDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailForm
     * @param request
     */
    private void updateDetail(MgrPttSubDetailForm mgrPttSubDetailForm, HttpServletRequest request) throws Exception
    {
    	MgrPttSubDetailService mgrPttSubDetailService = (MgrPttSubDetailService)getBean("mgrPttSubDetailService");
        
        MgrPttSubDetailDTO mgrPttSubDetailDTO = mgrPttSubDetailForm.getMgrPttSubDetailDTO();
        MgrPttCommonDTO mgrPttCommonDTO = mgrPttSubDetailForm.getMgrPttCommonDTO();
        mgrPttSubDetailDTO.setEnterBy(getUser(request).getUserId());
        mgrPttCommonDTO.setCompNo(getUser(request).getCompNo());
        
        mgrPttSubDetailService.updateDetail(mgrPttSubDetailDTO,mgrPttCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MgrPttSubDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailForm
     * @param request
     */
    private void insertDetail(MgrPttSubDetailForm mgrPttSubDetailForm, HttpServletRequest request) throws Exception
    {
    	MgrPttSubDetailService mgrPttSubDetailService = (MgrPttSubDetailService)getBean("mgrPttSubDetailService");
        
        MgrPttSubDetailDTO mgrPttSubDetailDTO = mgrPttSubDetailForm.getMgrPttSubDetailDTO();
        
        MgrPttCommonDTO mgrPttCommonDTO  = mgrPttSubDetailForm.getMgrPttCommonDTO();
        mgrPttSubDetailDTO.setEnterBy(getUser(request).getUserId());
        mgrPttCommonDTO.setCompNo(getUser(request).getCompNo());
        
        mgrPttSubDetailService.insertDetail(mgrPttSubDetailDTO, mgrPttCommonDTO);
        
        setAjaxStatus(request);
    }
}