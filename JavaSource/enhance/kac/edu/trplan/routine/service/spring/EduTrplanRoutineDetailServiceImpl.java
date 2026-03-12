package enhance.kac.edu.trplan.routine.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.routine.dao.EduTrplanRoutineDetailDAO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineDetailDTO;
import enhance.kac.edu.trplan.routine.service.EduTrplanRoutineDetailService;

/**
 * 정기교육훈련 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrplanRoutineDetailServiceTarget"
 * @spring.txbn id="eduTrplanRoutineDetailService"
 * @spring.property name="eduTrplanRoutineDetailDAO" ref="eduTrplanRoutineDetailDAO"
 * 
 */
public class EduTrplanRoutineDetailServiceImpl implements EduTrplanRoutineDetailService
{
    
    //정기교육훈련 DAO
    private EduTrplanRoutineDetailDAO eduTrplanRoutineDetailDAO=null;
    
    public EduTrplanRoutineDetailDAO getEduTrplanRoutineDetailDAO()
    {
        return eduTrplanRoutineDetailDAO;
    }

    public void setEduTrplanRoutineDetailDAO(EduTrplanRoutineDetailDAO eduTrplanRoutineDetailDAO)
    {
        this.eduTrplanRoutineDetailDAO = eduTrplanRoutineDetailDAO;
    }

    @Override
    public EduTrplanRoutineDetailDTO findDetail(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user) throws Exception
    {  
        return eduTrplanRoutineDetailDAO.findDetail(eduTrplanRoutineCommonDTO, user);
    }

    @Override
    public int updateDetail(EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduTrplanRoutineDetailDAO.updateDetail(eduTrplanRoutineDetailDTO,loginUser);
    }

}
