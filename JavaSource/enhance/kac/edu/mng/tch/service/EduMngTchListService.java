package enhance.kac.edu.mng.tch.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngTchListService
{     
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO,User user);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: EduMngTchListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, String compNo) throws Exception;
}
