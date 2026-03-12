package dream.radio.intr.service.spring;

import common.bean.User;
import dream.radio.intr.dao.RadioIntrDetailDAO;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;
import dream.radio.intr.service.RadioIntrDetailService;

/**
 * 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: RadioIntrDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="radioIntrDetailServiceTarget"
 * @spring.txbn id="radioIntrDetailService"
 * @spring.property name="radioIntrDetailDAO" ref="radioIntrDetailDAO"
 */
public class RadioIntrDetailServiceImpl implements RadioIntrDetailService
{
    private RadioIntrDetailDAO radioIntrDetailDAO = null;
    
    public RadioIntrDetailDAO getRadioIntrDetailDAO() {
		return radioIntrDetailDAO;
	}

	public void setRadioIntrDetailDAO(RadioIntrDetailDAO radioIntrDetailDAO) {
		this.radioIntrDetailDAO = radioIntrDetailDAO;
	}

	public RadioIntrDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, User user)throws Exception
    {
        return radioIntrDetailDAO.findDetail(radioIntrCommonDTO, user);
    }
	
	public int updateDetail(RadioIntrDetailDTO radioIntrDetailDTO, User user) throws Exception
    {        
		return radioIntrDetailDAO.updateDetail(radioIntrDetailDTO);
    }

	public int insertDetail(RadioIntrDetailDTO radioIntrDetailDTO, User user) throws Exception
    {        
        return radioIntrDetailDAO.insertDetail(radioIntrDetailDTO);
    }
}
