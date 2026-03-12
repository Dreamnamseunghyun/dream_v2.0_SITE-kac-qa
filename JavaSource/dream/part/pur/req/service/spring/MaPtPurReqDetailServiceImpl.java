package dream.part.pur.req.service.spring;

import common.bean.User;
import dream.part.pur.req.dao.MaPtPurReqDetailDAO;
import dream.part.pur.req.dto.MaPtPurReqDetailDTO;
import dream.part.pur.req.dto.MaPtReqCommonDTO;
import dream.part.pur.req.service.MaPtPurReqDetailService;

/**
 * 부품수리 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtPurReqDetailServiceTarget"
 * @spring.txbn id="maPtPurReqDetailService"
 * @spring.property name="maPtPurReqDetailDAO" ref="maPtPurReqDetailDAO"
 */
public class MaPtPurReqDetailServiceImpl implements MaPtPurReqDetailService
{
    private MaPtPurReqDetailDAO maPtPurReqDetailDAO = null;
    
    public MaPtPurReqDetailDAO getMaPtPurReqDetailDAO() 
    {
		return maPtPurReqDetailDAO;
	}

	public void setMaPtPurReqDetailDAO(MaPtPurReqDetailDAO maPtPurReqDetailDAO) 
	{
		this.maPtPurReqDetailDAO = maPtPurReqDetailDAO;
	}

	public MaPtPurReqDetailDTO findDetail(MaPtReqCommonDTO maPtReqCommonDTO, User loginUser)throws Exception
    {
        return maPtPurReqDetailDAO.findDetail(maPtReqCommonDTO, loginUser);
    }
	
	public int insertDetail(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser) throws Exception
    {   
        return maPtPurReqDetailDAO.insertDetail(maPtPurReqDetailDTO, loginUser);
    }
	
	public int updateDetail(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser) throws Exception
    {        
        return maPtPurReqDetailDAO.updateDetail(maPtPurReqDetailDTO, loginUser);
    }
	
	public int updateStatus(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser) throws Exception
	{      
	    return maPtPurReqDetailDAO.updateStatus(maPtPurReqDetailDTO, loginUser);
	}	
	public int recStatus(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser) throws Exception
	{      
		return maPtPurReqDetailDAO.recStatus(maPtPurReqDetailDTO, loginUser);
	}	
}