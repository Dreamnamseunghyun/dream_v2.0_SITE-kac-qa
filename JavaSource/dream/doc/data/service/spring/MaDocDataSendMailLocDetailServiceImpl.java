package dream.doc.data.service.spring;

import common.bean.User;
import dream.doc.data.dao.MaDocDataSendMailLocDetailDAO;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;
import dream.doc.data.service.MaDocDataSendMailLocDetailService;

/**
 * 메일발송현장 - 상세 serviceimpl 
 * 
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocDetailServiceImpl.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
 * @since   1.0
 * 
 * @spring.bean id="maDocDataSendMailLocDetailServiceTarget"
 * @spring.txbn id="maDocDataSendMailLocDetailService"
 * @spring.property name="maDocDataSendMailLocDetailDAO" ref="maDocDataSendMailLocDetailDAO"
 */
public class MaDocDataSendMailLocDetailServiceImpl implements MaDocDataSendMailLocDetailService
{
    private MaDocDataSendMailLocDetailDAO maDocDataSendMailLocDetailDAO = null;
    
    public MaDocDataSendMailLocDetailDAO getMaDocDataSendMailLocDetailDAO() 
    {
		return maDocDataSendMailLocDetailDAO;
	}

	public void setMaDocDataSendMailLocDetailDAO(MaDocDataSendMailLocDetailDAO maDocDataSendMailLocDetailDAO) 
	{
		this.maDocDataSendMailLocDetailDAO = maDocDataSendMailLocDetailDAO;
	}

	public MaDocDataSendMailLocDetailDTO findDetail(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {	    
        return maDocDataSendMailLocDetailDAO.findDetail(maDocDataSendMailLocListDTO, user);
    }
    
	public int insertDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user) throws Exception
    {        
        return maDocDataSendMailLocDetailDAO.insertDetail(maDocDataSendMailLocDetailDTO, user);
    }
	
	public int updateDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user) throws Exception
    {        
        return maDocDataSendMailLocDetailDAO.updateDetail(maDocDataSendMailLocDetailDTO, user);
    }
}
