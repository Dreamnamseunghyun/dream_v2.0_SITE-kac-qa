package dream.note.dayrpt.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptRadioInsPmListDTO;
import dream.note.dayrpt.form.MaWoDayRptRadioInsPmListForm;
import dream.note.dayrpt.service.MaWoDayRptRadioInsPmListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 아래 action을 사용하지 않아 어노테이션 삭제
 * struts:action path="/maWoDayRptRadioInsPmList" name="maWoDayRptRadioInsPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptRadioInsPmList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptRadioInsPmListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND         = 1001;
    /** 추가 */
    public static final int LIST_INPUT        = 1002;
    /** 삭제 */
    public static final int LIST_DELETE 	  = 1003;
    
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoDayRptRadioInsPmListForm maWoDayRptRadioInsPmListForm = (MaWoDayRptRadioInsPmListForm) form;
        
        switch (maWoDayRptRadioInsPmListForm.getStrutsAction())
        {
            case MaWoDayRptRadioInsPmListAction.LIST_FIND:
            	findList(request, maWoDayRptRadioInsPmListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptRadioInsPmListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptRadioInsPmListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptRadioInsPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptRadioInsPmListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptRadioInsPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptRadioInsPmListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptRadioInsPmListForm maWoDayRptRadioInsPmListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptRadioInsPmListForm.getListId(), maWoDayRptRadioInsPmListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptRadioInsPmListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptRadioInsPmListForm maWoDayRptRadioInsPmListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDayRptRadioInsPmListService maWoDayRptRadioInsPmListService = (MaWoDayRptRadioInsPmListService) getBean("maWoDayRptRadioInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptRadioInsPmListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptRadioInsPmListService.findList(maWoDayRptCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDayRptRadioInsPmListForm.getListId());
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptRadioInsPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptRadioInsPmListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptRadioInsPmListForm maWoDayRptRadioInsPmListForm) throws Exception
    {
    	MaWoDayRptRadioInsPmListService maWoDayRptRadioInsPmListService = (MaWoDayRptRadioInsPmListService) getBean("maWoDayRptRadioInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptRadioInsPmListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptRadioInsPmListDTO maWoDayRptRadioInsPmListDTO = maWoDayRptRadioInsPmListForm.getMaWoDayRptRadioInsPmListDTO();

    	maWoDayRptRadioInsPmListService.inputList(maWoDayRptCommonDTO, maWoDayRptRadioInsPmListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptRadioInsPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptRadioInsPmListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptRadioInsPmListForm maWoDayRptRadioInsPmListForm) throws Exception
    {
    	MaWoDayRptRadioInsPmListService maWoDayRptRadioInsPmListService = (MaWoDayRptRadioInsPmListService) getBean("maWoDayRptRadioInsPmListService"); 
    	String[] deleteRows = maWoDayRptRadioInsPmListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptRadioInsPmListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
