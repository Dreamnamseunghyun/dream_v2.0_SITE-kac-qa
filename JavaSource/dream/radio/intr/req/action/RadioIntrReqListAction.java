package dream.radio.intr.req.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;
import dream.radio.intr.req.form.RadioIntrReqListForm;
import dream.radio.intr.req.service.RadioIntrReqListService;

/**
 * 전파혼신관리-긴급출동 목록
 * @author  kim21017
 * @version $Id: RadioIntrReqListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/radioIntrReqList" name="radioIntrReqListForm"
 *                input="/dream/radio/intr/req/radioIntrReqList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="radioIntrReqList" path="/dream/radio/intr/req/radioIntrReqList.jsp"
 *                        redirect="false"
 */
public class RadioIntrReqListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INS_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int INS_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RadioIntrReqListForm radioIntrReqListForm = (RadioIntrReqListForm) form;
        
        switch (radioIntrReqListForm.getStrutsAction())
        {
            case RadioIntrReqListAction.INS_LIST_FIND:
                findList(request,response, radioIntrReqListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrReqListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, radioIntrReqListForm.getListId(), radioIntrReqListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrReqListAction.INS_LIST_DELETE:
            	deleteSpecList(request,radioIntrReqListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RadioIntrReqListAction.BASE_GRID_EXPORT:
                findList(request,response, radioIntrReqListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("radioIntrReqList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: RadioIntrReqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrReqListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, RadioIntrReqListForm radioIntrReqListForm, boolean excelExport) throws Exception
    {
        RadioIntrReqListService radioIntrReqListService = (RadioIntrReqListService) getBean("radioIntrReqListService");
        RadioIntrCommonDTO radioIntrCommonDTO = radioIntrReqListForm.getRadioIntrCommonDTO();
        RadioIntrReqListDTO radioIntrReqListDTO = radioIntrReqListForm.getRadioIntrReqListDTO();
        
        radioIntrReqListDTO.setIsLoadMaxCount("Y".equals(radioIntrReqListForm.getIsLoadMaxCount())?true:false);
        radioIntrReqListDTO.setFirstRow(radioIntrReqListForm.getFirstRow());
        radioIntrReqListDTO.setOrderBy(radioIntrReqListForm.getOrderBy());
        radioIntrReqListDTO.setDirection(radioIntrReqListForm.getDirection());
        
        List resultList = radioIntrReqListService.findList(radioIntrCommonDTO, radioIntrReqListDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(radioIntrReqListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = radioIntrReqListService.findTotalCount(radioIntrCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,radioIntrReqListForm.getListId(),radioIntrReqListForm.getCurrentPageId(), radioIntrReqListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: RadioIntrReqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrReqListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, RadioIntrReqListForm radioIntrReqListForm) throws Exception
    {
    	RadioIntrReqListService radioIntrReqListService = (RadioIntrReqListService) getBean("radioIntrReqListService");
        
    	String[] deleteRows = radioIntrReqListForm.getDeleteRows();
    
    	radioIntrReqListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}