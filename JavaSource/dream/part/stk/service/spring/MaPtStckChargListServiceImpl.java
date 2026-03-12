package dream.part.stk.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.stk.dao.MaPtStckChargListDAO;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.service.MaPtStckChargListService;

/**
 * 예비품현재고 - 부품세부목록 serviceimpl
 * @author kim21017
 * @version $Id: MaPtStckChargListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPtStckChargListServiceTarget"
 * @spring.txbn id="maPtStckChargListService"
 * @spring.property name="maPtStckChargListDAO" ref="maPtStckChargListDAO"
 */
public class MaPtStckChargListServiceImpl implements MaPtStckChargListService
{
    private MaPtStckChargListDAO maPtStckChargListDAO = null;

    public MaPtStckChargListDAO getMaPtStckChargListDAO() {
		return maPtStckChargListDAO;
	}

	public void setMaPtStckChargListDAO(MaPtStckChargListDAO maPtStckChargListDAO) {
		this.maPtStckChargListDAO = maPtStckChargListDAO;
	}

	public List findChargList(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {      
        return maPtStckChargListDAO.findChargList(maPtStckCommonDTO, loginUser);
    }
	
	public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {      
        return maPtStckChargListDAO.findTotalCount(maPtStckCommonDTO, loginUser);
    }
}

