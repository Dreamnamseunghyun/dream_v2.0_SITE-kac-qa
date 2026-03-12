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
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordWorkListForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordWorkListService;

/**
 * 교육훈련기록부 - 목록 action
 * @author  hyosung
 * @version EduTrainRecordWorkListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrainRecordWorkList" name="eduTrainRecordWorkListForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordWorkList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordWorkListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordWorkListForm eduTrainRecordWorkListForm=(EduTrainRecordWorkListForm) form;
        
        switch (eduTrainRecordWorkListForm.getStrutsAction())
        {
            case EduTrainRecordWorkListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrainRecordWorkListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordWorkListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrainRecordWorkListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordWorkListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrainRecordWorkListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrainRecordWorkListForm eduTrainRecordWorkListForm) throws IOException
    {
        super.setHeader(request, response, eduTrainRecordWorkListForm.getListId(), eduTrainRecordWorkListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduTrainRecordWorkListForm eduTrainRecordWorkListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrainRecordWorkListService eduTrainRecordWorkListService = (EduTrainRecordWorkListService) getBean("eduTrainRecordWorkListService");        

    	EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO = eduTrainRecordWorkListForm.getEduTrainRecordWorkCommonDTO();
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordWorkListForm.getEduTrainRecordCommonDTO();
    	
    	eduTrainRecordWorkCommonDTO.setIsLoadMaxCount("Y".equals(eduTrainRecordWorkListForm.getIsLoadMaxCount())?true:false);
    	eduTrainRecordWorkCommonDTO.setFirstRow(eduTrainRecordWorkListForm.getFirstRow());
    	eduTrainRecordWorkCommonDTO.setOrderBy(eduTrainRecordWorkListForm.getOrderBy());
    	eduTrainRecordWorkCommonDTO.setDirection(eduTrainRecordWorkListForm.getDirection());
    	
        List resultList = eduTrainRecordWorkListService.findList(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrainRecordWorkListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrainRecordWorkListService.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrainRecordWorkListForm.getListId(),eduTrainRecordWorkListForm.getCurrentPageId(), eduTrainRecordWorkListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
