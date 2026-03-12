package enhance.kac.edu.trainrecord.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordCrsListForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCrsListService;

/**
 * 교육훈련기록부 - 목록 action
 * @author  hyosung
 * @version EduTrainRecordCrsListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrainRecordCrsList" name="eduTrainRecordCrsListForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordCrsList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordCrsListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordCrsListForm eduTrainRecordCrsListForm=(EduTrainRecordCrsListForm) form;
        
        switch (eduTrainRecordCrsListForm.getStrutsAction())
        {
            case EduTrainRecordCrsListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrainRecordCrsListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordCrsListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrainRecordCrsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordCrsListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrainRecordCrsListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrainRecordCrsListForm eduTrainRecordCrsListForm) throws IOException
    {
        super.setHeader(request, response, eduTrainRecordCrsListForm.getListId(), eduTrainRecordCrsListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduTrainRecordCrsListForm eduTrainRecordCrsListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrainRecordCrsListService eduTrainRecordCrsListService = (EduTrainRecordCrsListService) getBean("eduTrainRecordCrsListService");        

    	EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO = eduTrainRecordCrsListForm.getEduTrainRecordCrsCommonDTO();
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordCrsListForm.getEduTrainRecordCommonDTO();
    	
    	eduTrainRecordCrsCommonDTO.setIsLoadMaxCount("Y".equals(eduTrainRecordCrsListForm.getIsLoadMaxCount())?true:false);
    	eduTrainRecordCrsCommonDTO.setFirstRow(eduTrainRecordCrsListForm.getFirstRow());
    	eduTrainRecordCrsCommonDTO.setOrderBy(eduTrainRecordCrsListForm.getOrderBy());
    	eduTrainRecordCrsCommonDTO.setDirection(eduTrainRecordCrsListForm.getDirection());
    	
        List resultList = eduTrainRecordCrsListService.findList(eduTrainRecordCommonDTO, eduTrainRecordCrsCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrainRecordCrsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrainRecordCrsListService.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordCrsCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrainRecordCrsListForm.getListId(),eduTrainRecordCrsListForm.getCurrentPageId(), eduTrainRecordCrsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
