package dream.asset.loc.time.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowListDTO;
import dream.asset.loc.time.form.MaLineTimeDowListForm;
import dream.asset.loc.time.service.MaLineTimeDowListService;

/**
 * 요일별 설정 목록
 * @author  kim21017
 * @version $Id: MaLineTimeDowListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maLineTimeDowList" name="maLineTimeDowListForm"
 *                input="/dream/asset/loc/time/maLineTimeDowList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maLineTimeDowList" path="/dream/asset/loc/time/maLineTimeDowList.jsp"
 *                        redirect="false"
 */
public class MaLineTimeDowListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int LINE_DOW_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int LINE_DOW_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaLineTimeDowListForm maLineTimeDowListForm = (MaLineTimeDowListForm) form;
        
        switch (maLineTimeDowListForm.getStrutsAction())
        {
        
            case MaLineTimeDowListAction.LINE_DOW_LIST_FIND:
                findDowList(request,response, maLineTimeDowListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaLineTimeDowListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maLineTimeDowListForm.getListId(), maLineTimeDowListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaLineTimeDowListAction.LINE_DOW_LIST_DELETE:
            	deleteDowList(request,maLineTimeDowListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaLineTimeDowListAction.BASE_GRID_EXPORT:
            	findDowList(request,response, maLineTimeDowListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maLineTimeDowList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaLineTimeDowListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maLineTimeDowListForm
     * @throws Exception
     */
    private void findDowList(HttpServletRequest request,HttpServletResponse response, MaLineTimeDowListForm maLineTimeDowListForm) throws Exception
    {
        MaLineTimeDowListService maLineTimeDowListService = (MaLineTimeDowListService) getBean("maLineTimeDowListService");
        MaLineTimeCommonDTO maLineTimeCommonDTO = maLineTimeDowListForm.getMaLineTimeCommonDTO();
        MaLineTimeDowListDTO maLineTimeDowListDTO = maLineTimeDowListForm.getMaLineTimeDowListDTO();
        List resultList = maLineTimeDowListService.findDowList(maLineTimeCommonDTO, maLineTimeDowListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maLineTimeDowListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaLineTimeDowListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maLineTimeDowListForm
     * @throws Exception
     */
    private void deleteDowList(HttpServletRequest request, MaLineTimeDowListForm maLineTimeDowListForm) throws Exception
    {
    	MaLineTimeDowListService maLineTimeDowListService = (MaLineTimeDowListService) getBean("maLineTimeDowListService");
        
    	String[] deleteRows = maLineTimeDowListForm.getDeleteRows();
    
    	maLineTimeDowListService.deleteDowList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}