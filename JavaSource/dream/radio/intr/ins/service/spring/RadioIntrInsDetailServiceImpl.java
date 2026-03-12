package dream.radio.intr.ins.service.spring;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dao.RadioIntrInsDetailDAO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;
import dream.radio.intr.ins.service.RadioIntrInsDetailService;

/**
 * 전파혼신관리-점검일자
 * @author kim2107
 * @version $Id: RadioIntrInsDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="radioIntrInsDetailServiceTarget"
 * @spring.txbn id="radioIntrInsDetailService"
 * @spring.property name="radioIntrInsDetailDAO" ref="radioIntrInsDetailDAO"
 */
public class RadioIntrInsDetailServiceImpl implements RadioIntrInsDetailService
{
    private RadioIntrInsDetailDAO radioIntrInsDetailDAO = null;
    
    public RadioIntrInsDetailDAO getRadioIntrInsDetailDAO() {
		return radioIntrInsDetailDAO;
	}

	public void setRadioIntrInsDetailDAO(RadioIntrInsDetailDAO radioIntrInsDetailDAO) {
		this.radioIntrInsDetailDAO = radioIntrInsDetailDAO;
	}

	public RadioIntrInsDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO,User user)throws Exception
    {
        return radioIntrInsDetailDAO.findDetail(radioIntrCommonDTO, radioIntrInsListDTO,user);
    }
    
	public int updateDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO, RadioIntrCommonDTO radioIntrCommonDTO) throws Exception
    {        
        return radioIntrInsDetailDAO.updateDetail(radioIntrInsDetailDTO, radioIntrCommonDTO);
    }
	public int insertDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO, RadioIntrCommonDTO radioIntrCommonDTO) throws Exception
    {        
        return radioIntrInsDetailDAO.insertDetail( radioIntrInsDetailDTO, radioIntrCommonDTO);
    }
}
