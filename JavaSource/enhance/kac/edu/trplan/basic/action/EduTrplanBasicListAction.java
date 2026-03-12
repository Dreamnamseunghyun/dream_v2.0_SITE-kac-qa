package enhance.kac.edu.trplan.basic.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.form.EduTrplanBasicListForm;
import enhance.kac.edu.trplan.basic.service.EduTrplanBasicListService;

/**
 * 초기교육훈련 - 목록 action
 * @author  hyosung
 * @version EduTrplanBasicListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrplanBasicList" name="eduTrplanBasicListForm"
 *                input="/enhance/kac/edu/trplan/basic/eduTrplanBasicList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduTrplanBasicList" path="/enhance/kac/edu/trplan/basic/eduTrplanBasicList.jsp"
 *                        redirect="false"
 */
public class EduTrplanBasicListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanBasicListForm eduTrplanBasicListForm=(EduTrplanBasicListForm) form;
        
        switch (eduTrplanBasicListForm.getStrutsAction())
        {
            case EduTrplanBasicListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrplanBasicListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanBasicListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrplanBasicListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanBasicListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrplanBasicListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("eduTrplanBasicList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrplanBasicListForm eduTrplanBasicListForm) throws IOException
    {
        super.setHeader(request, response, eduTrplanBasicListForm.getListId(), eduTrplanBasicListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduTrplanBasicListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduTrplanBasicListForm eduTrplanBasicListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrplanBasicListService eduTrplanBasicListService = (EduTrplanBasicListService) getBean("eduTrplanBasicListService");        

    	EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO = eduTrplanBasicListForm.getEduTrplanBasicCommonDTO();
    	eduTrplanBasicCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduTrplanBasicCommonDTO.setEduUsrPlanId(eduTrplanBasicListForm.getEduTrplanBasicCommonDTO().getEduUsrPlanId());
    	
    	eduTrplanBasicCommonDTO.setIsLoadMaxCount("Y".equals(eduTrplanBasicListForm.getIsLoadMaxCount())?true:false);
    	eduTrplanBasicCommonDTO.setFirstRow(eduTrplanBasicListForm.getFirstRow());
    	eduTrplanBasicCommonDTO.setOrderBy(eduTrplanBasicListForm.getOrderBy());
    	eduTrplanBasicCommonDTO.setDirection(eduTrplanBasicListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduTrplanBasicListService.findList(eduTrplanBasicCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduTrplanBasicListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanBasicListService.findTotalCount(eduTrplanBasicCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanBasicListForm.getListId(),eduTrplanBasicListForm.getCurrentPageId(), eduTrplanBasicListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }

}
