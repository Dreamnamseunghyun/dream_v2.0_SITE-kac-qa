package enhance.kac.bd.safety.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.bd.safety.dao.KacBdSafetyUsrListDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.service.KacBdSafetyUsrListService;

/**
 * 안전컨설팅 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="kacBdSafetyUsrListServiceTarget"
 * @spring.txbn id="kacBdSafetyUsrListService"
 * @spring.property name="kacBdSafetyUsrListDAO" ref="kacBdSafetyUsrListDAO"
 */
public class KacBdSafetyUsrListServiceImpl implements KacBdSafetyUsrListService
{

    //수행자DAO
    private KacBdSafetyUsrListDAO kacBdSafetyUsrListDAO=null;
    public KacBdSafetyUsrListDAO getKacBdSafetyUsrListDAO()
    {
        return kacBdSafetyUsrListDAO;
    }
    public void setKacBdSafetyUsrListDAO(KacBdSafetyUsrListDAO kacBdSafetyUsrListDAO)
    {
        this.kacBdSafetyUsrListDAO = kacBdSafetyUsrListDAO;
    }


    public List findSafetyList(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user) throws RemoteException, ServiceException
    {
        return kacBdSafetyUsrListDAO.findSafetyList(kacBdSafetyUsrCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                result = result + kacBdSafetyUsrListDAO.deleteBd(id,compNo);
            }
        }


        return result;
    }

    public String findTotalCount(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user)
    {
        return kacBdSafetyUsrListDAO.findTotalCount(kacBdSafetyUsrCommonDTO, user);
    }

}

