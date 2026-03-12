package enhance.kac.edu.trainrecord.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordListService;

/**
 * 교육훈련기록부 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrainRecordListServiceTarget"
 * @spring.txbn id="eduTrainRecordListService"
 * @spring.property name="eduTrainRecordListDAO" ref="eduTrainRecordListDAO"
 */
public class EduTrainRecordListServiceImpl implements EduTrainRecordListService
{
    private EduTrainRecordListDAO eduTrainRecordListDAO=null;
    
    public EduTrainRecordListDAO getEduTrainRecordListDAO()
    {
        return eduTrainRecordListDAO;
    }
    public void setEduTrainRecordListDAO(EduTrainRecordListDAO eduTrainRecordListDAO)
    {
        this.eduTrainRecordListDAO = eduTrainRecordListDAO;
    }
    
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user) throws RemoteException, ServiceException
    {
       return eduTrainRecordListDAO.findList(eduTrainRecordCommonDTO, user);
    }

    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user)
    {
        return eduTrainRecordListDAO.findTotalCount(eduTrainRecordCommonDTO, user);
    }
}
