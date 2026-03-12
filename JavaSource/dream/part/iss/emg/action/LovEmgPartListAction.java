package dream.part.iss.emg.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.iss.emg.dto.LovEmgPartListDTO;
import dream.part.iss.emg.form.LovEmgPartListForm;
import dream.part.iss.emg.service.LovEmgPartListService;

/**
 * 긴급출고자재 선택팝업
 * @author  ㅓㅕㅜㅎ7126
 * @version $Id:$
 * @since   1.0
 * 
 * @struts:action path="/lovEmgPartList" name="lovEmgPartListForm"
 *                input="/dream/part/iss/emg/lovEmgPartPopup.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="lovEmgPartPopup" path="/dream/part/iss/emg/lovEmgPartPopup.jsp"
 *                        redirect="false"
 */
public class LovEmgPartListAction extends AuthAction
{
    public static final int LOV_EMGPART_DEFAULT 	= 1001;
    
    public static final int LOV_EMGPART_FIND     	= 1002;
    /** 선택한 긴급자재 작업에 입력 */
    public static final int LOV_EMGPART_INPUT     	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEmgPartListForm lovEmgPartListForm = (LovEmgPartListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEmgPartListForm.getStrutsAction())
        {
            case LovEmgPartListAction.LOV_EMGPART_DEFAULT :
                returnActionForward = mapping.findForward("lovEmgPartPopup");
                break;
            case LovEmgPartListAction.LOV_EMGPART_FIND :
                findEmgPart(request, lovEmgPartListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEmgPartListAction.LOV_EMGPART_INPUT :
                inputEmgPart(request, lovEmgPartListForm,response);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case LovEmgPartListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEmgPartListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
            	returnActionForward = mapping.findForward("lovEmgPartPopup");
                break;
        }
        
        return returnActionForward;
    }

    /**
     * Input selected std Pointes
     * @param request
     * @param lovEmgPartListForm
     * @param response
     */
    private void inputEmgPart(HttpServletRequest request, LovEmgPartListForm lovEmgPartListForm,HttpServletResponse response) 
    {
        LovEmgPartListService lovEmgPartListService = (LovEmgPartListService)getBean("lovEmgPartListService");

    	String[] deleteRows = lovEmgPartListForm.getDeleteRows();    // sheet 내역
        LovEmgPartListDTO lovEmgPartListDTO = lovEmgPartListForm.getLovEmgPartListDTO();
        
    	lovEmgPartListService.inputEmgPart(deleteRows, getUser(request), lovEmgPartListDTO);
        
        setAjaxStatus(request);
		
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEmgPartListForm lovEmgPartListForm) throws IOException
    {
        super.setHeader(request, response, lovEmgPartListForm.getListId(),lovEmgPartListForm.getCurrentPageId()); 
    }

    /**
     * TAPARTS 를 검색한다.
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param lovEmgPartListForm
     */
    private void findEmgPart(HttpServletRequest request, LovEmgPartListForm lovEmgPartListForm,HttpServletResponse response) throws IOException
    {
    	LovEmgPartListService lovEmgPartListService = (LovEmgPartListService)getBean("lovEmgPartListService");
        
        LovEmgPartListDTO lovEmgPartListDTO = lovEmgPartListForm.getLovEmgPartListDTO();
        List resultList = lovEmgPartListService.findEmgPartList(lovEmgPartListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, lovEmgPartListForm.getListId());
    	
    }

}