package enhance.dymos.makpi.mawotopfive.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;
import enhance.dymos.makpi.mawotopfive.form.MaWoTopFiveListForm;
import enhance.dymos.makpi.mawotopfive.service.MaWoTopFiveListService;

/**
 * top5 - 목록 action
 * @author  kim21017
 * @version $Id: MaWoTopFiveListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoTopFiveList" name="maWoTopFiveListForm"
 *                input="/enhance/dymos/makpi/mawotopfive/maWoTopFiveList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoTopFiveList" path="/enhance/dymos/makpi/mawotopfive/maWoTopFiveList.jsp"
 *                        redirect="false"
 */
public class MaWoTopFiveListAction extends AuthAction
{
    /** 조회 */
    public static final int WO_RESULT_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoTopFiveListForm maWoTopFiveListForm = (MaWoTopFiveListForm) form;
        
        switch (maWoTopFiveListForm.getStrutsAction())
        {
            case MaWoTopFiveListAction.WO_RESULT_LIST_FIND:
            	findWoTopFiveList(request, maWoTopFiveListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoTopFiveListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoTopFiveListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoTopFiveListAction.BASE_GRID_EXPORT:
            	findWoTopFiveList(request, maWoTopFiveListForm,response, true);
            	returnActionForward =new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maWoTopFiveList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoTopFiveListForm maWoTopFiveListForm) throws IOException
    {
        super.setHeader(request, response, maWoTopFiveListForm.getListId(), maWoTopFiveListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaWoTopFiveListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoTopFiveListForm
     * @param excelExport 
     * @throws Exception
     */
    private void findWoTopFiveList(HttpServletRequest request, MaWoTopFiveListForm maWoTopFiveListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	MaWoTopFiveListService maWoTopFiveListService = (MaWoTopFiveListService) getBean("maWoTopFiveListService");        

    	MaWoTopFiveCommonDTO maWoTopFiveCommonDTO = maWoTopFiveListForm.getMaWoTopFiveCommonDTO();
    	maWoTopFiveCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maWoTopFiveListService.findWoTopFiveList(maWoTopFiveCommonDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, maWoTopFiveListForm.getListId());
    }
}
