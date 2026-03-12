package enhance.kac.work.report.field.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.work.report.field.dao.KacWorkReportFieldDAO;
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;
import enhance.kac.work.report.field.service.KacWorkReportFieldService;


/**
 * 근무보고(현장)  serviceimpl
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacWorkReportFieldServiceTarget"
 * @spring.txbn id="kacWorkReportFieldService"
 * @spring.property name="kacWorkReportFieldDAO" ref="kacWorkReportFieldDAO"
 */
public class KacWorkReportFieldServiceImpl implements KacWorkReportFieldService
{
    private KacWorkReportFieldDAO kacWorkReportFieldDAO = null;

    public KacWorkReportFieldDAO getKacWorkReportFieldDAO() {
		return kacWorkReportFieldDAO;
	}

	public void setKacWorkReportFieldDAO(KacWorkReportFieldDAO kacWorkReportFieldDAO) {
		this.kacWorkReportFieldDAO = kacWorkReportFieldDAO;
	}
	
	public List findList(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user)
    {      
        return kacWorkReportFieldDAO.findList(kacWorkReportFieldDTO, user);
    }

	public String findTotalCount(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception 
	{
		return kacWorkReportFieldDAO.findTotalCount(kacWorkReportFieldDTO, user);
	}

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + kacWorkReportFieldDAO.deleteList(id, user);
            }
        return result;
    }
    
    public int insertDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception
    {
        return kacWorkReportFieldDAO.insertDetail(kacWorkReportFieldDTO, user);
    }
    
    public int updateDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception
    {
         return kacWorkReportFieldDAO.updateDetail(kacWorkReportFieldDTO, user);
    }

    @Override
    public String validCheck(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception
    {
        //현장명, 근무일자, 근무형태는 중복 저장할 수 없음.
        KacWorkReportFieldDTO validDTO = new KacWorkReportFieldDTO();
        
        validDTO.setFilterEqLocId(kacWorkReportFieldDTO.getEqLocId());
        validDTO.setFilterFromWorkDate(kacWorkReportFieldDTO.getWorkDate());
        validDTO.setFilterToWorkDate(kacWorkReportFieldDTO.getWorkDate());
        validDTO.setFilterWorkType(kacWorkReportFieldDTO.getWorkType());
        validDTO.setNotWrkRptFieldId(kacWorkReportFieldDTO.getWrkRptFieldId());
        
        List<Map> list = this.findList(validDTO, user);
        
        return String.valueOf(list.size());
    }
}