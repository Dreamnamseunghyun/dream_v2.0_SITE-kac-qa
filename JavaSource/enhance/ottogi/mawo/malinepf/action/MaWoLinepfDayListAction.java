package enhance.ottogi.mawo.malinepf.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.form.MaWoLinepfDayListForm;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDayListService;

/**
 * 라인가동내역 일별 목록
 * @author  kim21017
 * @version $Id: MaWoLinepfDayListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoLinepfDayList" name="maWoLinepfDayListForm"
 *                input="/enhance/ottogi/mawo/malinepf/maWoLinepfDayList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoLinepfDayList" path="/enhance/ottogi/mawo/malinepf/maWoLinepfDayList.jsp"
 *                        redirect="false"
 */
public class MaWoLinepfDayListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_LINEPF_DAY_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoLinepfDayListForm maWoLinepfDayListForm = (MaWoLinepfDayListForm) form;
        
        switch (maWoLinepfDayListForm.getStrutsAction())
        {
        
            case MaWoLinepfDayListAction.WO_LINEPF_DAY_LIST_FIND:
                findCraftList(request,response, maWoLinepfDayListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoLinepfDayListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maWoLinepfDayListForm.getListId(), maWoLinepfDayListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maWoLinepfDayList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaWoLinepfDayListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoLinepfDayListForm
     * @throws Exception
     */
    private void findCraftList(HttpServletRequest request,HttpServletResponse response, MaWoLinepfDayListForm maWoLinepfDayListForm) throws Exception
    {
        MaWoLinepfDayListService maWoLinepfDayListService = (MaWoLinepfDayListService) getBean("maWoLinepfDayListService");
        MaWoLinepfCommonDTO maWoLinepfCommonDTO = maWoLinepfDayListForm.getMaWoLinepfCommonDTO();
        
        List resultList = maWoLinepfDayListService.findCraftList(maWoLinepfCommonDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, maWoLinepfDayListForm.getListId());
    }
 
}