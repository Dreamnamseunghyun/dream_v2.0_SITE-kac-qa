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
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordCertListForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCertListService;

/**
 * 교육훈련기록부 - 목록 action
 * @author  hyosung
 * @version EduTrainRecordCertListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrainRecordCertList" name="eduTrainRecordCertListForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordCertList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordCertListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordCertListForm eduTrainRecordCertListForm=(EduTrainRecordCertListForm) form;
        
        switch (eduTrainRecordCertListForm.getStrutsAction())
        {
            case EduTrainRecordCertListAction.EDU_LIST_FIND:
            	findBdList(request, eduTrainRecordCertListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordCertListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrainRecordCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrainRecordCertListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduTrainRecordCertListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrainRecordCertListForm eduTrainRecordCertListForm) throws IOException
    {
        super.setHeader(request, response, eduTrainRecordCertListForm.getListId(), eduTrainRecordCertListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduTrainRecordCertListForm eduTrainRecordCertListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrainRecordCertListService eduTrainRecordCertListService = (EduTrainRecordCertListService) getBean("eduTrainRecordCertListService");        

    	EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO = eduTrainRecordCertListForm.getEduTrainRecordCertCommonDTO();
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordCertListForm.getEduTrainRecordCommonDTO();
    	
    	eduTrainRecordCertCommonDTO.setIsLoadMaxCount("Y".equals(eduTrainRecordCertListForm.getIsLoadMaxCount())?true:false);
    	eduTrainRecordCertCommonDTO.setFirstRow(eduTrainRecordCertListForm.getFirstRow());
    	eduTrainRecordCertCommonDTO.setOrderBy(eduTrainRecordCertListForm.getOrderBy());
    	eduTrainRecordCertCommonDTO.setDirection(eduTrainRecordCertListForm.getDirection());
    	
        List resultList = eduTrainRecordCertListService.findList(eduTrainRecordCommonDTO, eduTrainRecordCertCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrainRecordCertListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrainRecordCertListService.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordCertCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrainRecordCertListForm.getListId(),eduTrainRecordCertListForm.getCurrentPageId(), eduTrainRecordCertListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
