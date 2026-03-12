package enhance.kac.bd.safety.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.bd.safety.dao.KacBdSafetyListDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.service.KacBdSafetyListService;

/**
 * 안전컨설팅 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="kacBdSafetyListServiceTarget"
 * @spring.txbn id="kacBdSafetyListService"
 * @spring.property name="kacBdSafetyListDAO" ref="kacBdSafetyListDAO"
 */
public class KacBdSafetyListServiceImpl implements KacBdSafetyListService
{

    //안전컨설팅DAO
    private KacBdSafetyListDAO kacBdSafetyListDAO=null;
    public KacBdSafetyListDAO getKacBdSafetyListDAO()
    {
        return kacBdSafetyListDAO;
    }


    public void setKacBdSafetyListDAO(KacBdSafetyListDAO kacBdSafetyListDAO)
    {
        this.kacBdSafetyListDAO = kacBdSafetyListDAO;
    }


    public List findSafetyList(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user) throws RemoteException, ServiceException
    {


        return kacBdSafetyListDAO.findSafetyList(kacBdSafetyCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //안전 컨설팅의 수행자
                result = result + kacBdSafetyListDAO.deleteUsr(id, compNo);
                //안전컨설팅
                result = result + kacBdSafetyListDAO.deleteBd(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user)
    {
        return kacBdSafetyListDAO.findTotalCount(kacBdSafetyCommonDTO, user);
    }



}

