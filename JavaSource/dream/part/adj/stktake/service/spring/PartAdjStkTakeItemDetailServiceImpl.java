package dream.part.adj.stktake.service.spring;

import common.bean.User;
import dream.part.adj.stktake.dao.PartAdjStkTakeItemDetailDAO;
import dream.part.adj.stktake.dto.PartAdjStkTakeItemDetailDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeItemDetailDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeListDTO;
import dream.part.adj.stktake.service.PartAdjStkTakeItemDetailService;

/**
 * 구매신청item - 상세
 * @author kim2107
 * @version $Id: PartAdjStkTakeDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="partAdjStkTakeItemDetailServiceTarget"
 * @spring.txbn id="partAdjStkTakeItemDetailService"
 * @spring.property name="partAdjStkTakeItemDetailDAO" ref="partAdjStkTakeItemDetailDAO"
 */
public class PartAdjStkTakeItemDetailServiceImpl implements PartAdjStkTakeItemDetailService
{
    private PartAdjStkTakeItemDetailDAO partAdjStkTakeItemDetailDAO = null;
    
    public PartAdjStkTakeItemDetailDAO getPartAdjStkTakeItemDetailDAO() {
		return partAdjStkTakeItemDetailDAO;
	}

	public void setPartAdjStkTakeItemDetailDAO(PartAdjStkTakeItemDetailDAO partAdjStkTakeItemDetailDAO) {
		this.partAdjStkTakeItemDetailDAO = partAdjStkTakeItemDetailDAO;
	}

	public PartAdjStkTakeItemDetailDTO findDetail(PartAdjStkTakeListDTO partAdjStkTakeListDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO, User user)throws Exception
    {
        return partAdjStkTakeItemDetailDAO.findDetail(partAdjStkTakeListDTO, partAdjStkTakeCommonDTO, user);
    }
    
	public int updateDetail(PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO) throws Exception
    {        
		partAdjStkTakeItemDetailDAO.updateDetail(partAdjStkTakeItemDetailDTO, partAdjStkTakeCommonDTO);
		partAdjStkTakeItemDetailDAO.insertGap(partAdjStkTakeItemDetailDTO, partAdjStkTakeCommonDTO);
        return 0;
    }
	public int insertDetail(PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO) throws Exception
    {        
		partAdjStkTakeItemDetailDAO.insertDetail( partAdjStkTakeItemDetailDTO, partAdjStkTakeCommonDTO);
		partAdjStkTakeItemDetailDAO.insertGap(partAdjStkTakeItemDetailDTO, partAdjStkTakeCommonDTO);
		
        return 0;
    }
}
