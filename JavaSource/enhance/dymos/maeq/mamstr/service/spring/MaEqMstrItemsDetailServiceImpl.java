package enhance.dymos.maeq.mamstr.service.spring;

import common.bean.User;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dao.MaEqMstrItemsDetailDAO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;
import enhance.dymos.maeq.mamstr.service.MaEqMstrItemsDetailService;

/**
 * 설비(악세사리)
 * @author kim2107
 * @version $Id: MaEqMstrItemsDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrItemsDetailServiceTarget"
 * @spring.txbn id="maEqMstrItemsDetailService"
 * @spring.property name="maEqMstrItemsDetailDAO" ref="maEqMstrItemsDetailDAO"
 */
public class MaEqMstrItemsDetailServiceImpl implements MaEqMstrItemsDetailService
{
    private MaEqMstrItemsDetailDAO maEqMstrItemsDetailDAO = null;
    
    public MaEqMstrItemsDetailDAO getMaEqMstrItemsDetailDAO() {
		return maEqMstrItemsDetailDAO;
	}

	public void setMaEqMstrItemsDetailDAO(MaEqMstrItemsDetailDAO maEqMstrItemsDetailDAO) {
		this.maEqMstrItemsDetailDAO = maEqMstrItemsDetailDAO;
	}

	public MaEqMstrItemsDetailDTO findDetail(String equipId, String eqItemsId, User loginUser)throws Exception
    {
        return maEqMstrItemsDetailDAO.findDetail(equipId, eqItemsId, loginUser);
    }
    
	public int updateDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrItemsDetailDAO.updateDetail(maEqMstrItemsDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrItemsDetailDAO.insertDetail( maEqMstrItemsDetailDTO, maEqMstrCommonDTO);
    }
}
