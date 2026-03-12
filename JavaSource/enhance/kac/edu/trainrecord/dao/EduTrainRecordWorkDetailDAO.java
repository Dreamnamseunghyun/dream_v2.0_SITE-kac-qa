package enhance.kac.edu.trainrecord.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkDetailDTO;

/**
 * 교육훈련기록부  - 업무이력 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordWorkDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrainRecordWorkDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrainRecordWorkDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTo, User user) throws Exception;
}
