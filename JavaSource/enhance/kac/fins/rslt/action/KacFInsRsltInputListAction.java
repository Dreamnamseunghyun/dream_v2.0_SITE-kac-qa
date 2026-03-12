package enhance.kac.fins.rslt.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;
import enhance.kac.fins.rslt.form.KacFInsRsltInputListForm;
import enhance.kac.fins.rslt.service.KacFInsRsltInputListService;

/**
 * 비행검사결과입력 - 목록 action
 * @author  gnhan
 * @version $Id: KacFInsRsltInputAction.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * @struts:action path="/kacFInsRsltInputList" name="kacFInsRsltInputListForm"
 *                input="/enhance/kac/fins/rslt/input/kacFInsRsltInputList.jsp" scope="request"
 *                validate="false"
 */
public class KacFInsRsltInputListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	= 7001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacFInsRsltInputListForm kacFInsRsltInputListForm = (KacFInsRsltInputListForm) form;
        
        switch (kacFInsRsltInputListForm.getStrutsAction())
        {
            case KacFInsRsltInputListAction.LIST_FIND:
            	findList(request, kacFInsRsltInputListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacFInsRsltInputListAction.BASE_SET_HEADER:
                setHeader(request, response, kacFInsRsltInputListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacFInsRsltInputListAction.LIST_DELETE:
                deleteList(request,kacFInsRsltInputListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacFInsRsltInputListForm kacFInsRsltInputListForm) throws IOException
    {
        super.setHeader(request, response, kacFInsRsltInputListForm.getListId(), kacFInsRsltInputListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacFInsRsltInputListForm kacFInsRsltInputListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	KacFInsRsltInputListService kacFInsRsltInputListService = (KacFInsRsltInputListService) getBean("kacFInsRsltInputListService");        

    	KacFInsRsltInputListDTO kacFInsRsltInputListDTO = kacFInsRsltInputListForm.getKacFInsRsltInputListDTO();
    	
    	kacFInsRsltInputListDTO.setCompNo(getUser(request).getCompNo());
    	kacFInsRsltInputListDTO.setIsLoadMaxCount("Y".equals(kacFInsRsltInputListForm.getIsLoadMaxCount())?true:false);
        kacFInsRsltInputListDTO.setFirstRow(kacFInsRsltInputListForm.getFirstRow());
        kacFInsRsltInputListDTO.setOrderBy(kacFInsRsltInputListForm.getOrderBy());
        kacFInsRsltInputListDTO.setDirection(kacFInsRsltInputListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = kacFInsRsltInputListService.findList(kacFInsRsltInputListDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(kacFInsRsltInputListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacFInsRsltInputListService.findTotalCount(kacFInsRsltInputListDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,kacFInsRsltInputListForm.getListId(),kacFInsRsltInputListForm.getCurrentPageId(), kacFInsRsltInputListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    private void deleteList(HttpServletRequest request, KacFInsRsltInputListForm kacFInsRsltInputListForm) throws Exception
    {
        KacFInsRsltInputListService kacFInsRsltInputListService = (KacFInsRsltInputListService) getBean("kacFInsRsltInputListService");
        
        String[] deleteRows = kacFInsRsltInputListForm.getDeleteRows();
    
        kacFInsRsltInputListService.deleteList(deleteRows, getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
