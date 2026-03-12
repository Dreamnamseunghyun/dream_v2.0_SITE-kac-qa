package enhance.kac.rcm.pmtask.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.form.MaPmMstrPointListForm;
import dream.work.pm.list.service.MaPmMstrPointListService;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;
import enhance.kac.rcm.pmtask.form.RcmPmtaskPointListForm;
import enhance.kac.rcm.pmtask.service.RcmPmtaskPointListService;

/**
 * RCM 예방업무적용 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/rcmPmtaskPointList" name="rcmPmtaskPointListForm"
 *                input="/enhance/kac/rcm/pmtask/rcmPmtaskPointList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="rcmPmtaskPointList" path="/enhance/kac/rcm/pmtask/rcmPmtaskPointList.jsp"
 *                        redirect="false"
 */
public class RcmPmtaskPointListAction extends AuthAction
{
    /** 조회 */
    public static final int RCM_PMTASK_POINT_LIST_FIND      = 1001;
    /** 삭제 */
    public static final int RCM_PMTASK_POINT_LIST_DELETE    = 1002;
    /** 입력 */
    public static final int RCM_PMTASK_POINT_LIST_INPUT     = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        RcmPmtaskPointListForm rcmPmtaskPointListForm = (RcmPmtaskPointListForm) form;
        
        switch (rcmPmtaskPointListForm.getStrutsAction())
        {
            case RcmPmtaskPointListAction.BASE_SET_HEADER:
                setHeader(request, response, rcmPmtaskPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RcmPmtaskPointListAction.RCM_PMTASK_POINT_LIST_FIND:
                findList(request, response, rcmPmtaskPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case RcmPmtaskPointListAction.RCM_PMTASK_POINT_LIST_DELETE:
                deleteList(request, rcmPmtaskPointListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case RcmPmtaskPointListAction.RCM_PMTASK_POINT_LIST_INPUT:
                inputList(request,rcmPmtaskPointListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RcmPmtaskPointListAction.BASE_GRID_EXPORT:
            	findList(request, response, rcmPmtaskPointListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("rcmPmtaskPointList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, RcmPmtaskPointListForm rcmPmtaskPointListForm) throws IOException
    {
        super.setHeader(request, response, rcmPmtaskPointListForm.getListId(), rcmPmtaskPointListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param rcmPmtaskPointListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, RcmPmtaskPointListForm rcmPmtaskPointListForm)  throws IOException
    {
    	RcmPmtaskPointListService rcmPmtaskPointListService = (RcmPmtaskPointListService) getBean("rcmPmtaskPointListService");        

    	RcmPmtaskCommonDTO rcmPmtaskCommonDTO = rcmPmtaskPointListForm.getRcmPmtaskCommonDTO();
    	RcmPmtaskPointListDTO rcmPmtaskPointListDTO = rcmPmtaskPointListForm.getRcmPmtaskPointListDTO();
    	// 로긴 comp_no 를 셋팅한다.
    	rcmPmtaskCommonDTO.setCompNo(getUser(request).getCompNo());
        
        //리스트를 조회한다.
        List resultList = rcmPmtaskPointListService.findRcmPmtaskPointList(rcmPmtaskCommonDTO,rcmPmtaskPointListDTO, getUser(request));

     // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, rcmPmtaskPointListForm.getListId());
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, RcmPmtaskPointListForm rcmPmtaskPointListForm) throws Exception
    {
        RcmPmtaskPointListService rcmPmtaskPointListService = (RcmPmtaskPointListService) getBean("rcmPmtaskPointListService");        

        String[] deleteRows = rcmPmtaskPointListForm.getDeleteRows();    // sheet 내역
        
        rcmPmtaskPointListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: RcmSysEqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmPmtaskPointListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, RcmPmtaskPointListForm rcmPmtaskPointListForm) throws Exception
    {
    	RcmPmtaskPointListService rcmPmtaskPointListService = (RcmPmtaskPointListService) getBean("rcmPmtaskPointListService");
    	
    	RcmPmtaskCommonDTO rcmPmtaskCommonDTO = rcmPmtaskPointListForm.getRcmPmtaskCommonDTO();
    	RcmPmtaskPointListDTO rcmPmtaskPointListDTO = rcmPmtaskPointListForm.getRcmPmtaskPointListDTO();
    	rcmPmtaskPointListDTO.setCompNo(getUser(request).getCompNo());
        
    	rcmPmtaskPointListService.inputList(rcmPmtaskCommonDTO, rcmPmtaskPointListDTO);
        
    	setAjaxStatus(request);
    }
}
