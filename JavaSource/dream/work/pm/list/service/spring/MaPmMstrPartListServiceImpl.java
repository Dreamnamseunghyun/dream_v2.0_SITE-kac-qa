package dream.work.pm.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dao.MaPmMstrPartListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.service.MaPmMstrPartListService;

/**
 * 사용자재 목록
 * @author jung7126
 * @version $Id: MaPmMstrPartListServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPmMstrPartListServiceTarget"
 * @spring.txbn id="maPmMstrPartListService"
 * @spring.property name="maPmMstrPartListDAO" ref="maPmMstrPartListDAO"
 */
public class MaPmMstrPartListServiceImpl implements MaPmMstrPartListService
{
    private MaPmMstrPartListDAO maPmMstrPartListDAO = null;


	public List findPartList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {      
        return maPmMstrPartListDAO.findPartList(maPmMstrCommonDTO, loginUser);
    }

	public MaPmMstrPartListDAO getMaPmMstrPartListDAO() {
		return maPmMstrPartListDAO;
	}

	public void setMaPmMstrPartListDAO(MaPmMstrPartListDAO maPmMstrPartListDAO) {
		this.maPmMstrPartListDAO = maPmMstrPartListDAO;
	}
	
	public int deletePartList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maPmMstrPartListDAO.deletePartList(id, compNo);
            }
        
        return result;
    }
}

