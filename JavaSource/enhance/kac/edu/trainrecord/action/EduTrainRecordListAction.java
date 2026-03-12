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
import enhance.kac.edu.trainrecord.form.EduTrainRecordListForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordListService;

/**
 * 교육훈련기록부 - 목록 action
 * @author  hyosung
 * @version EduTrainRecordListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrainRecordList" name="eduTrainRecordListForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordListForm eduTrainRecordListForm=(EduTrainRecordListForm) form;
        
        switch (eduTrainRecordListForm.getStrutsAction())
        {
            case EduTrainRecordListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrainRecordListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrainRecordListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrainRecordListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrainRecordListForm eduTrainRecordListForm) throws IOException
    {
        super.setHeader(request, response, eduTrainRecordListForm.getListId(), eduTrainRecordListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduTrainRecordListForm eduTrainRecordListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrainRecordListService eduTrainRecordListService = (EduTrainRecordListService) getBean("eduTrainRecordListService");        

    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordListForm.getEduTrainRecordCommonDTO();
    	eduTrainRecordCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduTrainRecordCommonDTO.setIsLoadMaxCount("Y".equals(eduTrainRecordListForm.getIsLoadMaxCount())?true:false);
    	eduTrainRecordCommonDTO.setFirstRow(eduTrainRecordListForm.getFirstRow());
    	eduTrainRecordCommonDTO.setOrderBy(eduTrainRecordListForm.getOrderBy());
    	eduTrainRecordCommonDTO.setDirection(eduTrainRecordListForm.getDirection());
    	
        List resultList = eduTrainRecordListService.findList(eduTrainRecordCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrainRecordListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrainRecordListService.findTotalCount(eduTrainRecordCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrainRecordListForm.getListId(),eduTrainRecordListForm.getCurrentPageId(), eduTrainRecordListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
