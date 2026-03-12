package dream.work.list.service.spring;

import common.bean.User;
import dream.work.list.dao.MaWoResultCraftDetailDAO;
import dream.work.list.dto.MaWoResultCraftDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.service.MaWoResultCraftDetailService;

/**
 * 작업결과 작업자
 * @author kim2107
 * @version $Id: MaWoResultCraftDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultCraftDetailServiceTarget"
 * @spring.txbn id="maWoResultCraftDetailService"
 * @spring.property name="maWoResultCraftDetailDAO" ref="maWoResultCraftDetailDAO"
 */
public class MaWoResultCraftDetailServiceImpl implements MaWoResultCraftDetailService
{
    private MaWoResultCraftDetailDAO maWoResultCraftDetailDAO = null;
    
    public MaWoResultCraftDetailDAO getMaWoResultCraftDetailDAO() {
		return maWoResultCraftDetailDAO;
	}

	public void setMaWoResultCraftDetailDAO(MaWoResultCraftDetailDAO maWoResultCraftDetailDAO) {
		this.maWoResultCraftDetailDAO = maWoResultCraftDetailDAO;
	}

	public MaWoResultCraftDetailDTO findDetail(String wkOrId, String woCraftId, String compNo)throws Exception
    {
        return maWoResultCraftDetailDAO.findDetail(wkOrId, woCraftId, compNo);
    }
    
	public int updateDetail(MaWoResultCraftDetailDTO maWoResultCraftDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {        
        return maWoResultCraftDetailDAO.updateDetail(maWoResultCraftDetailDTO, maWoResultMstrCommonDTO);
    }
	public int insertDetail(MaWoResultCraftDetailDTO maWoResultCraftDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {        
        return maWoResultCraftDetailDAO.insertDetail( maWoResultCraftDetailDTO, maWoResultMstrCommonDTO);
    }
	public String validEmp(MaWoResultCraftDetailDTO maWoResultCraftDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User loginUser){
		return maWoResultCraftDetailDAO.validEmp(maWoResultCraftDetailDTO, maWoResultMstrCommonDTO, loginUser);
	}
}
