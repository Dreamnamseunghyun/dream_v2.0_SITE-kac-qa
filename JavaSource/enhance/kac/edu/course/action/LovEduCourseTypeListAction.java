package enhance.kac.edu.course.action;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.asset.list.action.MaEqMstrListAction;
import dream.asset.list.form.MaEqMstrListForm;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;
import enhance.kac.edu.course.form.LovEduCourseTypeListForm;
import enhance.kac.edu.course.service.LovEduCourseTypeListService;

/**
 * 교육훈련과정 교육종류 LOV Action
 * @author  kyw
 * @version $Id: $
 * @since   1.0
 * 
 * @struts:action path="/lovEduCourseTypeList" name="lovEduCourseTypeListForm"
 *                input="/enhance/kac/edu/course/lovEduCourseTypeList.jsp" scope="request"
 *                validate="false"
 */
public class LovEduCourseTypeListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    public static final int LOV_EDU_TYPE_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduCourseTypeListForm lovEduCourseTypeListForm = (LovEduCourseTypeListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduCourseTypeListForm.getStrutsAction())
        {
            case LovEduCourseTypeListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduCourseTypeListAction.LOV_EDU_TYPE_FIND :
                findList(request, lovEduCourseTypeListForm,response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduCourseTypeListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduCourseTypeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                break;
        }
        
        return returnActionForward;
    }
    
    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduCourseTypeListForm lovEduCourseTypeListForm) throws IOException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException
    {
        super.setHeader(request, response, lovEduCourseTypeListForm.getListId(), lovEduCourseTypeListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduCourseTypeListForm lovEduCourseTypeListForm,HttpServletResponse response,boolean excelExport) throws IOException
    {
        LovEduCourseTypeListService lovEduCourseTypeListService = (LovEduCourseTypeListService)getBean("lovEduCourseTypeListService");
        LovEduCourseTypeListDTO lovEduCourseTypeListDTO = lovEduCourseTypeListForm.getLovEduCourseTypeListDTO();
        List resultList = lovEduCourseTypeListService.findList(getUser(request), lovEduCourseTypeListDTO);
        
        super.makeJsonResult(resultList, request, response, lovEduCourseTypeListForm.getListId());
    }
}
