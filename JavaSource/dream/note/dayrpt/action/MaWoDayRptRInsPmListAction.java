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
import dream.note.dayrpt.dto.MaWoDayRptRInsPmListDTO;
import dream.note.dayrpt.form.MaWoDayRptRInsPmListForm;
import dream.note.dayrpt.service.MaWoDayRptRInsPmListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 아래 action을 사용하지 않아 어노테이션 삭제
 * struts:action path="/maWoDayRptRInsPmList" name="maWoDayRptRInsPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptRInsPmList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptRInsPmListAction extends AuthAction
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
        MaWoDayRptRInsPmListForm maWoDayRptRInsPmListForm = (MaWoDayRptRInsPmListForm) form;
        
        switch (maWoDayRptRInsPmListForm.getStrutsAction())
        {
            case MaWoDayRptRInsPmListAction.LIST_FIND:
            	findList(request, maWoDayRptRInsPmListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptRInsPmListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptRInsPmListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptRInsPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptRInsPmListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptRInsPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptRInsPmListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptRInsPmListForm maWoDayRptRInsPmListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptRInsPmListForm.getListId(), maWoDayRptRInsPmListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptRInsPmListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptRInsPmListForm maWoDayRptRInsPmListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDayRptRInsPmListService maWoDayRptRInsPmListService = (MaWoDayRptRInsPmListService) getBean("maWoDayRptRInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptRInsPmListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptRInsPmListService.findList(maWoDayRptCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDayRptRInsPmListForm.getListId());
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptRInsPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptRInsPmListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptRInsPmListForm maWoDayRptRInsPmListForm) throws Exception
    {
    	MaWoDayRptRInsPmListService maWoDayRptRInsPmListService = (MaWoDayRptRInsPmListService) getBean("maWoDayRptRInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptRInsPmListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptRInsPmListDTO maWoDayRptRInsPmListDTO = maWoDayRptRInsPmListForm.getMaWoDayRptRInsPmListDTO();

    	maWoDayRptRInsPmListService.inputList(maWoDayRptCommonDTO, maWoDayRptRInsPmListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptRInsPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptRInsPmListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptRInsPmListForm maWoDayRptRInsPmListForm) throws Exception
    {
    	MaWoDayRptRInsPmListService maWoDayRptRInsPmListService = (MaWoDayRptRInsPmListService) getBean("maWoDayRptRInsPmListService"); 
    	String[] deleteRows = maWoDayRptRInsPmListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptRInsPmListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
