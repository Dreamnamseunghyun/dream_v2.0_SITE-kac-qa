package dream.consult.program.uploaddata.service.spring;

import common.bean.User;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataColDetailDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataColDetailService;

/**
 * 컬럼 - Detail Service implements
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="consultProgramUploadDataColDetailServiceTarget"
 * @spring.txbn id="consultProgramUploadDataColDetailService"
 * @spring.property name="consultProgramUploadDataColDetailDAO" ref="consultProgramUploadDataColDetailDAO"
 */
public class ConsultProgramUploadDataColDetailServiceImpl implements ConsultProgramUploadDataColDetailService
{
    private ConsultProgramUploadDataColDetailDAO consultProgramUploadDataColDetailDAO = null;
    
    public ConsultProgramUploadDataColDetailDTO findDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception
    {
    	return consultProgramUploadDataColDetailDAO.findDetail(consultProgramUploadDataCommonDTO,consultProgramUploadDataColListDTO, user);
    }
    
    public int insertDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user) throws Exception
    {
     	return consultProgramUploadDataColDetailDAO.insertDetail(consultProgramUploadDataCommonDTO,consultProgramUploadDataColDetailDTO, user);
    }
    
    public int updateDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user) throws Exception
    {
     	return consultProgramUploadDataColDetailDAO.updateDetail(consultProgramUploadDataCommonDTO,consultProgramUploadDataColDetailDTO, user);
    }

	public ConsultProgramUploadDataColDetailDAO getConsultProgramUploadDataColDetailDAO() {
		return consultProgramUploadDataColDetailDAO;
	}

	public void setConsultProgramUploadDataColDetailDAO(ConsultProgramUploadDataColDetailDAO consultProgramUploadDataColDetailDAO) {
		this.consultProgramUploadDataColDetailDAO = consultProgramUploadDataColDetailDAO;
	}
    

}
