package enhance.kac.edu.trplan.routine.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trplan.routine.dao.EduTrplanRoutineListDAO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.service.EduTrplanRoutineListService;

/**
 * 정기교육훈련 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanRoutineListServiceTarget"
 * @spring.txbn id="eduTrplanRoutineListService"
 * @spring.property name="eduTrplanRoutineListDAO" ref="eduTrplanRoutineListDAO"
 */
public class EduTrplanRoutineListServiceImpl implements EduTrplanRoutineListService
{

    //정기교육훈련DAO
    private EduTrplanRoutineListDAO eduTrplanRoutineListDAO=null;
    public EduTrplanRoutineListDAO getEduTrplanRoutineListDAO()
    {
        return eduTrplanRoutineListDAO;
    }


    public void setEduTrplanRoutineListDAO(EduTrplanRoutineListDAO eduTrplanRoutineListDAO)
    {
        this.eduTrplanRoutineListDAO = eduTrplanRoutineListDAO;
    }


    public List findList(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduTrplanRoutineListDAO.findList(eduTrplanRoutineCommonDTO, user);
    }

    public String findTotalCount(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user)
    {
        return eduTrplanRoutineListDAO.findTotalCount(eduTrplanRoutineCommonDTO, user);
    }
}

