package enhance.ottogi.mawo.malinepf.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.form.MaWoLinepfListForm;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfListService;

/**
 * 라인가동내역 - 목록 action
 * @author  kim21017
 * @version $Id: MaWoLinepfListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoLinepfList" name="maWoLinepfListForm"
 *                input="/enhance/ottogi/mawo/malinepf/maWoLinepfList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoLinepfList" path="/enhance/ottogi/mawo/malinepf/maWoLinepfList.jsp"
 *                        redirect="false"
 */
public class MaWoLinepfListAction extends AuthAction
{
    /** 조회 */
    public static final int WO_LINEPF_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoLinepfListForm maWoLinepfListForm = (MaWoLinepfListForm) form;
        
        switch (maWoLinepfListForm.getStrutsAction())
        {
            case MaWoLinepfListAction.WO_LINEPF_LIST_FIND:
            	findWoLinepfList(request, maWoLinepfListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoLinepfListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoLinepfListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maWoLinepfList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoLinepfListForm maWoLinepfListForm) throws IOException
    {
        super.setHeader(request, response, maWoLinepfListForm.getListId(), maWoLinepfListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaWoLinepfListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoLinepfListForm
     * @throws Exception
     */
    private void findWoLinepfList(HttpServletRequest request, MaWoLinepfListForm maWoLinepfListForm, HttpServletResponse response) throws IOException
    {
    	MaWoLinepfListService maWoLinepfListService = (MaWoLinepfListService) getBean("maWoLinepfListService");        

    	MaWoLinepfCommonDTO maWoLinepfCommonDTO = maWoLinepfListForm.getMaWoLinepfCommonDTO();
    	maWoLinepfCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maWoLinepfListService.findWoLinepfList(maWoLinepfCommonDTO);
        super.makeJsonResult(resultList, request, response, maWoLinepfListForm.getListId());
    }

}
