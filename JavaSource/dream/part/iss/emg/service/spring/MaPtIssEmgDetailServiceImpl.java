package dream.part.iss.emg.service.spring;

import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import intf.enhance.dymos.erp.maerpeai.service.MaErpIfService;
import dream.part.iss.emg.dao.MaPtIssEmgDetailDAO;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;
import dream.part.iss.emg.dto.MaPtIssEmgDetailDTO;
import dream.part.iss.emg.service.MaPtIssEmgDetailService;

/**
 * 긴급출고 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtIssEmgDetailServiceTarget"
 * @spring.txbn id="maPtIssEmgDetailService"
 * @spring.property name="maPtIssEmgDetailDAO" ref="maPtIssEmgDetailDAO"
 * @spring.property name="maErpIfService" ref="maErpIfService"
 */
public class MaPtIssEmgDetailServiceImpl implements MaPtIssEmgDetailService
{
    private MaPtIssEmgDetailDAO maPtIssEmgDetailDAO = null;
    
    private MaErpIfService maErpIfService = null;

    public MaErpIfService getMaErpIfService()
    {
        return maErpIfService;
    }

    public void setMaErpIfService(MaErpIfService maErpIfService)
    {
        this.maErpIfService = maErpIfService;
    }

    public MaPtIssEmgDetailDAO getMaPtIssEmgDetailDAO() 
    {
		return maPtIssEmgDetailDAO;
	}

	public void setMaPtIssEmgDetailDAO(MaPtIssEmgDetailDAO maPtIssEmgDetailDAO) 
	{
		this.maPtIssEmgDetailDAO = maPtIssEmgDetailDAO;
	}

	public MaPtIssEmgDetailDTO findDetail(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)throws Exception
    {
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = maPtIssEmgDetailDAO.findDetail(maPtIssEmgCommonDTO, user);
        
        return maPtIssEmgDetailDTO;
    }
	
	public int insertDetail(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User loginUser) throws Exception
    {   
	    int result = 0;
	    //TAPTISSLIST 입력
	    result = maPtIssEmgDetailDAO.insertPtIssEmgList(maPtIssEmgDetailDTO, loginUser);
	    
        return result;
    }
	
	public int updateDetail(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User loginUser) throws Exception
    {   
	    int result = 0;
	    //TAPTISSLIST 수정
	    result=+ maPtIssEmgDetailDAO.updatePtIssEmgList(maPtIssEmgDetailDTO);

	    return result;
    }

	public void issueComp(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User user)throws RemoteException, ServiceException {
		maPtIssEmgDetailDAO.issueComp(maPtIssEmgDetailDTO);
	}
    
}
