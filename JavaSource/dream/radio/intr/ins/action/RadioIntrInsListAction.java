package dream.radio.intr.ins.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;
import dream.radio.intr.ins.form.RadioIntrInsListForm;
import dream.radio.intr.ins.service.RadioIntrInsListService;

/**
 * 전파혼신관리-점검일자 목록
 * @author  kim21017
 * @version $Id: RadioIntrInsListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/radioIntrInsList" name="radioIntrInsListForm"
 *                input="/dream/radio/intr/ins/radioIntrInsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="radioIntrInsList" path="/dream/radio/intr/ins/radioIntrInsList.jsp"
 *                        redirect="false"
 */
public class RadioIntrInsListAction extends AuthAction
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
        RadioIntrInsListForm radioIntrInsListForm = (RadioIntrInsListForm) form;
        
        switch (radioIntrInsListForm.getStrutsAction())
        {
            case RadioIntrInsListAction.INS_LIST_FIND:
                findList(request,response, radioIntrInsListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrInsListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, radioIntrInsListForm.getListId(), radioIntrInsListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrInsListAction.INS_LIST_DELETE:
            	deleteSpecList(request,radioIntrInsListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RadioIntrInsListAction.BASE_GRID_EXPORT:
                findList(request,response, radioIntrInsListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("radioIntrInsList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: RadioIntrInsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrInsListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, RadioIntrInsListForm radioIntrInsListForm, boolean excelExport) throws Exception
    {
        RadioIntrInsListService radioIntrInsListService = (RadioIntrInsListService) getBean("radioIntrInsListService");
        RadioIntrCommonDTO radioIntrCommonDTO = radioIntrInsListForm.getRadioIntrCommonDTO();
        RadioIntrInsListDTO radioIntrInsListDTO = radioIntrInsListForm.getRadioIntrInsListDTO();
        
        radioIntrInsListDTO.setIsLoadMaxCount("Y".equals(radioIntrInsListForm.getIsLoadMaxCount())?true:false);
        radioIntrInsListDTO.setFirstRow(radioIntrInsListForm.getFirstRow());
        radioIntrInsListDTO.setOrderBy(radioIntrInsListForm.getOrderBy());
        radioIntrInsListDTO.setDirection(radioIntrInsListForm.getDirection());
        
        List resultList = radioIntrInsListService.findList(radioIntrCommonDTO, radioIntrInsListDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(radioIntrInsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = radioIntrInsListService.findTotalCount(radioIntrCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,radioIntrInsListForm.getListId(),radioIntrInsListForm.getCurrentPageId(), radioIntrInsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: RadioIntrInsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrInsListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, RadioIntrInsListForm radioIntrInsListForm) throws Exception
    {
    	RadioIntrInsListService radioIntrInsListService = (RadioIntrInsListService) getBean("radioIntrInsListService");
        
    	String[] deleteRows = radioIntrInsListForm.getDeleteRows();
    
    	radioIntrInsListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}