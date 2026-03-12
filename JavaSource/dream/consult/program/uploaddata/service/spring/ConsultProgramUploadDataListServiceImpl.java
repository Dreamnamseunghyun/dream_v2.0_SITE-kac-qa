package dream.consult.program.uploaddata.service.spring;

import java.util.List;

import common.bean.User;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataListDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataListService;

/**
 * 업로드데이타 - 목록 serviceimpl
 * @author youngjoo38
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="consultProgramUploadDataListServiceTarget"
 * @spring.txbn id="consultProgramUploadDataListService"
 * @spring.property name="consultProgramUploadDataListDAO" ref="consultProgramUploadDataListDAO"
 */
public class ConsultProgramUploadDataListServiceImpl implements ConsultProgramUploadDataListService
{
    private ConsultProgramUploadDataListDAO consultProgramUploadDataListDAO = null;

    public ConsultProgramUploadDataListDAO getConsultProgramUploadDataListDAO() {
		return consultProgramUploadDataListDAO;
	}

	public void setConsultProgramUploadDataListDAO(ConsultProgramUploadDataListDAO consultProgramUploadDataListDAO) {
		this.consultProgramUploadDataListDAO = consultProgramUploadDataListDAO;
	}

	public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user)
    {      
        return consultProgramUploadDataListDAO.findList(consultProgramUploadDataCommonDTO,user);
    }
	
	public int delete(String[] deleteRows) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + consultProgramUploadDataListDAO.delete(id);
            }
        return result;
    }

    @Override
    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user) throws Exception
    {
        return consultProgramUploadDataListDAO.findTotalCount(consultProgramUploadDataCommonDTO, user);
    }
}

