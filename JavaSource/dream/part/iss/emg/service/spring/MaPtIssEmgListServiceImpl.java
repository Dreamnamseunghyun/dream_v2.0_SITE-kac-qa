package dream.part.iss.emg.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.iss.emg.dao.MaPtIssEmgListDAO;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;
import dream.part.iss.emg.service.MaPtIssEmgListService;

/**
 * 긴급출고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtIssEmgListServiceTarget"
 * @spring.txbn id="maPtIssEmgListService"
 * @spring.property name="maPtIssEmgListDAO" ref="maPtIssEmgListDAO"
 */
public class MaPtIssEmgListServiceImpl implements MaPtIssEmgListService
{
    private MaPtIssEmgListDAO maPtIssEmgListDAO = null;

    public MaPtIssEmgListDAO getMaPtIssEmgListDAO() 
    {
		return maPtIssEmgListDAO;
	}

	public void setMaPtIssEmgListDAO(MaPtIssEmgListDAO maPtIssEmgListDAO) 
	{
		this.maPtIssEmgListDAO = maPtIssEmgListDAO;
	}

    public List findPtIssEmgList(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user) throws RemoteException, ServiceException
    {      
        return maPtIssEmgListDAO.findPtIssEmgList(maPtIssEmgCommonDTO,user);
    }

    @Override
    public int deleteKey(String[] deleteRows)
    {
        int result = 0;
        
        if(!deleteRows.equals(null)){
            for(String ptisslistId : deleteRows)
            {
                result = result + maPtIssEmgListDAO.deletePtIssEmg(ptisslistId);
            }
        }
            
        
        return result;
    }
    public String findTotalCount(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)
    {
        return maPtIssEmgListDAO.findTotalCount(maPtIssEmgCommonDTO, user);
    }



}

