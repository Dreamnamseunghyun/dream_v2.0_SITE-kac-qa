package dream.consult.program.uploaddata.service.spring;

import common.bean.User;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataDetailDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataDetailService;

/**
 * 업로드데이타 - 상세 serviceimpl 
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="consultProgramUploadDataDetailServiceTarget"
 * @spring.txbn id="consultProgramUploadDataDetailService"
 * @spring.property name="consultProgramUploadDataDetailDAO" ref="consultProgramUploadDataDetailDAO"
 */
public class ConsultProgramUploadDataDetailServiceImpl implements ConsultProgramUploadDataDetailService
{
    private ConsultProgramUploadDataDetailDAO consultProgramUploadDataDetailDAO = null;
    
    public ConsultProgramUploadDataDetailDAO getConsultProgramUploadDataDetailDAO() {
		return consultProgramUploadDataDetailDAO;
	}

	public void setConsultProgramUploadDataDetailDAO(ConsultProgramUploadDataDetailDAO consultProgramUploadDataDetailDAO) {
		this.consultProgramUploadDataDetailDAO = consultProgramUploadDataDetailDAO;
	}

	public ConsultProgramUploadDataDetailDTO findDetail(String id, User user)throws Exception
    {
        return consultProgramUploadDataDetailDAO.findDetail(id, user);
    }
	
	public int insertDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception
    {        
        return consultProgramUploadDataDetailDAO.insertDetail(consultProgramUploadDataDetailDTO, user);
    }
	
	public int updateDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception
    {        
        return consultProgramUploadDataDetailDAO.updateDetail(consultProgramUploadDataDetailDTO, user);
    }

	public String checkTableExist(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception
	{
	    return consultProgramUploadDataDetailDAO.checkTableExist(consultProgramUploadDataDetailDTO, user);
	}
	
    public int completeDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception
    {
        consultProgramUploadDataDetailDAO.completeDetail(consultProgramUploadDataDetailDTO, user);
//        consultProgramUploadDataDetailDAO.setComments(consultProgramUploadDataDetailDTO, user);
        
        return consultProgramUploadDataDetailDAO.updateStatus(consultProgramUploadDataDetailDTO, user);
    }
    public int dropTable(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception
    {
        String result = "";
        
        result = consultProgramUploadDataDetailDAO.checkTableExist(consultProgramUploadDataDetailDTO, user);
        
        if("0".equals(result))
        {
            consultProgramUploadDataDetailDAO.updateStatusAsW(consultProgramUploadDataDetailDTO, user);
        }
        else
        {
            consultProgramUploadDataDetailDAO.dropTable(consultProgramUploadDataDetailDTO, user);
            consultProgramUploadDataDetailDAO.updateStatusAsW(consultProgramUploadDataDetailDTO, user);
        }
        return 0;
    }

}
