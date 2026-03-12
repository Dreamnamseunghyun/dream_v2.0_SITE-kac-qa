package intf.enhance.dymos.erp.mapt.maiss.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;
import intf.enhance.dymos.erp.mapt.maiss.form.MaIfPtIssListForm;
import intf.enhance.dymos.erp.mapt.maiss.service.MaIfPtIssListService;


/**
 * 자재마스터 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtIssList" name="maIfPtIssListForm"
 *                input="/intf/enhance/dymos/erp/mapt/maiss/maIfPtIssList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtIssList" path="/intf/enhance/dymos/erp/mapt/maiss/maIfPtIssList.jsp"
 *                        redirect="false"
 */
public class MaIfPtIssListAction extends AuthAction
{
    /** 조회 */
    public static final int EMP_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int EMP_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtIssListForm maIfPtIssListForm = (MaIfPtIssListForm) form;
        
        switch (maIfPtIssListForm.getStrutsAction())
        {
            case MaIfPtIssListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtIssListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtIssListAction.EMP_LIST_FIND:
                findList(request, response, maIfPtIssListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                   
            case MaIfPtIssListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtIssListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtIssList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtIssListForm maIfPtIssListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtIssListForm.getListId(), maIfPtIssListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtIssListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtIssListForm maIfPtIssListForm)  throws IOException
    {
    	MaIfPtIssListService maIfPtIssListService = (MaIfPtIssListService) getBean("maIfPtIssListService");        

    	MaIfPtIssCommonDTO maIfPtIssCommonDTO = maIfPtIssListForm.getMaIfPtIssCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
//    	maIfPtIssCommonDTO.setFilterCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = maIfPtIssListService.findEmpList(maIfPtIssCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtIssListForm.getListId());
    }
}
