package enhance.kac.edu.course.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;
import enhance.kac.edu.course.form.LovEduCourseCertListForm;
import enhance.kac.edu.course.service.LovEduCourseCertListService;


/**
 * 교육훈련과정 팝업
 * @author  hyosung
 * @version $Id: LovEduCourseCertListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduCourseCertList" name="lovEduCourseCertListForm"
 *                input="/enhance/kac/edu/course/lovEduCourseCertList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduCourseCertListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduCourseCertListForm lovEduCourseCertListForm = (LovEduCourseCertListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduCourseCertListForm.getStrutsAction())
        {
            case LovEduCourseCertListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduCourseCertListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduCourseCertListForm,response,true);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduCourseCertListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduCourseCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduCourseCertListForm lovEduCourseCertListForm) throws IOException
    {
        super.setHeader(request, response, lovEduCourseCertListForm.getListId(),lovEduCourseCertListForm.getCurrentPageId()); 
    }

    /**
     * 교육훈련과정
     * @author  hyosung
     * @version $Id: LovEduCourseCertListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovEduCourseCertListForm
     */
    private void findList(HttpServletRequest request,
            LovEduCourseCertListForm lovEduCourseCertListForm,HttpServletResponse response,boolean excelExport) throws IOException
    {
        LovEduCourseCertListService lovEduCourseCertListService = (LovEduCourseCertListService)getBean("lovEduCourseCertListService");
        LovEduCourseCertListDTO lovEduCourseCertListDTO = lovEduCourseCertListForm.getLovEduCourseCertListDTO();
        

        lovEduCourseCertListDTO.setIsLoadMaxCount("Y".equals(lovEduCourseCertListForm.getIsLoadMaxCount())?true:false);
        lovEduCourseCertListDTO.setFirstRow(lovEduCourseCertListForm.getFirstRow());
        lovEduCourseCertListDTO.setOrderBy(lovEduCourseCertListForm.getOrderBy());
        lovEduCourseCertListDTO.setDirection(lovEduCourseCertListForm.getDirection());
        
        List resultList = lovEduCourseCertListService.findList(lovEduCourseCertListDTO,getUser(request),lovEduCourseCertListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduCourseCertListForm.getListId());
    }
   

}
