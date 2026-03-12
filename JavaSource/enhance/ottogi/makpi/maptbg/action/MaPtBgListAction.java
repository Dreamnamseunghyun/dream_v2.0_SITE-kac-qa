package enhance.ottogi.makpi.maptbg.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.makpi.maptbg.dto.MaPtBgListDTO;
import enhance.ottogi.makpi.maptbg.form.MaPtBgListForm;
import enhance.ottogi.makpi.maptbg.service.MaPtBgListService;

/**
 * 과별고장분석 Action
 * @author  kim21017
 * @version $Id: MaPtBgListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maPtBgList" name="maPtBgListForm"
 *                input="/enhance/ottogi/makpi/maptbg/maPtBgList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtBgList" path="/enhance/ottogi/makpi/maptbgmaPtBgList.jsp"
 *                        redirect="false"
 */
public class MaPtBgListAction extends AuthAction
{
    /** 조회 */
    public static final int PTBG_LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtBgListForm maPtBgListForm = (MaPtBgListForm) form;
        
        switch (maPtBgListForm.getStrutsAction())
        {
            case MaPtBgListAction.PTBG_LIST_FIND:
                findBmList(request, maPtBgListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maPtBgList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 그리드 find
     * @author  kim2107
     * @version $Id: MaPtBgListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPtBgListForm
     * @param response
     * @throws Exception
     */
    private void findBmList(HttpServletRequest request, MaPtBgListForm maPtBgListForm, HttpServletResponse response) throws IOException
    {
    	MaPtBgListService maPtBgListService = (MaPtBgListService) getBean("maPtBgListService");        

    	MaPtBgListDTO maPtBgListDTO = maPtBgListForm.getMaPtBgListDTO();
    	maPtBgListDTO.setCompNo(getUser(request).getCompNo());
    	maPtBgListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maPtBgListService.findBmList(maPtBgListDTO,getUser(request));

        super.makeTreeJsonResult(resultList, request, response, maPtBgListForm.getListId());
//        super.makeJsonResult(resultList, request, response, maPtBgListForm.getListId());
	}
}
