package enhance.ottogi.madoccntr.maec.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.form.MaDocCntrEcListForm;
import enhance.ottogi.madoccntr.maec.service.MaDocCntrEcListService;

/**
 * 동종기계정보 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maDocCntrEcList" name="maDocCntrEcListForm"
 *                input="/enhance/ottogi/madoccntr/maec/maDocCntrEcList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maDocCntrEcList" path="/enhance/ottogi/madoccntr/maec/maDocCntrEcList.jsp"
 *                        redirect="false"
 */
public class MaDocCntrEcListAction extends AuthAction
{
    /** 조회 */
    public static final int DOCCNTR_EC_LIST_FIND = 1001;
    /** 삭제 */
    public static final int DOCCNTR_EC_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaDocCntrEcListForm maDocCntrEcListForm = (MaDocCntrEcListForm) form;
        
        switch (maDocCntrEcListForm.getStrutsAction())
        {
            case MaDocCntrEcListAction.BASE_SET_HEADER:
                setHeader(request, response, maDocCntrEcListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDocCntrEcListAction.DOCCNTR_EC_LIST_FIND:
                findList(request, response, maDocCntrEcListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaDocCntrEcListAction.DOCCNTR_EC_LIST_DELETE:
            	deleteList(request, maDocCntrEcListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case MaDocCntrEcListAction.BASE_GRID_EXPORT:
            	findList(request, response, maDocCntrEcListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maDocCntrEcList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaDocCntrEcListForm maDocCntrEcListForm) throws IOException
    {
        super.setHeader(request, response, maDocCntrEcListForm.getListId(), maDocCntrEcListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maDocCntrEcListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaDocCntrEcListForm maDocCntrEcListForm) throws IOException
    {
    	MaDocCntrEcListService maDocCntrEcListService = (MaDocCntrEcListService) getBean("maDocCntrEcListService");        

    	MaDocCntrEcCommonDTO maDocCntrEcCommonDTO = maDocCntrEcListForm.getMaDocCntrEcCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	maDocCntrEcCommonDTO.setFilterCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = maDocCntrEcListService.findList(maDocCntrEcCommonDTO, getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maDocCntrEcListForm.getListId());
    }
    
    /**
     * delete
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaDocCntrEcListForm maDocCntrEcListForm) throws Exception
    {
    	MaDocCntrEcListService maDocCntrEcListService = (MaDocCntrEcListService) getBean("maDocCntrEcListService");        

        String[] deleteRows = maDocCntrEcListForm.getDeleteRows();    // sheet 내역
        
        maDocCntrEcListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
