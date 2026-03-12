package dream.consult.program.help.service.spring;

import dream.consult.program.help.dao.MaHelpDetailDAO;
import dream.consult.program.help.dto.MaHelpCommonDTO;
import dream.consult.program.help.dto.MaHelpDetailDTO;
import dream.consult.program.help.service.MaHelpDetailService;

/**
 * 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maHelpDetailServiceTarget"
 * @spring.txbn id="maHelpDetailService"
 * @spring.property name="maHelpDetailDAO" ref="maHelpDetailDAO"
 */
public class MaHelpDetailServiceImpl implements MaHelpDetailService
{
    private MaHelpDetailDAO maHelpDetailDAO = null;
    
    public MaHelpDetailDAO getMaHelpDetailDAO() 
    {
		return maHelpDetailDAO;
	}

	public void setMaHelpDetailDAO(MaHelpDetailDAO maHelpDetailDAO) 
	{
		this.maHelpDetailDAO = maHelpDetailDAO;
	}

	public MaHelpDetailDTO findDetail(MaHelpCommonDTO maHelpCommonDTO)throws Exception
    {
        return maHelpDetailDAO.findDetail(maHelpCommonDTO);
    }
    
	public int insertDetail(MaHelpDetailDTO maHelpDetailDTO) throws Exception
    {        
        return maHelpDetailDAO.insertDetail(maHelpDetailDTO);
    }
	
	public int updateDetail(MaHelpDetailDTO maHelpDetailDTO) throws Exception
    {        
        return maHelpDetailDAO.updateDetail(maHelpDetailDTO);
    }
	public void requestDetail(MaHelpDetailDTO maHelpDetailDTO) 
	{
		String gowrkimpId = maHelpDetailDAO.getNextSequence("SQAGOWRKIMP_ID");
		maHelpDetailDTO.setGowrkimpId(gowrkimpId);

		maHelpDetailDAO.insertGowrkimp(maHelpDetailDTO);
		
		maHelpDetailDTO.setHelpdeskStatus("RQ");
		maHelpDetailDAO.updateDetail(maHelpDetailDTO);
		
	}
}
