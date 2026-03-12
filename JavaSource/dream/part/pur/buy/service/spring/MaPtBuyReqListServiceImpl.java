package dream.part.pur.buy.service.spring;

import java.util.List;

import dream.part.pur.buy.dao.MaPtBuyReqListDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;
import dream.part.pur.buy.service.MaPtBuyReqListService;

/**
 * 구매신청item 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaPtBuyReqListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPtBuyReqListServiceTarget"
 * @spring.txbn id="maPtBuyReqListService"
 * @spring.property name="maPtBuyReqListDAO" ref="maPtBuyReqListDAO"
 */
public class MaPtBuyReqListServiceImpl implements MaPtBuyReqListService
{
    private MaPtBuyReqListDAO maPtBuyReqListDAO = null;

    public MaPtBuyReqListDAO getMaPtBuyReqListDAO() {
		return maPtBuyReqListDAO;
	}
	public void setMaPtBuyReqListDAO(MaPtBuyReqListDAO maPtBuyReqListDAO) {
		this.maPtBuyReqListDAO = maPtBuyReqListDAO;
	}
	
	public List findItemList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, MaPtBuyReqListDTO maPtBuyReqListDTO)
    {      
        return maPtBuyReqListDAO.findItemList(maPtBuyReqHdrCommonDTO, maPtBuyReqListDTO);
    }
	
	public int deleteItemList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + maPtBuyReqListDAO.deleteItemList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
}

