package dream.part.pur.buy.service.spring;

import dream.part.pur.buy.dao.MaPtBuyReqDetailDAO;
import dream.part.pur.buy.dto.MaPtBuyReqDetailDTO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;
import dream.part.pur.buy.service.MaPtBuyReqDetailService;

/**
 * 구매신청item - 상세
 * @author kim2107
 * @version $Id: MaPtBuyReqDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPtBuyReqDetailServiceTarget"
 * @spring.txbn id="maPtBuyReqDetailService"
 * @spring.property name="maPtBuyReqDetailDAO" ref="maPtBuyReqDetailDAO"
 */
public class MaPtBuyReqDetailServiceImpl implements MaPtBuyReqDetailService
{
    private MaPtBuyReqDetailDAO maPtBuyReqDetailDAO = null;
    
    public MaPtBuyReqDetailDAO getMaPtBuyReqDetailDAO() {
		return maPtBuyReqDetailDAO;
	}

	public void setMaPtBuyReqDetailDAO(MaPtBuyReqDetailDAO maPtBuyReqDetailDAO) {
		this.maPtBuyReqDetailDAO = maPtBuyReqDetailDAO;
	}

	public MaPtBuyReqDetailDTO findDetail(MaPtBuyReqListDTO maPtBuyReqListDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO)throws Exception
    {
        return maPtBuyReqDetailDAO.findDetail(maPtBuyReqListDTO, maPtBuyReqHdrCommonDTO);
    }
    
	public int updateDetail(MaPtBuyReqDetailDTO maPtBuyReqDetailDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO) throws Exception
    {        
        return maPtBuyReqDetailDAO.updateDetail(maPtBuyReqDetailDTO, maPtBuyReqHdrCommonDTO);
    }
	public int insertDetail(MaPtBuyReqDetailDTO maPtBuyReqDetailDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO) throws Exception
    {        
        return maPtBuyReqDetailDAO.insertDetail( maPtBuyReqDetailDTO, maPtBuyReqHdrCommonDTO);
    }
}
