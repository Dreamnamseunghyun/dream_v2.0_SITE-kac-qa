package dream.part.rec.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.rec.dao.MaPtRecDetailDAO;
import dream.part.rec.dao.MaPtRecListDAO;
import dream.part.rec.dto.MaPtRecCommonDTO;
import dream.part.rec.service.MaPtRecListService;

/**
 * 구매입고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtRecListServiceTarget"
 * @spring.txbn id="maPtRecListService"
 * @spring.property name="maPtRecListDAO" ref="maPtRecListDAO"
 * @spring.property name="maPtRecDetailDAO" ref="maPtRecDetailDAO"
 */
public class MaPtRecListServiceImpl implements MaPtRecListService
{
    private MaPtRecListDAO maPtRecListDAO = null;
    private MaPtRecDetailDAO maPtRecDetailDAO = null;

    public MaPtRecDetailDAO getMaPtRecDetailDAO()
    {
        return maPtRecDetailDAO;
    }

    public void setMaPtRecDetailDAO(MaPtRecDetailDAO maPtRecDetailDAO)
    {
        this.maPtRecDetailDAO = maPtRecDetailDAO;
    }

    public MaPtRecListDAO getMaPtRecListDAO() 
    {
        return maPtRecListDAO;
    }

    public void setMaPtRecListDAO(MaPtRecListDAO maPtRecListDAO) 
    {
        this.maPtRecListDAO = maPtRecListDAO;
    }

    public List findList(MaPtRecCommonDTO maPtRecCommonDTO, User user)
    {      
        return maPtRecListDAO.findList(maPtRecCommonDTO,user);
    }
    
    public int deleteList(String compNo, String[] deleteRows) throws Exception
    {
        int result = 0;
        String prRecListId = "";
        
        for(int i = 0; deleteRows.length > i ; i++)
        {
            prRecListId = deleteRows[i];
            
            // 상태가 입고완료[C]가 아닌 경우만 Delete 한다. 
            String preRecListStatus = maPtRecDetailDAO.findPrRecListStatus(compNo, prRecListId);
            if(!"C".equals(preRecListStatus))
            {
                result = result + maPtRecListDAO.deleteList(compNo, prRecListId);
            }
        }
        
        return result;
    }
    public String findTotalCount(MaPtRecCommonDTO maPtRecCommonDTO, User user)
    {
        return maPtRecListDAO.findTotalCount(maPtRecCommonDTO, user);
    }



}