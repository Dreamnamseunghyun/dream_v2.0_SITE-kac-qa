package enhance.kac.edu.trainrecord.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordWorkListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordWorkListService;

/**
 * 교육훈련기록부 - 업무이력 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrainRecordWorkListServiceTarget"
 * @spring.txbn id="eduTrainRecordWorkListService"
 * @spring.property name="eduTrainRecordWorkListDAO" ref="eduTrainRecordWorkListDAO"
 */
public class EduTrainRecordWorkListServiceImpl implements EduTrainRecordWorkListService
{
    private EduTrainRecordWorkListDAO eduTrainRecordWorkListDAO=null;
    
    public EduTrainRecordWorkListDAO getEduTrainRecordWorkListDAO()
    {
        return eduTrainRecordWorkListDAO;
    }

    public void setEduTrainRecordWorkListDAO(EduTrainRecordWorkListDAO eduTrainRecordWorkListDAO)
    {
        this.eduTrainRecordWorkListDAO = eduTrainRecordWorkListDAO;
    }

    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrainRecordWorkListDAO.findList(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO, user);
    }

    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user)
    {
        return eduTrainRecordWorkListDAO.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO, user);
    }
}
