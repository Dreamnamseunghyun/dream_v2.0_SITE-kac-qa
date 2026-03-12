package dream.part.pur.buy.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.part.pur.buy.dao.MaPtBuyReqHdrDetailDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrDetailDTO;
import dream.part.pur.buy.service.MaPtBuyReqHdrDetailService;

/**
 * 구매신청 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaPtBuyReqHdrDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtBuyReqHdrDetailServiceTarget"
 * @spring.txbn id="maPtBuyReqHdrDetailService"
 * @spring.property name="maPtBuyReqHdrDetailDAO" ref="maPtBuyReqHdrDetailDAO"
 */
public class MaPtBuyReqHdrDetailServiceImpl implements MaPtBuyReqHdrDetailService
{
    private MaPtBuyReqHdrDetailDAO maPtBuyReqHdrDetailDAO = null;
    
    public MaPtBuyReqHdrDetailDAO getMaPtBuyReqHdrDetailDAO() {
		return maPtBuyReqHdrDetailDAO;
	}

	public void setMaPtBuyReqHdrDetailDAO(MaPtBuyReqHdrDetailDAO maPtBuyReqHdrDetailDAO) {
		this.maPtBuyReqHdrDetailDAO = maPtBuyReqHdrDetailDAO;
	}

	public MaPtBuyReqHdrDetailDTO findDetail(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)throws Exception
    {
        return maPtBuyReqHdrDetailDAO.findDetail(maPtBuyReqHdrCommonDTO,user);
    }
	
	public int updateDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) throws Exception
    {        
        return maPtBuyReqHdrDetailDAO.updateDetail(maPtBuyReqHdrDetailDTO);
    }
	public int confirmDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO, User user) throws Exception
    {        
		maPtBuyReqHdrDetailDAO.insertPoList(maPtBuyReqHdrDetailDTO,user);
        return maPtBuyReqHdrDetailDAO.confirmDetail(maPtBuyReqHdrDetailDTO);
    }
	public String checkDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) throws Exception
    {        
        return maPtBuyReqHdrDetailDAO.checkDetail(maPtBuyReqHdrDetailDTO);
    }
	public int insertDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) throws Exception
    {        
        return maPtBuyReqHdrDetailDAO.insertDetail(maPtBuyReqHdrDetailDTO);
    }
    public List getReportView(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) {
		Map<String, Object> reportMap = null;
		List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
		
		List detailList = maPtBuyReqHdrDetailDAO.findReportPtDetail(maPtBuyReqHdrDetailDTO);
     	reportMap = (Map)detailList.get(0);
     	reportMap.put("PT_LIST", maPtBuyReqHdrDetailDAO.findReportPartList(maPtBuyReqHdrDetailDTO));
        
     	reportList.add((Map)reportMap);

	     return reportList;
	}
}
