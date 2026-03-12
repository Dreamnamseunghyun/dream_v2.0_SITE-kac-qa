package enhance.ottogi.madoccntr.maec.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.service.MaEqMstrDetailService;
import enhance.ottogi.madoccntr.maec.dao.MaDocCntrEcDetailDAO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;
import enhance.ottogi.madoccntr.maec.service.MaDocCntrEcDetailService;

/**
 * 동종기계정보 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maDocCntrEcDetailServiceTarget"
 * @spring.txbn id="maDocCntrEcDetailService"
 * @spring.property name="maDocCntrEcDetailDAO" ref="maDocCntrEcDetailDAO"
 * @spring.property name="maEqMstrDetailService" ref="maEqMstrDetailService"
 */
public class MaDocCntrEcDetailServiceImpl implements MaDocCntrEcDetailService
{
    private MaDocCntrEcDetailDAO maDocCntrEcDetailDAO = null;
    
    private MaEqMstrDetailService maEqMstrDetailService = null;
    
    
    public MaEqMstrDetailService getMaEqMstrDetailService()
    {
        return maEqMstrDetailService;
    }

    public void setMaEqMstrDetailService(MaEqMstrDetailService maEqMstrDetailService)
    {
        this.maEqMstrDetailService = maEqMstrDetailService;
    }

    public MaDocCntrEcDetailDAO getMaDocCntrEcDetailDAO() 
    {
		return maDocCntrEcDetailDAO;
	}

	public void setMaDocCntrEcDetailDAO(MaDocCntrEcDetailDAO maDocCntrEcDetailDAO) 
	{
		this.maDocCntrEcDetailDAO = maDocCntrEcDetailDAO;
	}

	public MaDocCntrEcDetailDTO findDetail(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser)
    {	    
        return maDocCntrEcDetailDAO.findDetail(maDocCntrEcCommonDTO, loginUser);
    }
    
	public int insertDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser) throws Exception
    {        
        return maDocCntrEcDetailDAO.insertDetail(maDocCntrEcDetailDTO, loginUser);
    }
	
	public int updateDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser) throws Exception
    {        
        return maDocCntrEcDetailDAO.updateDetail(maDocCntrEcDetailDTO, loginUser);
    }

    public List findSlideImage(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User user)
    {
        return maEqMstrDetailService.fileCopy(maDocCntrEcCommonDTO.getDocCntrId(), "DOCCNTR_EC");
    }
}
