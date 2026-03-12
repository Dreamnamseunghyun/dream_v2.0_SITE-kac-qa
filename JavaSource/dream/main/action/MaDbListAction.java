package dream.main.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.main.dto.MaDbListDTO;
import dream.main.form.MaDbListForm;
import dream.main.service.MaDbListService;

/**
 * Dashboard Alarm List - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maDbList" name="maDbListForm"
 *                input="/dream/main/maDbList.jsp" scope="request"
 *                validate="false"
 */
public class MaDbListAction extends AuthAction
{
    public static final int DASHBOARD_LIST_FIND  = 1001;
    public static final int DASHBOARD_LIST_FIND2 = 1002;
    public static final int DASHBOARD_LIST_FIND3 = 1003;
    public static final int DASHBOARD_LIST_FIND4 = 1004;
    public static final int DASHBOARD_LIST_FIND5 = 1005;
    public static final int DASHBOARD_LIST_FIND6 = 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaDbListForm maDbListForm = (MaDbListForm) form;
        
        switch (maDbListForm.getStrutsAction())
        {
            case MaDbListAction.BASE_SET_HEADER:
                setHeader(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDbListAction.DASHBOARD_LIST_FIND:
                findList(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            case MaDbListAction.DASHBOARD_LIST_FIND2:
                findList2(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            case MaDbListAction.DASHBOARD_LIST_FIND3:
                findList3(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            case MaDbListAction.DASHBOARD_LIST_FIND4:
                findList4(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            case MaDbListAction.DASHBOARD_LIST_FIND5:
                findList5(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            case MaDbListAction.DASHBOARD_LIST_FIND6:
                findList6(request, response, maDbListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;                     
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws IOException
    {
        super.setHeader(request, response, maDbListForm.getListId(), maDbListForm.getCurrentPageId()); 
    }    
    
    private void findList(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
    	MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
    	MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();

        List resultList = maDbListService.findDbList(maDbListDTO, getUser(request));

        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }

    private void findList2(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
        MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
        MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();
        
        List resultList = maDbListService.findDbList2(maDbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }
    
    private void findList3(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
        MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
        MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();
        
        List resultList = maDbListService.findDbList3(maDbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }
    
    private void findList4(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
        MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
        MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();
        
        List resultList = maDbListService.findDbList4(maDbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }
    
    private void findList5(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
        MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
        MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();
        
        List resultList = maDbListService.findDbList5(maDbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }
    
    private void findList6(HttpServletRequest request, HttpServletResponse response, MaDbListForm maDbListForm) throws Exception
    {
        MaDbListService maDbListService = (MaDbListService) getBean("maDbListService");        
        MaDbListDTO maDbListDTO = maDbListForm.getMaDbListDTO();
        
        List resultList = maDbListService.findDbList6(maDbListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, maDbListForm.getListId());
    }
}
