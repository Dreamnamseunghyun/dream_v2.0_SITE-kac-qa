package enhance.dymos.mapt.mastckgoal.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;
import enhance.dymos.mapt.mastckgoal.form.MaMonthStockGoalDetailForm;
import enhance.dymos.mapt.mastckgoal.service.MaMonthStockGoalDetailService;

/**
 * 월별재고목표 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maMonthStockGoalDetail" name="maMonthStockGoalDetailForm"
 *                input="/enhance/dymos/mapt/mastckgoal/maMonthStockGoalDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonthStockGoalDetail" path="/enhance/dymos/mapt/mastckgoal/maMonthStockGoalDetail.jsp"
 *                        redirect="false"
 */
public class MaMonthStockGoalDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MONTH_STOCK_GOAL_DETAIL_INIT 	= 1001;
    /** 저장 */
    public static final int MONTH_STOCK_GOAL_DETAIL_INPUT 	= 1002;
    /** 수정 */
    public static final int MONTH_STOCK_GOAL_DETAIL_UPDATE 	= 1003;
    /** 중복 체크 */
    public static final int MONTH_STOCK_GOAL_DETAIL_CHECK 	= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonthStockGoalDetailForm maMonthStockGoalDetailForm = (MaMonthStockGoalDetailForm) form;
        
        switch (maMonthStockGoalDetailForm.getStrutsAction())
        {
            case MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_INIT:
                this.findDetail(request, maMonthStockGoalDetailForm);
                returnActionForward = mapping.findForward("maMonthStockGoalDetail");
                break;
            case MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_INPUT:
            	insertDetail(maMonthStockGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_UPDATE:
            	updateDetail(maMonthStockGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_CHECK:
                validMonthStockGoal(maMonthStockGoalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maMonthStockGoalDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 월별재고목표 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMonthStockGoalDetailForm
     */
    private void findDetail(HttpServletRequest request, MaMonthStockGoalDetailForm maMonthStockGoalDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaMonthStockGoalDetailService maMonthStockGoalDetailService = (MaMonthStockGoalDetailService)getBean("maMonthStockGoalDetailService");

        // GET Parameter
        String wcodeId = maMonthStockGoalDetailForm.getMaMonthStockGoalCommonDTO().getWcodeId();
        String yyyymm  = maMonthStockGoalDetailForm.getMaMonthStockGoalCommonDTO().getYyyymm();
        
        // 조회된 상세 부분
        MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = maMonthStockGoalDetailService.findDetail(getUser(request).getCompNo(), wcodeId, yyyymm);
        
        // 조회된 상세  셋팅한다.
        maMonthStockGoalDetailForm.setMaMonthStockGoalDetailDTO(maMonthStockGoalDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailForm
     * @param request
     */
    private void insertDetail(MaMonthStockGoalDetailForm maMonthStockGoalDetailForm, HttpServletRequest request) throws Exception
    {
        MaMonthStockGoalDetailService maMonthStockGoalDetailService = (MaMonthStockGoalDetailService) getBean("maMonthStockGoalDetailService");
        
        MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = maMonthStockGoalDetailForm.getMaMonthStockGoalDetailDTO();
        
        maMonthStockGoalDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maMonthStockGoalDetailService.insertDetail(maMonthStockGoalDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailForm
     * @param request
     */
    private void updateDetail(MaMonthStockGoalDetailForm maMonthStockGoalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMonthStockGoalDetailService maMonthStockGoalDetailService = (MaMonthStockGoalDetailService) getBean("maMonthStockGoalDetailService");
        
        MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = maMonthStockGoalDetailForm.getMaMonthStockGoalDetailDTO();
        
        maMonthStockGoalDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maMonthStockGoalDetailService.updateDetail(maMonthStockGoalDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * valid no
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailForm
     * @param request
     */
    private void validMonthStockGoal(MaMonthStockGoalDetailForm maMonthStockGoalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMonthStockGoalDetailService maMonthStockGoalDetailService = (MaMonthStockGoalDetailService) getBean("maMonthStockGoalDetailService");
        
        MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = maMonthStockGoalDetailForm.getMaMonthStockGoalDetailDTO();
        
        maMonthStockGoalDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = maMonthStockGoalDetailService.validMonthStockGoal(maMonthStockGoalDetailDTO);
        
        setAjaxDesc(request, isValid);
    }
    
}