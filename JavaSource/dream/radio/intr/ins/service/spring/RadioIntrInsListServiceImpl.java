package dream.radio.intr.ins.service.spring;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dao.RadioIntrInsListDAO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;
import dream.radio.intr.ins.service.RadioIntrInsListService;

/**
 * 전파혼신관리-점검일자 목록
 * @author kim21017
 * @version $Id: RadioIntrInsListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="radioIntrInsListServiceTarget"
 * @spring.txbn id="radioIntrInsListService"
 * @spring.property name="radioIntrInsListDAO" ref="radioIntrInsListDAO"
 */
public class RadioIntrInsListServiceImpl implements RadioIntrInsListService
{
    private RadioIntrInsListDAO radioIntrInsListDAO = null;


	public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO, User loginUser)
    {      
        return radioIntrInsListDAO.findList(radioIntrCommonDTO, radioIntrInsListDTO, loginUser);
    }

	public RadioIntrInsListDAO getRadioIntrInsListDAO() {
		return radioIntrInsListDAO;
	}

	public void setRadioIntrInsListDAO(RadioIntrInsListDAO radioIntrInsListDAO) {
		this.radioIntrInsListDAO = radioIntrInsListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + radioIntrInsListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
	public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        return radioIntrInsListDAO.findTotalCount(radioIntrCommonDTO, user);
    }
}

