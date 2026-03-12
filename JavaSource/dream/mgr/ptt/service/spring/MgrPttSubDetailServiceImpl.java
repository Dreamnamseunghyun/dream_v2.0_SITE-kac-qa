package dream.mgr.ptt.service.spring;

import common.bean.User;
import dream.mgr.ptt.dao.MgrPttSubDetailDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;
import dream.mgr.ptt.service.MgrPttSubDetailService;

/**
 * 파티션관리 파티션테이블
 * @author kim21017
 * @version $Id: MgrPttSubDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="mgrPttSubDetailServiceTarget"
 * @spring.txbn id="mgrPttSubDetailService"
 * @spring.property name="mgrPttSubDetailDAO" ref="mgrPttSubDetailDAO"
 */
public class MgrPttSubDetailServiceImpl implements MgrPttSubDetailService
{
    private MgrPttSubDetailDAO mgrPttSubDetailDAO = null;
    
    public MgrPttSubDetailDAO getMgrPttSubDetailDAO() {
		return mgrPttSubDetailDAO;
	}

	public void setMgrPttSubDetailDAO(MgrPttSubDetailDAO mgrPttSubDetailDAO) {
		this.mgrPttSubDetailDAO = mgrPttSubDetailDAO;
	}

	public MgrPttSubDetailDTO findDetail(String tablePttSubId, User user)throws Exception
    {
        return mgrPttSubDetailDAO.findDetail(tablePttSubId, user);
    }
	
	public int updateDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception
    {        
        return mgrPttSubDetailDAO.updateDetail(mgrPttSubDetailDTO, mgrPttCommonDTO);
    }
	public int insertDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception
    {   
		int rtnValue = 0;
		rtnValue += mgrPttSubDetailDAO.insertDetail(mgrPttSubDetailDTO, mgrPttCommonDTO);
		
        return rtnValue;
    }
}
