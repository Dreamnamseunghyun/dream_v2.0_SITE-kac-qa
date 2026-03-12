package dream.part.pur.po.service.spring;

import common.bean.User;
import dream.part.pur.po.dao.MaPtPoDetailDAO;
import dream.part.pur.po.dto.MaPtPoDetailDTO;
import dream.part.pur.po.service.MaPtPoDetailService;

/**
 * 발주이력 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtPoDetailServiceTarget"
 * @spring.txbn id="maPtPoDetailService"
 * @spring.property name="maPtPoDetailDAO" ref="maPtPoDetailDAO"
 */
public class MaPtPoDetailServiceImpl implements MaPtPoDetailService
{
    private MaPtPoDetailDAO maPtPoDetailDAO = null;
    
    public MaPtPoDetailDAO getMaPtPoDetailDAO() 
    {
		return maPtPoDetailDAO;
	}

	public void setMaPtPoDetailDAO(MaPtPoDetailDAO maPtPoDetailDAO) 
	{
		this.maPtPoDetailDAO = maPtPoDetailDAO;
	}

	public MaPtPoDetailDTO findDetail(User user, String poListId)throws Exception
    {
        MaPtPoDetailDTO maPtPoDetailDTO = maPtPoDetailDAO.findDetail(user, poListId);
        
        return maPtPoDetailDTO;
    }
	
	public int insertDetail(MaPtPoDetailDTO maPtPoDetailDTO) throws Exception
    {   
        return maPtPoDetailDAO.insertDetail(maPtPoDetailDTO);
    }
	
	public int updateDetail(MaPtPoDetailDTO maPtPoDetailDTO) throws Exception
    {   
	    int resultCnt = 0;
	    String compNo = maPtPoDetailDTO.getCompNo();
	    String fcRecListId = maPtPoDetailDTO.getPoListId();
	    
	    resultCnt = maPtPoDetailDAO.updateDetail(maPtPoDetailDTO);
        return resultCnt;
    }
	
	public int updatePtPoListStatus(MaPtPoDetailDTO maPtPoDetailDTO) throws Exception
	{     
	    String compNo = maPtPoDetailDTO.getCompNo();
	    return maPtPoDetailDAO.updatePtPoListStatus(maPtPoDetailDTO);
	}
}
