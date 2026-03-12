package dream.radio.intr.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.form.RadioIntrListForm;
import dream.radio.intr.service.RadioIntrListService;

/**
 * 목록 action
 * @author  kim21017
 * @version $Id: RadioIntrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/radioIntrList" name="radioIntrListForm"
 *                input="/dream/radio/intr/radioIntrList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="radioIntrList" path="/dream/radio/intr/radioIntrList.jsp"
 *                        redirect="false"
 */
public class RadioIntrListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    public static final int LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        RadioIntrListForm radioIntrListForm = (RadioIntrListForm) form;
        
        switch (radioIntrListForm.getStrutsAction())
        {
            case RadioIntrListAction.LIST_FIND:
                findList(request, radioIntrListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrListAction.LIST_DELETE:
                deleteList(request, radioIntrListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrListAction.BASE_SET_HEADER:
                setHeader(request, response, radioIntrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RadioIntrListAction.BASE_GRID_EXPORT:
            	findList(request, radioIntrListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("radioIntrList");
                break;
        }
        return returnActionForward;
    }

    private void deleteList(HttpServletRequest request, RadioIntrListForm radioIntrListForm, HttpServletResponse response) {
    	RadioIntrListService radioIntrListService = (RadioIntrListService) getBean("radioIntrListService");        

        String[] deleteRows = radioIntrListForm.getDeleteRows();    // sheet 내역
        
        radioIntrListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, RadioIntrListForm radioIntrListForm) throws IOException
    {
        super.setHeader(request, response, radioIntrListForm.getListId(), radioIntrListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: RadioIntrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findList(HttpServletRequest request, RadioIntrListForm radioIntrListForm, HttpServletResponse response, boolean excelExport) throws IOException 
    {
    	RadioIntrListService radioIntrListService = (RadioIntrListService) getBean("radioIntrListService");        

    	RadioIntrCommonDTO radioIntrCommonDTO = radioIntrListForm.getRadioIntrCommonDTO();
    	radioIntrCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	radioIntrCommonDTO.setIsLoadMaxCount("Y".equals(radioIntrListForm.getIsLoadMaxCount())?true:false);
        radioIntrCommonDTO.setFirstRow(radioIntrListForm.getFirstRow());
        radioIntrCommonDTO.setOrderBy(radioIntrListForm.getOrderBy());
        radioIntrCommonDTO.setDirection(radioIntrListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = radioIntrListService.findList(radioIntrCommonDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(radioIntrListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = radioIntrListService.findTotalCount(radioIntrCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,radioIntrListForm.getListId(),radioIntrListForm.getCurrentPageId(), radioIntrListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}
