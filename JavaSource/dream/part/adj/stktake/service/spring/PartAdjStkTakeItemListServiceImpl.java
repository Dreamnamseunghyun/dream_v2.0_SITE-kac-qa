package dream.part.adj.stktake.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.adj.stktake.dao.PartAdjStkTakeItemListDAO;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeListDTO;
import dream.part.adj.stktake.service.PartAdjStkTakeItemListService;

/**
 * 구매신청item 목록 serviceimpl
 * @author kim21017
 * @version $Id: PartAdjStkTakeListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="partAdjStkTakeItemListServiceTarget"
 * @spring.txbn id="partAdjStkTakeItemListService"
 * @spring.property name="partAdjStkTakeItemListDAO" ref="partAdjStkTakeItemListDAO"
 */
public class PartAdjStkTakeItemListServiceImpl implements PartAdjStkTakeItemListService
{
    private PartAdjStkTakeItemListDAO partAdjStkTakeItemListDAO = null;

    public PartAdjStkTakeItemListDAO getPartAdjStkTakeItemListDAO() {
		return partAdjStkTakeItemListDAO;
	}
	public void setPartAdjStkTakeItemListDAO(PartAdjStkTakeItemListDAO partAdjStkTakeItemListDAO) {
		this.partAdjStkTakeItemListDAO = partAdjStkTakeItemListDAO;
	}
	
	public List findItemList(PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO, PartAdjStkTakeListDTO partAdjStkTakeListDTO, User user)
    {      
        return partAdjStkTakeItemListDAO.findItemList(partAdjStkTakeCommonDTO, partAdjStkTakeListDTO,user);
    }
	
	public int deleteItemList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + partAdjStkTakeItemListDAO.deleteItemList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
}

