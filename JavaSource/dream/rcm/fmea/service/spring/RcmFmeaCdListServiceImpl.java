package dream.rcm.fmea.service.spring;

import java.util.List;

import dream.rcm.fmea.dao.RcmFmeaCdListDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;
import dream.rcm.fmea.service.RcmFmeaCdListService;


/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id: RcmFmeaCdListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="rcmFmeaCdListServiceTarget"
 * @spring.txbn id="rcmFmeaCdListService"
 * @spring.property name="rcmFmeaCdListDAO" ref="rcmFmeaCdListDAO"
 */
public class RcmFmeaCdListServiceImpl implements RcmFmeaCdListService
{
    private RcmFmeaCdListDAO rcmFmeaCdListDAO = null;

    public RcmFmeaCdListDAO getRcmFmeaCdListDAO() {
		return rcmFmeaCdListDAO;
	}
	public void setRcmFmeaCdListDAO(RcmFmeaCdListDAO rcmFmeaCdListDAO) {
		this.rcmFmeaCdListDAO = rcmFmeaCdListDAO;
	}
	
	public List findList(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCdListDTO rcmFmeaCdListDTO)
    {      
        return rcmFmeaCdListDAO.findList(rcmFmeaCommonDTO, rcmFmeaCdListDTO);
    }
	
	public int deleteList(String[] deleteRows) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + rcmFmeaCdListDAO.deleteList(deleteRows[i] );
        }
        
        return result;
    }
}

