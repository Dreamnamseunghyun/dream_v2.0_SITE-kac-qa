package enhance.kac.edu.trainrecord.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;

/**
 * 교육훈련기록부  - 교육과정 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrainRecordCrsListService
{     
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO,User user);
}
