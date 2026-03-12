package enhance.dymos.makpi.mabmactlist.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;
import enhance.dymos.makpi.mabmactlist.form.MaBmActListForm;
import enhance.dymos.makpi.mabmactlist.service.MaBmActListService;

/**
 * 고장조치작업 Action
 * @author  kim21017
 * @version $Id: MaBmActListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmActList" name="maBmActListForm"
 *                input="/enhance/dymos/makpi/mabmactlist/maBmActList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmActList" path="/enhance/dymos/makpi/mabmactlist/maBmActList.jsp"
 *                        redirect="false"
 */
public class MaBmActListAction extends AuthAction
{
    /** 조회 */
    public static final int BM_LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmActListForm maBmActListForm = (MaBmActListForm) form;
        
        switch (maBmActListForm.getStrutsAction())
        {
            case MaBmActListAction.BM_LIST_FIND:
                findBmActList(request, maBmActListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmActListAction.BASE_SET_HEADER:
                setHeader(request, response, maBmActListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmActListAction.BASE_GRID_EXPORT:
            	findBmActList(request, maBmActListForm, response);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maBmActList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaBmActListForm maBmActListForm) throws IOException
    {
        super.setHeader(request, response, maBmActListForm.getListId(),maBmActListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaBmActListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmActListForm
     * @param response
     * @throws Exception
     */
    private void findBmActList(HttpServletRequest request, MaBmActListForm maBmActListForm, HttpServletResponse response) throws IOException
    {
    	MaBmActListService maBmActListService = (MaBmActListService) getBean("maBmActListService");        

    	MaBmActListDTO maBmActListDTO = maBmActListForm.getMaBmActListDTO();
    	maBmActListDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maBmActListService.findBmActList(maBmActListDTO,getUser(request));

        super.makeJsonResult(resultList, request, response, maBmActListForm.getListId());
	}
}
