package dream.invt.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.invt.list.dao.InvtPrcListDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtPrcListService;

/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id: InvtPrcListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtPrcListServiceTarget"
 * @spring.txbn id="invtPrcListService"
 * @spring.property name="invtPrcListDAO" ref="invtPrcListDAO"
 */
public class InvtPrcListServiceImpl implements InvtPrcListService
{
    private InvtPrcListDAO invtPrcListDAO = null;

    public InvtPrcListDAO getInvtPrcListDAO() {
		return invtPrcListDAO;
	}

	public void setInvtPrcListDAO(InvtPrcListDAO invtPrcListDAO) {
		this.invtPrcListDAO = invtPrcListDAO;
	}

	public List findList(InvtCommonDTO invtCommonDTO, User user) {
		// TODO Auto-generated method stub
		return invtPrcListDAO.findList(invtCommonDTO, user);
	}
	public String findTotalCount(InvtCommonDTO invtCommonDTO, User user)
    {
        return invtPrcListDAO.findTotalCount(invtCommonDTO, user);
    }
	@Override
	public int deleteList(String[] deleteRows, User loginUser) {
		int result = 0;

        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                // 첨부파일 자재별 거래처 삭제후 자재 삭제 
                result = result + invtPrcListDAO.deletePhase(id, loginUser);
                result = result + invtPrcListDAO.deleteInvtPrcList(id, loginUser);
            }
        }
        return result;
	}

}

