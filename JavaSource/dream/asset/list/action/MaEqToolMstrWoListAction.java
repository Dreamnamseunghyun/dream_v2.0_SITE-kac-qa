package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;
import dream.asset.list.form.MaEqToolMstrWoListForm;
import dream.asset.list.service.MaEqToolMstrWoListService;

/**
 * 측정기기이력 목록
 * @author  kim21017
 * @version $Id: MaEqToolMstrWoListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqToolMstrWoList" name="maEqToolMstrWoListForm"
 *                input="/dream/asset/list/maEqToolMstrWoList.jsp" scope="request"
 *                validate="false"
 */
public class MaEqToolMstrWoListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_WO_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_WO_LIST_DELETE 			= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqToolMstrWoListForm maEqToolMstrWoListForm = (MaEqToolMstrWoListForm) form;
        
        switch (maEqToolMstrWoListForm.getStrutsAction())
        {
            case MaEqToolMstrWoListAction.EQ_MSTR_WO_LIST_FIND:
                findToolWoList(request,response, maEqToolMstrWoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqToolMstrWoListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqToolMstrWoListForm.getListId(), maEqToolMstrWoListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqToolMstrWoListAction.EQ_MSTR_WO_LIST_DELETE:
            	deleteCalList(request,maEqToolMstrWoListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqToolMstrWoListAction.BASE_GRID_EXPORT:
            	findToolWoList(request,response, maEqToolMstrWoListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findToolWoList(HttpServletRequest request,HttpServletResponse response, MaEqToolMstrWoListForm maEqToolMstrWoListForm) throws Exception
    {
        MaEqToolMstrWoListService maEqToolMstrWoListService = (MaEqToolMstrWoListService) getBean("maEqToolMstrWoListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrWoListForm.getMaEqMstrCommonDTO();
        MaEqToolMstrWoListDTO maEqToolMstrWoListDTO = maEqToolMstrWoListForm.getMaEqToolMstrWoListDTO();
        
        List resultList = maEqToolMstrWoListService.findSpecList(maEqMstrCommonDTO, maEqToolMstrWoListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqToolMstrWoListForm.getListId());
    }
    
    private void deleteCalList(HttpServletRequest request, MaEqToolMstrWoListForm maEqToolMstrWoListForm) throws Exception
    {
    	MaEqToolMstrWoListService maEqToolMstrWoListService = (MaEqToolMstrWoListService) getBean("maEqToolMstrWoListService");
        
    	String[] deleteRows = maEqToolMstrWoListForm.getDeleteRows();
    
    	maEqToolMstrWoListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}