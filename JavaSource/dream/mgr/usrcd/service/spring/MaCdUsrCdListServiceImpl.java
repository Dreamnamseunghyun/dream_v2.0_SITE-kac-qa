package dream.mgr.usrcd.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.usrcd.dao.MaCdUsrCdListDAO;
import dream.mgr.usrcd.dto.MaCdUsrCommonDTO;
import dream.mgr.usrcd.service.MaCdUsrCdListService;

/**
 * 사용자코드관리 상세 목록 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maCdUsrCdListServiceTarget"
 * @spring.txbn id="maCdUsrCdListService"
 * @spring.property name="maCdUsrCdListDAO" ref="maCdUsrCdListDAO"
 */
public class MaCdUsrCdListServiceImpl implements MaCdUsrCdListService
{
    /** 사용자코드관리 DAO */
    private MaCdUsrCdListDAO maCdUsrCdListDAO = null;
    
    public MaCdUsrCdListDAO getMaCdUsrCdListDAO()
    {
        return maCdUsrCdListDAO;
    }
    
    public void setMaCdUsrCdListDAO(MaCdUsrCdListDAO maCdUsrCdListDAO)
    {
        this.maCdUsrCdListDAO = maCdUsrCdListDAO;
    }
    
    public List findSheet(MaCdUsrCommonDTO maCdUsrCommonDTO, User user)
    {
        return maCdUsrCdListDAO.findSheet(maCdUsrCommonDTO,user);
    }

	public int deleteList(String compNo, String[] deleteRows) throws Exception
	{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows) 
            {
                result = result + maCdUsrCdListDAO.deleteCdUsrCdList(compNo, id);
            }
        return result;
    }

}
