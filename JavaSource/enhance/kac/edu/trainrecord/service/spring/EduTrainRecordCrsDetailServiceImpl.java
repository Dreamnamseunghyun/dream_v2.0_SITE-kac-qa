package enhance.kac.edu.trainrecord.service.spring;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCrsDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCrsDetailService;

/**
 * 교육훈련기록부 - 교육과정 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordCrsDetailServiceTarget"
 * @spring.txbn id="eduTrainRecordCrsDetailService"
 * @spring.property name="eduTrainRecordCrsDetailDAO" ref="eduTrainRecordCrsDetailDAO"
 * 
 */
public class EduTrainRecordCrsDetailServiceImpl implements EduTrainRecordCrsDetailService
{
    private EduTrainRecordCrsDetailDAO eduTrainRecordCrsDetailDAO=null;
    
    public EduTrainRecordCrsDetailDAO getEduTrainRecordCrsDetailDAO()
    {
        return eduTrainRecordCrsDetailDAO;
    }

    public void setEduTrainRecordCrsDetailDAO(EduTrainRecordCrsDetailDAO eduTrainRecordCrsDetailDAO)
    {
        this.eduTrainRecordCrsDetailDAO = eduTrainRecordCrsDetailDAO;
    }

    public EduTrainRecordCrsDetailDTO findDetail(EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user) throws Exception
    {
        return eduTrainRecordCrsDetailDAO.findDetail(eduTrainRecordCrsCommonDTO, user);
    }
}
