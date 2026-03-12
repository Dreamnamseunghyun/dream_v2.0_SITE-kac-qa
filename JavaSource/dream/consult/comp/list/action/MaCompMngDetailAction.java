package dream.consult.comp.list.action;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.MwareConfig;
import common.config.service.ConfigService;
import common.struts.AuthAction;
import common.struts.BaseAction;
import common.struts.ConsultAuthAction;
import dream.consult.comp.list.dto.MaCompMngDetailDTO;
import dream.consult.comp.list.form.MaCompMngDetailForm;
import dream.consult.comp.list.service.MaCompMngDetailService;
import dream.mgr.user.dto.MaUserCommonDTO;
import dream.mgr.user.service.MaUserListService;

/**
 * 회사설정 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaCompMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maCompMngDetail" name="maCompMngDetailForm"
 *                input="/dream/consult/comp/list/maCompMngDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maCompMngDetail" path="/dream/consult/comp/list/maCompMngDetail.jsp"
 *                        redirect="false"
 */
public class MaCompMngDetailAction extends ConsultAuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int COMP_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int COMP_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int COMP_DETAIL_UPDATE 		= 1003;
    /** 환경변수로딩 */
    public static final int COMP_CONFIG_RELOAD      = 1004;
    /** 전사원 암호 재설정 (사번으로) */
    public static final int COMP_PWRESET_RELOAD     = 1005;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaCompMngDetailForm maCompMngDetailForm = (MaCompMngDetailForm) form;
        
        switch (maCompMngDetailForm.getStrutsAction())
        {
            case MaCompMngDetailAction.COMP_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maCompMngDetailForm);
                returnActionForward = mapping.findForward("maCompMngDetail");
                break;
            case MaCompMngDetailAction.COMP_DETAIL_INPUT:
            	insertDetail(maCompMngDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaCompMngDetailAction.COMP_DETAIL_UPDATE:
            	updateDetail(maCompMngDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaCompMngDetailAction.COMP_CONFIG_RELOAD:
                reloadConfig(maCompMngDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaCompMngDetailAction.COMP_PWRESET_RELOAD:
                resetPassword(maCompMngDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
            	// 페이지 조회
                returnActionForward = mapping.findForward("maCompMngDetail");
                break;
        }

        return returnActionForward;
    }

    private void resetPassword(MaCompMngDetailForm maCompMngDetailForm, HttpServletRequest request) 
    {
    	MaUserListService maUserListService = (MaUserListService) getBean("maUserListService");        

    	MaUserCommonDTO maUserCommonDTO =  new MaUserCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	maUserCommonDTO.setFilterCompNo(maCompMngDetailForm.getMaCompMngCommonDTO().getCompNo());
    	maUserCommonDTO.setCompNo(maCompMngDetailForm.getMaCompMngCommonDTO().getCompNo());
    	
    	maUserListService.resetPassword(maUserCommonDTO, getUser(request));
	}

	private void reloadConfig(MaCompMngDetailForm maCompMngDetailForm, HttpServletRequest request)
    {
        ConfigService configService = (ConfigService) BaseAction.ctx.getBean("configService");
        configService.loadConfig();
        setAjaxStatus(request);
    }

    /**
     * 회사설정 상세 조회
     * @author kim2107
     * @version $Id: MaCompMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maCompMngDetailForm
     */
    private void findDetail(HttpServletRequest request, MaCompMngDetailForm maCompMngDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaCompMngDetailService maCompMngDetailService = (MaCompMngDetailService)getBean("maCompMngDetailService");
        
        // 조회된 상세 부분
        MaCompMngDetailDTO maCompMngDetailDTO = maCompMngDetailService.findDetail(maCompMngDetailForm.getMaCompMngCommonDTO(),getUser(request));
        
        // 조회된 상세  셋팅한다.
        maCompMngDetailForm.setMaCompMngDetailDTO(maCompMngDetailDTO);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaCompMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCompMngDetailForm
     * @param request
     */
    private void insertDetail(MaCompMngDetailForm maCompMngDetailForm, HttpServletRequest request) throws Exception
    {
        MaCompMngDetailService maCompMngDetailService = (MaCompMngDetailService) getBean("maCompMngDetailService");
        
        MaCompMngDetailDTO maCompMngDetailDTO = maCompMngDetailForm.getMaCompMngDetailDTO();
        
        maCompMngDetailDTO.setEnterBy(getUser(request).getUserId());
        
        maCompMngDetailService.insertDetail(maCompMngDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaCompMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCompMngDetailForm
     * @param request
     */
    private void updateDetail(MaCompMngDetailForm maCompMngDetailForm, HttpServletRequest request) throws Exception
    {
    	MaCompMngDetailService maCompMngDetailService = (MaCompMngDetailService) getBean("maCompMngDetailService");
        
        MaCompMngDetailDTO maCompMngDetailDTO = maCompMngDetailForm.getMaCompMngDetailDTO();
        
        maCompMngDetailDTO.setEnterBy(getUser(request).getUserId());
        
        maCompMngDetailService.updateDetail(maCompMngDetailDTO,getUser(request));

        
        setAjaxStatus(request);
    }
}