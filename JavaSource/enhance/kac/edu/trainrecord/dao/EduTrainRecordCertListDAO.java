package enhance.kac.edu.trainrecord.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;

/**
 * 교육훈련기록부 - 자격 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrainRecordCertListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user);
    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user);
}
