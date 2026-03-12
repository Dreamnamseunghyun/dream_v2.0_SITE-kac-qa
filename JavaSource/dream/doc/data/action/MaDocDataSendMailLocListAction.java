package dream.doc.data.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;
import dream.doc.data.form.MaDocDataSendMailLocListForm;
import dream.doc.data.service.MaDocDataSendMailLocListService;

/**
 * 메일발송현장 - 목록 action
 * 
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocListAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
 * @since   1.0
 * @struts:action path="/maDocDataSendMailLocList" name="maDocDataSendMailLocListForm"
 *                input="/dream/doc/data/maDocDataSendMailLocList.jsp" scope="request"
 *                validate="false"
 */
public class MaDocDataSendMailLocListAction extends AuthAction
{
    /** 조회 */
    public static final int SENDMAIL_LOC_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int SENDMAIL_LOC_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaDocDataSendMailLocListForm maDocDataSendMailLocListForm = (MaDocDataSendMailLocListForm) form;
        
        switch (maDocDataSendMailLocListForm.getStrutsAction())
        {
            case MaDocDataSendMailLocListAction.BASE_SET_HEADER:
                setHeader(request, response, maDocDataSendMailLocListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDocDataSendMailLocListAction.SENDMAIL_LOC_LIST_FIND:
                findList(request, response, maDocDataSendMailLocListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaDocDataSendMailLocListAction.SENDMAIL_LOC_LIST_DELETE:
            	deleteList(request, maDocDataSendMailLocListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case MaDocDataSendMailLocListAction.BASE_GRID_EXPORT:
            	findList(request, response, maDocDataSendMailLocListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaDocDataSendMailLocListForm maDocDataSendMailLocListForm) throws IOException
    {
        super.setHeader(request, response, maDocDataSendMailLocListForm.getListId(), maDocDataSendMailLocListForm.getCurrentPageId()); 
    }
    /**
     * grid find
     * @author  nhkim8548 
     * @version $Id : MaDocDataSendMailLocListAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param maDocDataSendMailLocListForm
     * @param excelExport
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaDocDataSendMailLocListForm maDocDataSendMailLocListForm, boolean excelExport) throws IOException
    {
    	MaDocDataSendMailLocListService maDocDataSendMailLocListService = (MaDocDataSendMailLocListService) getBean("maDocDataSendMailLocListService");        
    	MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO = maDocDataSendMailLocListForm.getMaDocDataSendMailLocListDTO();
    	
    	maDocDataSendMailLocListDTO.setDocCntrId(maDocDataSendMailLocListForm.getMaDocCntrCdCommonDTO().getDocCntrId());
    	
    	// 리스트를 조회
        List resultList = maDocDataSendMailLocListService.findList(maDocDataSendMailLocListDTO, getUser(request));

        // 조회한 List 를 form에 셋팅
        String totalCount = "";
        if(Integer.parseInt(maDocDataSendMailLocListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maDocDataSendMailLocListService.findTotalCount(maDocDataSendMailLocListDTO, getUser(request));
        
        // Excel
        if(excelExport) super.makeGridExport(resultList, request, response,maDocDataSendMailLocListForm.getListId(),maDocDataSendMailLocListForm.getCurrentPageId(), maDocDataSendMailLocListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maDocDataSendMailLocListForm
     */
    private void deleteList(HttpServletRequest request, MaDocDataSendMailLocListForm maDocDataSendMailLocListForm) throws Exception
    {
    	MaDocDataSendMailLocListService maDocDataSendMailLocListService = (MaDocDataSendMailLocListService) getBean("maDocDataSendMailLocListService");        

        String[] deleteRows = maDocDataSendMailLocListForm.getDeleteRows();    // sheet 내역
        
        maDocDataSendMailLocListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
