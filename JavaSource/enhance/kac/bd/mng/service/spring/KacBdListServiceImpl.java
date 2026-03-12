package enhance.kac.bd.mng.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.bd.mng.dao.KacBdListDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.service.KacBdListService;

/**
 * 장애보고 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="kacBdListServiceTarget"
 * @spring.txbn id="kacBdListService"
 * @spring.property name="kacBdListDAO" ref="kacBdListDAO"
 */
public class KacBdListServiceImpl implements KacBdListService
{
   
   private KacBdListDAO kacBdListDAO=null;

   public KacBdListDAO getKacBdListDAO()
    {
    return kacBdListDAO;
    }

    public void setKacBdListDAO(KacBdListDAO kacBdListDAO)
    {
    this.kacBdListDAO = kacBdListDAO;
    }

    
    public List findBdList(KacBdCommonDTO kacBdCommonDTO, User user) throws RemoteException, ServiceException
    {
         return kacBdListDAO.findBdList(kacBdCommonDTO, user);
    }

    
    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        System.out.println("여기를 들어오는거냐?");
        if(!deleteRows.equals(null)){
            for(String bdlsdId : deleteRows)
            {
                result = result + kacBdListDAO.deleteBd(bdlsdId,compNo);
            }
        }
            
        
        return result;
    }

    public String findTotalCount(KacBdCommonDTO kacBdCommonDTO,User user)
    {
        return kacBdListDAO.findTotalCount(kacBdCommonDTO, user);
    }
	
}

