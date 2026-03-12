package enhance.kac.edu.trainrecord.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;

/**
 * 교육훈련기록부  - 교육과정 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordCrsDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrainRecordCrsDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrainRecordCrsDetailDTO findDetail(EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTo, User user) throws Exception;
}
