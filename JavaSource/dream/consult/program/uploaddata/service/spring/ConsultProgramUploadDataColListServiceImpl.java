package dream.consult.program.uploaddata.service.spring;

import java.util.List;

import common.bean.User;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataColListDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataColListService;

/**
 * 컬럼 - List Service implements
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="consultProgramUploadDataColListServiceTarget"
 * @spring.txbn id="consultProgramUploadDataColListService"
 * @spring.property name="consultProgramUploadDataColListDAO" ref="consultProgramUploadDataColListDAO"
 */
public class ConsultProgramUploadDataColListServiceImpl implements ConsultProgramUploadDataColListService
{
    private ConsultProgramUploadDataColListDAO consultProgramUploadDataColListDAO = null;

    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception
    {      
        return consultProgramUploadDataColListDAO.findList(consultProgramUploadDataCommonDTO,consultProgramUploadDataColListDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + consultProgramUploadDataColListDAO.deleteList(id, user);
            }
        return result;
    }

    public ConsultProgramUploadDataColListDAO getConsultProgramUploadDataColListDAO() {
        return consultProgramUploadDataColListDAO;
    }

    public void setConsultProgramUploadDataColListDAO(ConsultProgramUploadDataColListDAO consultProgramUploadDataColListDAO) {
        this.consultProgramUploadDataColListDAO = consultProgramUploadDataColListDAO;
    }    
    
    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user)  throws Exception
    {
        return consultProgramUploadDataColListDAO.findTotalCount(consultProgramUploadDataCommonDTO, consultProgramUploadDataColListDTO, user);
    }
}
