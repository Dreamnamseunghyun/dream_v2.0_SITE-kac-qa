package dream.radio.intr.req.service.spring;

import java.util.List;

import common.bean.User;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dao.RadioIntrReqListDAO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;
import dream.radio.intr.req.service.RadioIntrReqListService;

/**
 * 전파혼신관리-긴급출동 목록
 * @author kim21017
 * @version $Id: RadioIntrReqListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="radioIntrReqListServiceTarget"
 * @spring.txbn id="radioIntrReqListService"
 * @spring.property name="radioIntrReqListDAO" ref="radioIntrReqListDAO"
 */
public class RadioIntrReqListServiceImpl implements RadioIntrReqListService
{
    private RadioIntrReqListDAO radioIntrReqListDAO = null;


	public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrReqListDTO radioIntrReqListDTO, User loginUser)
    {      
        return radioIntrReqListDAO.findList(radioIntrCommonDTO, radioIntrReqListDTO, loginUser);
    }

	public RadioIntrReqListDAO getRadioIntrReqListDAO() {
		return radioIntrReqListDAO;
	}

	public void setRadioIntrReqListDAO(RadioIntrReqListDAO radioIntrReqListDAO) {
		this.radioIntrReqListDAO = radioIntrReqListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + radioIntrReqListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
	public String findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        return radioIntrReqListDAO.findTotalCount(radioIntrCommonDTO, user);
    }
}

