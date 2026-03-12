package dream.rcm.fmea.service.spring;

import dream.rcm.fmea.dao.RcmFmeaCdDetailDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;
import dream.rcm.fmea.service.RcmFmeaCdDetailService;

/**
 * 수신자
 * @author kim2107
 * @version $Id: RcmFmeaCdDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="rcmFmeaCdDetailServiceTarget"
 * @spring.txbn id="rcmFmeaCdDetailService"
 * @spring.property name="rcmFmeaCdDetailDAO" ref="rcmFmeaCdDetailDAO"
 */
public class RcmFmeaCdDetailServiceImpl implements RcmFmeaCdDetailService
{
    private RcmFmeaCdDetailDAO rcmFmeaCdDetailDAO = null;
    
    public RcmFmeaCdDetailDAO getRcmFmeaCdDetailDAO() {
		return rcmFmeaCdDetailDAO;
	}

	public void setRcmFmeaCdDetailDAO(RcmFmeaCdDetailDAO rcmFmeaCdDetailDAO) {
		this.rcmFmeaCdDetailDAO = rcmFmeaCdDetailDAO;
	}

	public RcmFmeaCdDetailDTO findDetail(RcmFmeaCdListDTO rcmFmeaCdListDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)throws Exception
    {
        return rcmFmeaCdDetailDAO.findDetail(rcmFmeaCdListDTO, rcmFmeaCommonDTO);
    }
    
	public int updateDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO) throws Exception
    {        
        return rcmFmeaCdDetailDAO.updateDetail(rcmFmeaCdDetailDTO, rcmFmeaCommonDTO);
    }
	public int insertDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO) throws Exception
    {        
        return rcmFmeaCdDetailDAO.insertDetail( rcmFmeaCdDetailDTO, rcmFmeaCommonDTO);
    }
}
