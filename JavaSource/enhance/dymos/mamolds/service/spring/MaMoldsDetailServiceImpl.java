package enhance.dymos.mamolds.service.spring;

import common.bean.User;
import enhance.dymos.mamolds.dao.MaMoldsDetailDAO;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;
import enhance.dymos.mamolds.service.MaMoldsDetailService;

/**
 * 금형관리 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maMoldsDetailServiceTarget"
 * @spring.txbn id="maMoldsDetailService"
 * @spring.property name="maMoldsDetailDAO" ref="maMoldsDetailDAO"
 */
public class MaMoldsDetailServiceImpl implements MaMoldsDetailService
{
    private MaMoldsDetailDAO maMoldsDetailDAO = null;
    
    public MaMoldsDetailDAO getMaMoldsDetailDAO() 
    {
		return maMoldsDetailDAO;
	}

	public void setMaMoldsDetailDAO(MaMoldsDetailDAO maMoldsDetailDAO) 
	{
		this.maMoldsDetailDAO = maMoldsDetailDAO;
	}

	public MaMoldsDetailDTO findDetail(User user, String equipId)throws Exception
    {
        return maMoldsDetailDAO.findDetail(user, equipId);
    }
    
	
	public int updateDetail(MaMoldsDetailDTO maMoldsDetailDTO,User user) throws Exception
    {        
		int rtnValue = 0;
		rtnValue += maMoldsDetailDAO.updateAfterHistory(maMoldsDetailDTO);
		rtnValue += maMoldsDetailDAO.updateAfterDetail(maMoldsDetailDTO);
		//금형 스케쥴 생성 프로시저 
		maMoldsDetailDAO.SP_RESET_MOLDEQ_PMWRK(user);
		
        return rtnValue;
    }
	
}
