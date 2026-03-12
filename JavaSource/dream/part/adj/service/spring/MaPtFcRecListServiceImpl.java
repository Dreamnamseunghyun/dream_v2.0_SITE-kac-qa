package dream.part.adj.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.adj.dao.MaPtFcRecDetailDAO;
import dream.part.adj.dao.MaPtFcRecListDAO;
import dream.part.adj.dto.MaPtFcRecCommonDTO;
import dream.part.adj.service.MaPtFcRecListService;

/**
 * 무상입고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtFcRecListServiceTarget"
 * @spring.txbn id="maPtFcRecListService"
 * @spring.property name="maPtFcRecListDAO" ref="maPtFcRecListDAO"
 * @spring.property name="maPtFcRecDetailDAO" ref="maPtFcRecDetailDAO"
 */
public class MaPtFcRecListServiceImpl implements MaPtFcRecListService
{
    private MaPtFcRecListDAO maPtFcRecListDAO = null;
    private MaPtFcRecDetailDAO maPtFcRecDetailDAO = null;

    public MaPtFcRecListDAO getMaPtFcRecListDAO() {
		return maPtFcRecListDAO;
	}

	public void setMaPtFcRecListDAO(MaPtFcRecListDAO maPtFcRecListDAO) {
		this.maPtFcRecListDAO = maPtFcRecListDAO;
	}

	public MaPtFcRecDetailDAO getMaPtFcRecDetailDAO() {
		return maPtFcRecDetailDAO;
	}

	public void setMaPtFcRecDetailDAO(MaPtFcRecDetailDAO maPtFcRecDetailDAO) {
		this.maPtFcRecDetailDAO = maPtFcRecDetailDAO;
	}

	public List findList(MaPtFcRecCommonDTO maPtFcRecCommonDTO, User user)
    {      
        return maPtFcRecListDAO.findList(maPtFcRecCommonDTO,user);
    }
    
    public int deleteList(String compNo, String[] deleteRows) throws Exception
    {
        int result = 0;
        String ptFcRecListId = "";
        
        for(int i = 0; deleteRows.length > i ; i++)
        {
            ptFcRecListId = deleteRows[i];
            
            // 상태가 입고완료[C]가 아닌 경우만 Delete 한다. 
            String prFceRecListStatus = maPtFcRecDetailDAO.findFcRecListStatus(compNo, ptFcRecListId);
            if(!"C".equals(prFceRecListStatus))
            {
                result = result + maPtFcRecListDAO.deleteList(compNo, ptFcRecListId);
            }
        }
        
        return result;
    }
    public String findTotalCount(MaPtFcRecCommonDTO maPtFcRecCommonDTO, User user)
    {
        return maPtFcRecListDAO.findTotalCount(maPtFcRecCommonDTO, user);
    }



}