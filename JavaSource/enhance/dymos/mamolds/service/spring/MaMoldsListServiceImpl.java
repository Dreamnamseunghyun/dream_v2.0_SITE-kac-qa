package enhance.dymos.mamolds.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamolds.dao.MaMoldsListDAO;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;
import enhance.dymos.mamolds.service.MaMoldsListService;

/**
 * 금형관리 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maMoldsListServiceTarget"
 * @spring.txbn id="maMoldsListService"
 * @spring.property name="maMoldsListDAO" ref="maMoldsListDAO"
 */
public class MaMoldsListServiceImpl implements MaMoldsListService
{
    private MaMoldsListDAO maMoldsListDAO = null;

    public MaMoldsListDAO getMaMoldsListDAO() 
    {
		return maMoldsListDAO;
	}

	public void setMaMoldsListDAO(MaMoldsListDAO maMoldsListDAO) 
	{
		this.maMoldsListDAO = maMoldsListDAO;
	}

	public String findTotalCount(MaMoldsCommonDTO maMoldsCommonDTO, User user)
    {
        return maMoldsListDAO.findTotalCount(maMoldsCommonDTO, user);
    }
	public List findList(MaMoldsCommonDTO maMoldsCommonDTO, User user)
    {      
        return maMoldsListDAO.findList(maMoldsCommonDTO, user);
    }

}

