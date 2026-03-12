package dream.work.rpt.mabdpoint.service.spring;

import common.bean.User;
import dream.work.rpt.mabdpoint.dao.MaBdPointDetailDAO;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;
import dream.work.rpt.mabdpoint.dto.MaBdPointDetailDTO;
import dream.work.rpt.mabdpoint.service.MaBdPointDetailService;

/**
 * 이상점검조치 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maBdPointDetailServiceTarget"
 * @spring.txbn id="maBdPointDetailService"
 * @spring.property name="maBdPointDetailDAO" ref="maBdPointDetailDAO"
 */
public class MaBdPointDetailServiceImpl implements MaBdPointDetailService
{
    private MaBdPointDetailDAO maBdPointDetailDAO = null;
    
    public MaBdPointDetailDAO getMaBdPointDetailDAO() 
    {
		return maBdPointDetailDAO;
	}

	public void setMaBdPointDetailDAO(MaBdPointDetailDAO maBdPointDetailDAO) 
	{
		this.maBdPointDetailDAO = maBdPointDetailDAO;
	}

	public MaBdPointDetailDTO findDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)throws Exception
    {
		String pmi_type = maBdPointDetailDAO.selectPmiType(maBdPointCommonDTO, loginUser);
		MaBdPointDetailDTO maBdPointDetailDTO = null;
		if("INS".equals(pmi_type)){
			maBdPointDetailDTO = maBdPointDetailDAO.findInsDetail(maBdPointCommonDTO, loginUser);
		}else if("PINS".equals(pmi_type)){
			maBdPointDetailDTO = maBdPointDetailDAO.findPInsDetail(maBdPointCommonDTO, loginUser);
		}else if("RINS".equals(pmi_type)){
			maBdPointDetailDTO = maBdPointDetailDAO.findRInsDetail(maBdPointCommonDTO, loginUser);
		}else if("DINS".equals(pmi_type)){
			maBdPointDetailDTO = maBdPointDetailDAO.findDInsDetail(maBdPointCommonDTO, loginUser);
		}
		
		return maBdPointDetailDTO;
    }
	
	public int updateDetail(MaBdPointDetailDTO maBdPointDetailDTO) throws Exception
    {   
	    int resultCnt = 0;
//	    resultCnt += maBdPointDetailDAO.updateDetail(maBdPointDetailDTO);
	    resultCnt += maBdPointDetailDAO.updateNgDetail(maBdPointDetailDTO);
        return resultCnt;
    }
	
}
