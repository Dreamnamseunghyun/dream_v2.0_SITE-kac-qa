package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;
import dream.asset.list.form.MaEqToolMstrCalListForm;
import dream.asset.list.service.MaEqToolMstrCalListService;

/**
 * 설비제원(스펙) 목록
 * @author  kim21017
 * @version $Id: MaEqToolMstrCalListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqToolMstrCalList" name="maEqToolMstrCalListForm"
 *                input="/dream/asset/list/maEqToolMstrCalList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqToolMstrCalList" path="/dream/asset/list/maEqToolMstrCalList.jsp"
 *                        redirect="false"
 */
public class MaEqToolMstrCalListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_CAL_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_CAL_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqToolMstrCalListForm maEqToolMstrCalListForm = (MaEqToolMstrCalListForm) form;
        
        switch (maEqToolMstrCalListForm.getStrutsAction())
        {
            case MaEqToolMstrCalListAction.EQ_MSTR_CAL_LIST_FIND:
                findCalList(request,response, maEqToolMstrCalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqToolMstrCalListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqToolMstrCalListForm.getListId(), maEqToolMstrCalListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqToolMstrCalListAction.EQ_MSTR_CAL_LIST_DELETE:
            	deleteCalList(request,maEqToolMstrCalListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqToolMstrCalListAction.BASE_GRID_EXPORT:
            	findCalList(request,response, maEqToolMstrCalListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqToolMstrCalList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqToolMstrCalListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqToolMstrCalListForm
     * @throws Exception
     */
    private void findCalList(HttpServletRequest request,HttpServletResponse response, MaEqToolMstrCalListForm maEqToolMstrCalListForm) throws Exception
    {
        MaEqToolMstrCalListService maEqToolMstrCalListService = (MaEqToolMstrCalListService) getBean("maEqToolMstrCalListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrCalListForm.getMaEqMstrCommonDTO();
        MaEqToolMstrCalListDTO maEqToolMstrCalListDTO = maEqToolMstrCalListForm.getMaEqToolMstrCalListDTO();
        
        List resultList = maEqToolMstrCalListService.findSpecList(maEqMstrCommonDTO, maEqToolMstrCalListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqToolMstrCalListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqToolMstrCalListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqToolMstrCalListForm
     * @throws Exception
     */
    private void deleteCalList(HttpServletRequest request, MaEqToolMstrCalListForm maEqToolMstrCalListForm) throws Exception
    {
    	MaEqToolMstrCalListService maEqToolMstrCalListService = (MaEqToolMstrCalListService) getBean("maEqToolMstrCalListService");
        
    	String[] deleteRows = maEqToolMstrCalListForm.getDeleteRows();
    
    	maEqToolMstrCalListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}