package dream.asset.loc.time.service.spring;

import common.bean.User;
import dream.asset.loc.time.dao.MaLineTimeDowDetailDAO;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowDetailDTO;
import dream.asset.loc.time.service.MaLineTimeDowDetailService;

/**
 * 요일별 설정
 * @author kim2107
 * @version $Id: MaLineTimeDowDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maLineTimeDowDetailServiceTarget"
 * @spring.txbn id="maLineTimeDowDetailService"
 * @spring.property name="maLineTimeDowDetailDAO" ref="maLineTimeDowDetailDAO"
 */
public class MaLineTimeDowDetailServiceImpl implements MaLineTimeDowDetailService
{
    private MaLineTimeDowDetailDAO maLineTimeDowDetailDAO = null;
    
    public MaLineTimeDowDetailDAO getMaLineTimeDowDetailDAO() {
		return maLineTimeDowDetailDAO;
	}

	public void setMaLineTimeDowDetailDAO(MaLineTimeDowDetailDAO maLineTimeDowDetailDAO) {
		this.maLineTimeDowDetailDAO = maLineTimeDowDetailDAO;
	}

	public MaLineTimeDowDetailDTO findDetail(String eqLocId, String eqLocDowRunId, User user)throws Exception
    {
        return maLineTimeDowDetailDAO.findDetail(eqLocId, eqLocDowRunId, user);
    }
    
	public int updateDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO, User user) throws Exception
    {        
		maLineTimeDowDetailDAO.updateDetail(maLineTimeDowDetailDTO, maLineTimeCommonDTO);	
		maLineTimeDowDetailDAO.deleteWrkTime(maLineTimeCommonDTO,user);
        return maLineTimeDowDetailDAO.execRunTime(user);
    }
	public int insertDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO, User user) throws Exception
    {   
		maLineTimeDowDetailDAO.insertDetail(maLineTimeDowDetailDTO, maLineTimeCommonDTO);     
		maLineTimeDowDetailDAO.deleteWrkTime(maLineTimeCommonDTO,user);
        return maLineTimeDowDetailDAO.execRunTime(user);
    }
	public String validDay(MaLineTimeCommonDTO maLineTimeCommonDTO, MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, User user) throws Exception
    {        
        return maLineTimeDowDetailDAO.validDay(maLineTimeCommonDTO,  maLineTimeDowDetailDTO, user);
    }
}
