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
import dream.note.dayrpt.dto.MaWoDayRptFInsPmListDTO;
import dream.note.dayrpt.form.MaWoDayRptFInsPmListForm;
import dream.note.dayrpt.service.MaWoDayRptFInsPmListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 아래 action을 사용하지 않아 어노테이션 삭제
 * struts:action path="/maWoDayRptFInsPmList" name="maWoDayRptFInsPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptFInsPmList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptFInsPmListAction extends AuthAction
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
        MaWoDayRptFInsPmListForm maWoDayRptFInsPmListForm = (MaWoDayRptFInsPmListForm) form;
        
        switch (maWoDayRptFInsPmListForm.getStrutsAction())
        {
            case MaWoDayRptFInsPmListAction.LIST_FIND:
            	findList(request, maWoDayRptFInsPmListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptFInsPmListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptFInsPmListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptFInsPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptFInsPmListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptFInsPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptFInsPmListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptFInsPmListForm maWoDayRptFInsPmListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptFInsPmListForm.getListId(), maWoDayRptFInsPmListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptFInsPmListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptFInsPmListForm maWoDayRptFInsPmListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDayRptFInsPmListService maWoDayRptFInsPmListService = (MaWoDayRptFInsPmListService) getBean("maWoDayRptFInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptFInsPmListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptFInsPmListService.findList(maWoDayRptCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDayRptFInsPmListForm.getListId());
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptFInsPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptFInsPmListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptFInsPmListForm maWoDayRptFInsPmListForm) throws Exception
    {
    	MaWoDayRptFInsPmListService maWoDayRptFInsPmListService = (MaWoDayRptFInsPmListService) getBean("maWoDayRptFInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptFInsPmListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptFInsPmListDTO maWoDayRptFInsPmListDTO = maWoDayRptFInsPmListForm.getMaWoDayRptFInsPmListDTO();

    	maWoDayRptFInsPmListService.inputList(maWoDayRptCommonDTO, maWoDayRptFInsPmListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptFInsPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptFInsPmListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptFInsPmListForm maWoDayRptFInsPmListForm) throws Exception
    {
    	MaWoDayRptFInsPmListService maWoDayRptFInsPmListService = (MaWoDayRptFInsPmListService) getBean("maWoDayRptFInsPmListService"); 
    	String[] deleteRows = maWoDayRptFInsPmListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptFInsPmListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
