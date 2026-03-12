package dream.doc.data.service.spring;

import java.util.List;

import common.bean.User;
import dream.doc.data.dao.MaDocDataSendMailLocListDAO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;
import dream.doc.data.service.MaDocDataSendMailLocListService;

/**
 * 메일발송현장 - 목록 serviceimpl
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocListServiceImpl.java, v1.0 2018/09/29 14:33:00 nhkim8548 Exp $
 * @since   1.0
 * 
 * @spring.bean id="maDocDataSendMailLocListServiceTarget"
 * @spring.txbn id="maDocDataSendMailLocListService"
 * @spring.property name="maDocDataSendMailLocListDAO" ref="maDocDataSendMailLocListDAO"
 */
public class MaDocDataSendMailLocListServiceImpl implements MaDocDataSendMailLocListService
{
    private MaDocDataSendMailLocListDAO maDocDataSendMailLocListDAO = null;

    public MaDocDataSendMailLocListDAO getMaDocDataSendMailLocListDAO() 
    {
		return maDocDataSendMailLocListDAO;
	}
	public void setMaDocDataSendMailLocListDAO(MaDocDataSendMailLocListDAO maDocDataSendMailLocListDAO) 
	{
		this.maDocDataSendMailLocListDAO = maDocDataSendMailLocListDAO;
	}
	// grid 리스트 조회
	public List findList(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {      
        return maDocDataSendMailLocListDAO.findList(maDocDataSendMailLocListDTO, user);
    }
	// grid 카운트 조회
	public String findTotalCount(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        return maDocDataSendMailLocListDAO.findTotalCount(maDocDataSendMailLocListDTO, user);
    }
	// grid 삭제
	public int deleteList(String[] deleteRows, User user) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
        {
            for(String deleteRow : deleteRows)
            {
                result = result + maDocDataSendMailLocListDAO.delete(deleteRow, user);
            }
        }
        return result;
    }
}

