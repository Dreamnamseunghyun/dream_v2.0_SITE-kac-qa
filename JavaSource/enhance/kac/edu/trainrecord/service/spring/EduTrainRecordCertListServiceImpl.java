package enhance.kac.edu.trainrecord.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCertListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCertListService;

/**
 * 교육훈련기록부 - 자격 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrainRecordCertListServiceTarget"
 * @spring.txbn id="eduTrainRecordCertListService"
 * @spring.property name="eduTrainRecordCertListDAO" ref="eduTrainRecordCertListDAO"
 */
public class EduTrainRecordCertListServiceImpl implements EduTrainRecordCertListService
{
    private EduTrainRecordCertListDAO eduTrainRecordCertListDAO=null;
    
    public EduTrainRecordCertListDAO getEduTrainRecordCertListDAO()
    {
        return eduTrainRecordCertListDAO;
    }

    public void setEduTrainRecordCertListDAO(EduTrainRecordCertListDAO eduTrainRecordCertListDAO)
    {
        this.eduTrainRecordCertListDAO = eduTrainRecordCertListDAO;
    }

    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrainRecordCertListDAO.findList(eduTrainRecordCommonDTO, eduTrainRecordCertCommonDTO, user);
    }

    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user)
    {
        return eduTrainRecordCertListDAO.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordCertCommonDTO, user);
    }
}
