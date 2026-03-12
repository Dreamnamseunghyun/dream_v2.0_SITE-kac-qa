package dream.part.rep.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.rep.dao.MaPtRepListDAO;
import dream.part.rep.dto.MaPtRepCommonDTO;
import dream.part.rep.service.MaPtRepListService;

/**
 * 부품수리 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtRepListServiceTarget"
 * @spring.txbn id="maPtRepListService"
 * @spring.property name="maPtRepListDAO" ref="maPtRepListDAO"
 */
public class MaPtRepListServiceImpl implements MaPtRepListService
{
    private MaPtRepListDAO maPtRepListDAO = null;

    public MaPtRepListDAO getMaPtRepListDAO() 
    {
        return maPtRepListDAO;
    }

    public void setMaPtRepListDAO(MaPtRepListDAO maPtRepListDAO) 
    {
        this.maPtRepListDAO = maPtRepListDAO;
    }

    public List findList(MaPtRepCommonDTO maPtRepCommonDTO,User user)
    {      
        return maPtRepListDAO.findList(maPtRepCommonDTO,user);
    }
    public String findTotalCount(MaPtRepCommonDTO maPtRepCommonDTO,User user)
    {
        return maPtRepListDAO.findTotalCount(maPtRepCommonDTO, user);
    }
    public int deleteList(String compNo, String[] deleteRows) throws Exception
    {
        int result = 0;

        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + maPtRepListDAO.deleteList(compNo, deleteRows[i]);
        }
        
        return result;
    }

}