package dream.part.pur.buy.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.pur.buy.dao.MaPtBuyReqHdrListDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.service.MaPtBuyReqHdrListService;

/**
 * 구매신청 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaPtBuyReqHdrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPtBuyReqHdrListServiceTarget"
 * @spring.txbn id="maPtBuyReqHdrListService"
 * @spring.property name="maPtBuyReqHdrListDAO" ref="maPtBuyReqHdrListDAO"
 */
public class MaPtBuyReqHdrListServiceImpl implements MaPtBuyReqHdrListService
{
    private MaPtBuyReqHdrListDAO maPtBuyReqHdrListDAO = null;

    public MaPtBuyReqHdrListDAO getMaPtBuyReqHdrListDAO() {
		return maPtBuyReqHdrListDAO;
	}

	public void setMaPtBuyReqHdrListDAO(MaPtBuyReqHdrListDAO maPtBuyReqHdrListDAO) {
		this.maPtBuyReqHdrListDAO = maPtBuyReqHdrListDAO;
	}

	public List findBuyList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
    {      
        return maPtBuyReqHdrListDAO.findBuyList(maPtBuyReqHdrCommonDTO,user);
    }
	
	public int deleteBuy(String[] deleteRows, User user) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maPtBuyReqHdrListDAO.deleteBuy(id,user);
            }
        
        return result;
    }
	
	 public String findTotalCount(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
	    {
	        return maPtBuyReqHdrListDAO.findTotalCount(maPtBuyReqHdrCommonDTO, user);
	    }

	@Override
	public List findSapList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
	{
		return maPtBuyReqHdrListDAO.findSapList(maPtBuyReqHdrCommonDTO,user);
	}

	@Override
	public List getSapHeader()
	{
		String[] id = new String[10];
        id[0] = "partNo";
        id[1] = "recQty";
        id[2] = "unitPrice";
        id[3] = "invType";
        id[4] = "nrMk";
        id[5] = "pcNo";
        id[6] = "pdCr1";
        id[7] = "pdCr2";
        id[8] = "pdCr3";
        id[9] = "remark";

        int[] width = new int[10];
        width[0] = 200;
        width[1] = 60;
        width[2] = 60;
        width[3] = 100;
        width[4] = 60;
        width[5] = 60;
        width[6] = 100;
        width[7] = 100;
        width[8] = 100;
        width[9] = 200;

        String[] value = new String[10];
        value[0] = "자재번호";
        value[1] = "수량";
        value[2] = "요구단가";
        value[3] = "조사형태";
        value[4] = "나라장터";
        value[5] = "조달번호";
        value[6] = "제품특성1";
        value[7] = "제품특성2";
        value[8] = "제품특성3";
        value[9] = "비고/근거";
		
		return maPtBuyReqHdrListDAO.getSapHeader(id, width, value);
	}



}

