package enhance.dymos.mamt.magoal.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamt.magoal.dao.MaMtGoalListDAO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.service.MaMtGoalListService;

/**
 * 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maMtGoalListServiceTarget"
 * @spring.txbn id="maMtGoalListService"
 * @spring.property name="maMtGoalListDAO" ref="maMtGoalListDAO"
 */
public class MaMtGoalListServiceImpl implements MaMtGoalListService
{
    private MaMtGoalListDAO maMtGoalListDAO = null;

    public MaMtGoalListDAO getMaMtGoalListDAO() 
    {
		return maMtGoalListDAO;
	}

	public void setMaMtGoalListDAO(MaMtGoalListDAO maMtGoalListDAO) 
	{
		this.maMtGoalListDAO = maMtGoalListDAO;
	}

	public List findList(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser)
    {      
        return maMtGoalListDAO.findList(maMtGoalCommonDTO, loginUser);
    }

	public int deleteList(String[] deleteRows, User loginUser) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            { 
                result = result + maMtGoalListDAO.deleteHeader(id, loginUser); 
            }
        }
        return result;
    }
}

