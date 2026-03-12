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
import dream.note.dayrpt.dto.MaWoDayRptWoListDTO;
import dream.note.dayrpt.form.MaWoDayRptWoListForm;
import dream.note.dayrpt.service.MaWoDayRptWoListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maWoDayRptWoList" name="maWoDayRptWoListForm"
 *                input="/dream/note/dayrpt/maWoDayRptWoList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptWoListAction extends AuthAction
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
        MaWoDayRptWoListForm maWoDayRptWoListForm = (MaWoDayRptWoListForm) form;
        
        switch (maWoDayRptWoListForm.getStrutsAction())
        {
            case MaWoDayRptWoListAction.LIST_FIND:
            	findList(request, maWoDayRptWoListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptWoListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptWoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptWoListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptWoListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptWoListForm maWoDayRptWoListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptWoListForm.getListId(), maWoDayRptWoListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptWoListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptWoListForm maWoDayRptWoListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDayRptWoListService maWoDayRptWoListService = (MaWoDayRptWoListService) getBean("maWoDayRptWoListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptWoListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptWoListService.findList(maWoDayRptCommonDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDayRptWoListForm.getListId());
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptWoListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptWoListForm maWoDayRptWoListForm) throws Exception
    {
    	MaWoDayRptWoListService maWoDayRptWoListService = (MaWoDayRptWoListService) getBean("maWoDayRptWoListService");       

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptWoListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptWoListDTO maWoDayRptWoListDTO = maWoDayRptWoListForm.getMaWoDayRptWoListDTO();

    	maWoDayRptWoListService.inputList(maWoDayRptCommonDTO, maWoDayRptWoListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptWoListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptWoListForm maWoDayRptWoListForm) throws Exception
    {
    	MaWoDayRptWoListService maWoDayRptWoListService = (MaWoDayRptWoListService) getBean("maWoDayRptWoListService");
    	String[] deleteRows = maWoDayRptWoListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptWoListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
   
}
