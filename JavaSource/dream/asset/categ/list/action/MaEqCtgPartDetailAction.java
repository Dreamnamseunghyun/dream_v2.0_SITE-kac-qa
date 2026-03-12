package dream.asset.categ.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartDetailDTO;
import dream.asset.categ.list.form.MaEqCtgPartDetailForm;
import dream.asset.categ.list.service.MaEqCtgPartDetailService;

/**
 * 설비종류별 부품
 * @author  kim21017
 * @version $Id: MaEqCtgPartDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqCtgPartDetail" name="maEqCtgPartDetailForm"
 *                input="/dream/asset/categ/list/maEqCtgPartDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqCtgPartDetail" path="/dream/asset/categ/list/maEqCtgPartDetail.jsp"
 *                        redirect="false"
 */
public class MaEqCtgPartDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_CTG_PART_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_CTG_PART_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_CTG_PART_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqCtgPartDetailForm maEqCtgPartDetailForm = (MaEqCtgPartDetailForm) form;
        switch (maEqCtgPartDetailForm.getStrutsAction())
        {
            case MaEqCtgPartDetailAction.EQ_CTG_PART_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqCtgPartDetailForm);
                returnActionForward = mapping.findForward("maEqCtgPartDetail");
                break;
            case MaEqCtgPartDetailAction.EQ_CTG_PART_DETAIL_UPDATE:
            	updateDetail(maEqCtgPartDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqCtgPartDetailAction.EQ_CTG_PART_DETAIL_INPUT:
            	insertDetail(maEqCtgPartDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqCtgPartDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비종류별 부품 상세 조회
     * @author kim2107
     * @version $Id: MaEqCtgPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqCtgPartDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqCtgPartDetailForm maEqCtgPartDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqCtgPartDetailService maEqCtgPartDetailService = (MaEqCtgPartDetailService)getBean("maEqCtgPartDetailService");

    	// 설비종류Id 구함
        String eqCtgId = maEqCtgPartDetailForm.getMaEqCatalogCommonDTO().getEqCtgId();
        // 넘겨진 부품id 구함
        String eqCtgPartId = maEqCtgPartDetailForm.getMaEqCtgPartListDTO().getEqCtgPartId();
        
        // 조회된 상세 부분
        MaEqCtgPartDetailDTO maEqCtgPartDetailDTO = maEqCtgPartDetailService.findDetail(eqCtgId, eqCtgPartId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        maEqCtgPartDetailForm.setMaEqCtgPartDetailDTO(maEqCtgPartDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqCtgPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailForm
     * @param request
     */
    private void updateDetail(MaEqCtgPartDetailForm maEqCtgPartDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqCtgPartDetailService maEqCtgPartDetailService = (MaEqCtgPartDetailService) getBean("maEqCtgPartDetailService");
        
        MaEqCtgPartDetailDTO maEqCtgPartDetailDTO = maEqCtgPartDetailForm.getMaEqCtgPartDetailDTO();
        MaEqCatalogCommonDTO maEqCatalogCommonDTO = maEqCtgPartDetailForm.getMaEqCatalogCommonDTO();
        maEqCtgPartDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqCatalogCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqCtgPartDetailService.updateDetail(maEqCtgPartDetailDTO,maEqCatalogCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqCtgPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailForm
     * @param request
     */
    private void insertDetail(MaEqCtgPartDetailForm maEqCtgPartDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqCtgPartDetailService maEqCtgPartDetailService = (MaEqCtgPartDetailService) getBean("maEqCtgPartDetailService");
        
        MaEqCtgPartDetailDTO maEqCtgPartDetailDTO = maEqCtgPartDetailForm.getMaEqCtgPartDetailDTO();
        
        MaEqCatalogCommonDTO maEqCatalogCommonDTO = maEqCtgPartDetailForm.getMaEqCatalogCommonDTO();
        maEqCtgPartDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqCatalogCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqCtgPartDetailService.insertDetail(maEqCtgPartDetailDTO, maEqCatalogCommonDTO);
        
        setAjaxStatus(request);
    }
}