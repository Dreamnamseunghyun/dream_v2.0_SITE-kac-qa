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
import dream.note.dayrpt.dto.MaWoDayRptPmListDTO;
import dream.note.dayrpt.form.MaWoDayRptPmListForm;
import dream.note.dayrpt.service.MaWoDayRptPmListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maWoDayRptPmList" name="maWoDayRptPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptPmList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptRInsPmList" name="maWoDayRptPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptRInsPmList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptFuncInsPmList" name="maWoDayRptPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptFuncInsPmList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptFInsPmList" name="maWoDayRptPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptFInsPmList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptRadioInsPmList" name="maWoDayRptPmListForm"
 *                input="/dream/note/dayrpt/maWoDayRptRadioInsPmList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptPmListAction extends AuthAction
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
        MaWoDayRptPmListForm maWoDayRptPmListForm = (MaWoDayRptPmListForm) form;
        
        switch (maWoDayRptPmListForm.getStrutsAction())
        {
            case MaWoDayRptPmListAction.LIST_FIND:
            	findList(request, maWoDayRptPmListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptPmListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDayRptPmListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDayRptPmListAction.LIST_INPUT:
            	inputList(request,maWoDayRptPmListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptPmListAction.LIST_DELETE:
            	deleteList(request, maWoDayRptPmListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDayRptPmListForm maWoDayRptPmListForm) throws IOException
    {
        super.setHeader(request, response, maWoDayRptPmListForm.getListId(), maWoDayRptPmListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptPmListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDayRptPmListForm maWoDayRptPmListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	MaWoDayRptPmListService maWoDayRptPmListService = (MaWoDayRptPmListService) getBean("maWoDayRptPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptPmListForm.getMaWoDayRptCommonDTO();
    	maWoDayRptCommonDTO.setCompNo(getUser(request).getCompNo());

    	//Paging
    	maWoDayRptCommonDTO.setIsLoadMaxCount("Y".equals(maWoDayRptPmListForm.getIsLoadMaxCount())?true:false);
    	maWoDayRptCommonDTO.setFirstRow(maWoDayRptPmListForm.getFirstRow());
    	maWoDayRptCommonDTO.setOrderBy(maWoDayRptPmListForm.getOrderBy());
    	maWoDayRptCommonDTO.setDirection(maWoDayRptPmListForm.getDirection());
    	
    	
        //리스트를 조회한다.
        List resultList = maWoDayRptPmListService.findList(maWoDayRptCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(maWoDayRptPmListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maWoDayRptPmListService.findTotalCount(maWoDayRptCommonDTO,getUser(request));
        
        String totalHeaderCount ="";
        totalHeaderCount = maWoDayRptPmListService.findTotalHeaderCount(maWoDayRptCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,maWoDayRptPmListForm.getListId(),maWoDayRptPmListForm.getCurrentPageId(), maWoDayRptPmListForm.getFileName());
        else super.makeJsonResultHeaderCount(resultList, request, response, totalCount,totalHeaderCount);
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: MaWoDayRptPmListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptPmListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaWoDayRptPmListForm maWoDayRptPmListForm) throws Exception
    {
    	MaWoDayRptPmListService maWoDayRptPmListService = (MaWoDayRptPmListService) getBean("maWoDayRptPmListService");        

    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptPmListForm.getMaWoDayRptCommonDTO();
    	MaWoDayRptPmListDTO maWoDayRptPmListDTO = maWoDayRptPmListForm.getMaWoDayRptPmListDTO();

    	maWoDayRptPmListService.inputList(maWoDayRptCommonDTO, maWoDayRptPmListDTO, getUser(request));
        
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaWoDayRptPmListAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptPmListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaWoDayRptPmListForm maWoDayRptPmListForm) throws Exception
    {
    	MaWoDayRptPmListService maWoDayRptPmListService = (MaWoDayRptPmListService) getBean("maWoDayRptPmListService"); 
    	String[] deleteRows = maWoDayRptPmListForm.getDeleteRows();    // sheet 내역
        
    	maWoDayRptPmListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
