package enhance.dymos.mawo.madaily.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.form.MaWoDailyWoListForm;
import enhance.dymos.mawo.madaily.service.MaWoDailyWoListService;

/**
 * 일일작업확인 - 작업목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maWoDailyWoList" name="maWoDailyWoListForm"
 *                input="/enhance/dymos/mawo/madaily/maWoDailyWoList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoDailyWoList" path="/enhance/dymos/mawo/madaily/maWoDailyWoList.jsp"
 *                        redirect="false"
 */
public class MaWoDailyWoListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND         = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoDailyWoListForm maWoDailyWoListForm = (MaWoDailyWoListForm) form;
        
        switch (maWoDailyWoListForm.getStrutsAction())
        {
            case MaWoDailyWoListAction.LIST_FIND:
            	findList(request, maWoDailyWoListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoDailyWoListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoDailyWoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maWoDailyWoList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoDailyWoListForm maWoDailyWoListForm) throws IOException
    {
        super.setHeader(request, response, maWoDailyWoListForm.getListId(), maWoDailyWoListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDailyWoListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoDailyWoListForm maWoDailyWoListForm, HttpServletResponse response) throws IOException
    {
    	MaWoDailyWoListService maWoDailyWoListService = (MaWoDailyWoListService) getBean("maWoDailyWoListService");        

    	MaWoDailyCommonDTO maWoDailyCommonDTO = maWoDailyWoListForm.getMaWoDailyCommonDTO();
    	maWoDailyCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = maWoDailyWoListService.findList(maWoDailyCommonDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoDailyWoListForm.getListId());
    }
   
}
