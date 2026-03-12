package enhance.kac.edu.trainrecord.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;

/**
 * 교육훈련기록부 - 교육과정 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrainRecordCrsListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user);
    public String findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user);
}
