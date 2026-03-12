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
import dream.note.dayrpt.dto.MaWoDayRptFuncInsPmListDTO;
import dream.note.dayrpt.form.MaWoDayRptFuncInsPmListForm;
import dream.note.dayrpt.service.MaWoDayRptFuncInsPmListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 아래 action을 사용하지 않아 어노테이션 삭제
 * struts:action path="/maWoDayRptFuncInsPmList" name="maWoDayRptFuncInsPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptFuncInsPmList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptFuncInsPmListAction extends AuthAction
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
        MaWoDayRptFuncInsPmListForm maWoDayRptFuncInsPmListForm = (MaWoDayRptFuncInsPmListForm) form;
        
        switch (maWoDayRptFuncInsPmListForm.getStrutsAction())
        {
            case MaWoDayRptFuncInsPmListAction.LIST_FIND:
            	findList(request, maWoDayRptFuncInsPmListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptFuncInsPmListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptFuncInsPmListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptFuncInsPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptFuncInsPmListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptFuncInsPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptFuncInsPmListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptFuncInsPmListForm maWoDayRptFuncInsPmListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptFuncInsPmListForm.getListId(), maWoDayRptFuncInsPmListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptFuncInsPmListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptFuncInsPmListForm maWoDayRptFuncInsPmListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDayRptFuncInsPmListService maWoDayRptFuncInsPmListService = (MaWoDayRptFuncInsPmListService) getBean("maWoDayRptFuncInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptFuncInsPmListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptFuncInsPmListService.findList(maWoDayRptCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDayRptFuncInsPmListForm.getListId());
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptFuncInsPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptFuncInsPmListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptFuncInsPmListForm maWoDayRptFuncInsPmListForm) throws Exception
    {
    	MaWoDayRptFuncInsPmListService maWoDayRptFuncInsPmListService = (MaWoDayRptFuncInsPmListService) getBean("maWoDayRptFuncInsPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptFuncInsPmListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptFuncInsPmListDTO maWoDayRptFuncInsPmListDTO = maWoDayRptFuncInsPmListForm.getMaWoDayRptFuncInsPmListDTO();

    	maWoDayRptFuncInsPmListService.inputList(maWoDayRptCommonDTO, maWoDayRptFuncInsPmListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptFuncInsPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptFuncInsPmListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptFuncInsPmListForm maWoDayRptFuncInsPmListForm) throws Exception
    {
    	MaWoDayRptFuncInsPmListService maWoDayRptFuncInsPmListService = (MaWoDayRptFuncInsPmListService) getBean("maWoDayRptFuncInsPmListService"); 
    	String[] deleteRows = maWoDayRptFuncInsPmListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptFuncInsPmListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
