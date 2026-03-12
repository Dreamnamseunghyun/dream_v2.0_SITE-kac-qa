package dream.part.adj.stktake.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeDetailDTO;
import dream.part.adj.stktake.form.PartAdjStkTakeDetailForm;
import dream.part.adj.stktake.service.PartAdjStkTakeDetailService;

/**
 * 구매신청 - 상세 action
 * 
 * @author kim2107
 * @version $Id: PartAdjStkTakeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/partAdjStkTakeDetail" name="partAdjStkTakeDetailForm"
 *                input="/dream/part/adj/stktake/partAdjStkTakeDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="partAdjStkTakeDetail" path="/dream/part/adj/stktake/partAdjStkTakeDetail.jsp"
 *                        redirect="false"
 */
public class PartAdjStkTakeDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int BUY_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int BUY_DETAIL_INPUT 		= 1003;
    /** 신청완료 */
    public static final int BUY_DETAIL_CONFIRM		= 1004;

    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        PartAdjStkTakeDetailForm partAdjStkTakeDetailForm = (PartAdjStkTakeDetailForm) form;
        
        switch (partAdjStkTakeDetailForm.getStrutsAction())
        {
            case PartAdjStkTakeDetailAction.BUY_DETAIL_INIT:
                this.findDetail(request, partAdjStkTakeDetailForm);
                returnActionForward = mapping.findForward("partAdjStkTakeDetail");
                break;
            case PartAdjStkTakeDetailAction.BUY_DETAIL_UPDATE:
            	updateDetail(partAdjStkTakeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case PartAdjStkTakeDetailAction.BUY_DETAIL_INPUT:
            	insertDetail(partAdjStkTakeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case PartAdjStkTakeDetailAction.BUY_DETAIL_CONFIRM:
            	confirmDetail(partAdjStkTakeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("partAdjStkTakeDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 구매신청 조회
     * @author kim2107
     * @version $Id: PartAdjStkTakeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param partAdjStkTakeDetailForm
     */
    private void findDetail(HttpServletRequest request, PartAdjStkTakeDetailForm partAdjStkTakeDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	PartAdjStkTakeDetailService partAdjStkTakeDetailService = (PartAdjStkTakeDetailService)getBean("partAdjStkTakeDetailService");
    	PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO = partAdjStkTakeDetailForm.getPartAdjStkTakeCommonDTO();
    	partAdjStkTakeCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        PartAdjStkTakeDetailDTO partAdjStkTakeDetailDTO = partAdjStkTakeDetailService.findDetail(partAdjStkTakeCommonDTO,getUser(request));
        
        // 조회된 상세  셋팅한다.
        partAdjStkTakeDetailForm.setPartAdjStkTakeDetailDTO(partAdjStkTakeDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: PartAdjStkTakeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeDetailForm
     * @param request
     */
    private void insertDetail(PartAdjStkTakeDetailForm partAdjStkTakeDetailForm, HttpServletRequest request) throws Exception
    {
    	PartAdjStkTakeDetailService partAdjStkTakeDetailService = (PartAdjStkTakeDetailService) getBean("partAdjStkTakeDetailService");
        
        PartAdjStkTakeDetailDTO partAdjStkTakeDetailDTO = partAdjStkTakeDetailForm.getPartAdjStkTakeDetailDTO();
        partAdjStkTakeDetailDTO.setCompNo(getUser(request).getCompNo());
        
        partAdjStkTakeDetailService.insertDetail(partAdjStkTakeDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: PartAdjStkTakeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeDetailForm
     * @param request
     */
    private void updateDetail(PartAdjStkTakeDetailForm partAdjStkTakeDetailForm, HttpServletRequest request) throws Exception
    {
    	PartAdjStkTakeDetailService partAdjStkTakeDetailService = (PartAdjStkTakeDetailService) getBean("partAdjStkTakeDetailService");
        
        PartAdjStkTakeDetailDTO partAdjStkTakeDetailDTO = partAdjStkTakeDetailForm.getPartAdjStkTakeDetailDTO();
        partAdjStkTakeDetailDTO.setCompNo(getUser(request).getCompNo());
        
        partAdjStkTakeDetailService.updateDetail(partAdjStkTakeDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail confirm
     * @author  kim21017
     * @version $Id: PartAdjStkTakeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeDetailForm
     * @param request
     */
    private void confirmDetail(PartAdjStkTakeDetailForm partAdjStkTakeDetailForm, HttpServletRequest request) throws Exception
    {
    	PartAdjStkTakeDetailService partAdjStkTakeDetailService = (PartAdjStkTakeDetailService) getBean("partAdjStkTakeDetailService");
        
        PartAdjStkTakeDetailDTO partAdjStkTakeDetailDTO = partAdjStkTakeDetailForm.getPartAdjStkTakeDetailDTO();
        PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO = partAdjStkTakeDetailForm.getPartAdjStkTakeCommonDTO();
        partAdjStkTakeDetailDTO.setCompNo(getUser(request).getCompNo());
        
        partAdjStkTakeDetailService.confirmDetail(partAdjStkTakeCommonDTO,partAdjStkTakeDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }

}