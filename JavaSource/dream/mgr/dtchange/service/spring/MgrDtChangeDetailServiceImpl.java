package dream.mgr.dtchange.service.spring;

import common.bean.User;
import dream.mgr.dtchange.dao.MgrDtChangeDetailDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;
import dream.mgr.dtchange.service.MgrDtChangeDetailService;
import dream.work.pm.list.dao.MaPmMstrListDAO;

/**
 * 상세 serviceimpl 
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="mgrDtChangeDetailServiceTarget"
 * @spring.txbn id="mgrDtChangeDetailService"
 * @spring.property name="mgrDtChangeDetailDAO" ref="mgrDtChangeDetailDAO"
 * @spring.property name="maPmMstrListDAO" ref="maPmMstrListDAO"
 */
public class MgrDtChangeDetailServiceImpl implements MgrDtChangeDetailService
{
    private MgrDtChangeDetailDAO mgrDtChangeDetailDAO = null;
    
    private MaPmMstrListDAO maPmMstrListDAO = null;
    
    
    public MaPmMstrListDAO getMaPmMstrListDAO() {
		return maPmMstrListDAO;
	}

	public void setMaPmMstrListDAO(MaPmMstrListDAO maPmMstrListDAO) {
		this.maPmMstrListDAO = maPmMstrListDAO;
	}

	public MgrDtChangeDetailDAO getMgrDtChangeDetailDAO() {
		return mgrDtChangeDetailDAO;
	}

	public void setMgrDtChangeDetailDAO(MgrDtChangeDetailDAO mgrDtChangeDetailDAO) {
		this.mgrDtChangeDetailDAO = mgrDtChangeDetailDAO;
	}

	public MgrDtChangeDetailDTO findDetail(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception
	{
		MgrDtChangeDetailDTO mgrDtChangeDetailDTO = new MgrDtChangeDetailDTO();
		
		mgrDtChangeDetailDTO = mgrDtChangeDetailDAO.findDetail(mgrDtChangeCommonDTO, user);
		
		return mgrDtChangeDetailDTO;
	}
}
