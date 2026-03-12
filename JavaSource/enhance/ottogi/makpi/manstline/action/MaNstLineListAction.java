package enhance.ottogi.makpi.manstline.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;
import enhance.ottogi.makpi.manstline.form.MaNstLineListForm;
import enhance.ottogi.makpi.manstline.service.MaNstLineListService;

/**
 * 무정지현황 Action
 * @author  kim21017
 * @version $Id: MaNstLineListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maNstLineList" name="maNstLineListForm"
 *                input="/enhance/ottogi/makpi/manstline/maNstLineList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maNstLineList" path="/enhance/ottogi/makpi/manstline/maNstLineList.jsp"
 *                        redirect="false"
 */
public class MaNstLineListAction extends AuthAction
{
    /** 무정지달성라인 조회 */
    public static final int LINE_GOAL_FIND 		= 1001;
    /** 무정지현황(과별누계) 조회 */
    public static final int LINE_SUM_FIND 		= 1002;
    /** 일자별 가동현황 조회 */
    public static final int LINE_DAY_FIND 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaNstLineListForm maNstLineListForm = (MaNstLineListForm) form;
        
        switch (maNstLineListForm.getStrutsAction())
        {
            case MaNstLineListAction.LINE_GOAL_FIND:
                findGoalList(request, maNstLineListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaNstLineListAction.LINE_SUM_FIND:
                findSumList(request, maNstLineListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaNstLineListAction.LINE_DAY_FIND:
                findDayList(request, maNstLineListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maNstLineList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * wogrid find
     * @author  kim2107
     * @version $Id: MaNstLineListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstLineListForm
     * @param response
     * @throws Exception
     */
    private void findGoalList(HttpServletRequest request, MaNstLineListForm maNstLineListForm, HttpServletResponse response) throws IOException
    {
    	MaNstLineListService maNstLineListService = (MaNstLineListService) getBean("maNstLineListService");        

    	MaNstLineListDTO maNstLineListDTO = maNstLineListForm.getMaNstLineListDTO();
    	maNstLineListDTO.setCompNo(getUser(request).getCompNo());
    	maNstLineListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maNstLineListService.findGoalList(maNstLineListDTO);

        super.makeJsonResult(resultList, request, response, maNstLineListForm.getListId());
	}
    
    /**
     * pmgrid find
     * @author  kim2107
     * @version $Id: MaNstLineListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstLineListForm
     * @param response
     * @throws Exception
     */
    private void findSumList(HttpServletRequest request, MaNstLineListForm maNstLineListForm, HttpServletResponse response) throws IOException
    {
    	MaNstLineListService maNstLineListService = (MaNstLineListService) getBean("maNstLineListService");        

    	MaNstLineListDTO maNstLineListDTO = maNstLineListForm.getMaNstLineListDTO();
    	maNstLineListDTO.setCompNo(getUser(request).getCompNo());
    	maNstLineListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maNstLineListService.findSumList(maNstLineListDTO);

        super.makeJsonResult(resultList, request, response, maNstLineListForm.getListId());
	}
    /**
     * ptgrid find
     * @author  kim2107
     * @version $Id: MaNstLineListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maNstLineListForm
     * @param response
     * @throws Exception
     */
    private void findDayList(HttpServletRequest request, MaNstLineListForm maNstLineListForm, HttpServletResponse response) throws IOException
    {
    	MaNstLineListService maNstLineListService = (MaNstLineListService) getBean("maNstLineListService");        

    	MaNstLineListDTO maNstLineListDTO = maNstLineListForm.getMaNstLineListDTO();
    	maNstLineListDTO.setCompNo(getUser(request).getCompNo());
    	maNstLineListDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maNstLineListService.findDayList(maNstLineListDTO);

        super.makeTreeJsonResult(resultList, request, response, maNstLineListForm.getListId());
//        super.makeJsonResult(resultList, request, response, maNstLineListForm.getListId());
	}
   
}
