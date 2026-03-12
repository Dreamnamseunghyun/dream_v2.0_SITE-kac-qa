package enhance.kac.edu.trainrecord.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCrsListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCrsListService;

/**
 * 교육훈련기록부 - 교육과정 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrainRecordCrsListServiceTarget"
 * @spring.txbn id="eduTrainRecordCrsListService"
 * @spring.property name="eduTrainRecordCrsListDAO" ref="eduTrainRecordCrsListDAO"
 */
public class EduTrainRecordCrsListServiceImpl implements EduTrainRecordCrsListService
{
    private EduTrainRecordCrsListDAO eduTrainRecordCrsListDAO=null;
    
    public EduTrainRecordCrsListDAO getEduTrainRecordCrsListDAO()
    {
        return eduTrainRecordCrsListDAO;
    }

    public void setEduTrainRecordCrsListDAO(EduTrainRecordCrsListDAO eduTrainRecordCrsListDAO)
    {
        this.eduTrainRecordCrsListDAO = eduTrainRecordCrsListDAO;
    }

    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrainRecordCrsListDAO.findList(eduTrainRecordCommonDTO, eduTrainRecordCrsCommonDTO, user);
    }

    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user)
    {
        return eduTrainRecordCrsListDAO.findTotalCount(eduTrainRecordCommonDTO, eduTrainRecordCrsCommonDTO, user);
    }
}
