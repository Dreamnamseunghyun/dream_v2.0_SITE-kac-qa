package enhance.kac.edu.trplan.routine.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.form.EduTrplanRoutineListForm;
import enhance.kac.edu.trplan.routine.service.EduTrplanRoutineListService;

/**
 * 정기교육훈련 - 목록 action
 * @author  hyosung
 * @version EduTrplanRoutineListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrplanRoutineList" name="eduTrplanRoutineListForm"
 *                input="/enhance/kac/edu/trplan/routine/eduTrplanRoutineList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduTrplanRoutineList" path="/enhance/kac/edu/trplan/routine/eduTrplanRoutineList.jsp"
 *                        redirect="false"
 */
public class EduTrplanRoutineListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
  
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanRoutineListForm eduTrplanRoutineListForm=(EduTrplanRoutineListForm) form;
        
        switch (eduTrplanRoutineListForm.getStrutsAction())
        {
            case EduTrplanRoutineListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrplanRoutineListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanRoutineListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrplanRoutineListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanRoutineListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrplanRoutineListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
           default:
                returnActionForward = mapping.findForward("eduTrplanRoutineList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrplanRoutineListForm eduTrplanRoutineListForm) throws IOException
    {
        super.setHeader(request, response, eduTrplanRoutineListForm.getListId(), eduTrplanRoutineListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduTrplanRoutineListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduTrplanRoutineListForm eduTrplanRoutineListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrplanRoutineListService eduTrplanRoutineListService = (EduTrplanRoutineListService) getBean("eduTrplanRoutineListService");        

    	EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO = eduTrplanRoutineListForm.getEduTrplanRoutineCommonDTO();
    	eduTrplanRoutineCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduTrplanRoutineCommonDTO.setEduUsrPlanId(eduTrplanRoutineListForm.getEduTrplanRoutineCommonDTO().getEduUsrPlanId());
    	
    	eduTrplanRoutineCommonDTO.setIsLoadMaxCount("Y".equals(eduTrplanRoutineListForm.getIsLoadMaxCount())?true:false);
    	eduTrplanRoutineCommonDTO.setFirstRow(eduTrplanRoutineListForm.getFirstRow());
    	eduTrplanRoutineCommonDTO.setOrderBy(eduTrplanRoutineListForm.getOrderBy());
    	eduTrplanRoutineCommonDTO.setDirection(eduTrplanRoutineListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduTrplanRoutineListService.findList(eduTrplanRoutineCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduTrplanRoutineListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanRoutineListService.findTotalCount(eduTrplanRoutineCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanRoutineListForm.getListId(),eduTrplanRoutineListForm.getCurrentPageId(), eduTrplanRoutineListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
