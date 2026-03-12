package enhance.kac.edu.mng.tool.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;

public interface EduMngToolListService
{     
    public List findList(EduMngToolCommonDTO eduMngToolCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduMngToolCommonDTO eduMngToolCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}
