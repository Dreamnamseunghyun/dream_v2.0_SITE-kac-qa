package dream.mgr.mail.service.spring;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import common.bean.MwareConfig;
import common.util.MailUtil;
import common.util.QueryBuffer;
import dream.mgr.mail.dao.MaMailDetailDAO;
import dream.mgr.mail.dto.MaMailCommonDTO;
import dream.mgr.mail.dto.MaMailDetailDTO;
import dream.mgr.mail.service.MaMailDetailService;

/**
 * 메일수신자설정 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaMailDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMailDetailServiceTarget"
 * @spring.txbn id="maMailDetailService"
 * @spring.property name="maMailDetailDAO" ref="maMailDetailDAO"
 */
public class MaMailDetailServiceImpl implements MaMailDetailService
{
    private MaMailDetailDAO maMailDetailDAO = null;
    
    public MaMailDetailDAO getMaMailDetailDAO() {
		return maMailDetailDAO;
	}

	public void setMaMailDetailDAO(MaMailDetailDAO maMailDetailDAO) {
		this.maMailDetailDAO = maMailDetailDAO;
	}

	public MaMailDetailDTO findDetail(MaMailCommonDTO maMailCommonDTO)throws Exception
    {
        return maMailDetailDAO.findDetail(maMailCommonDTO);
    }
	
	public int updateDetail(MaMailDetailDTO maMailDetailDTO) throws Exception
    {        
        return maMailDetailDAO.updateDetail(maMailDetailDTO);
    }
	
	public int insertDetail(MaMailDetailDTO maMailDetailDTO) throws Exception
    {        
        return maMailDetailDAO.insertDetail(maMailDetailDTO);
    }
	
	public int sendMessage(MaMailDetailDTO maMailDetailDTO) throws Exception
    {   
		// 받는사람 메일주소 조회
		String[] receiveMailArr = maMailDetailDAO.findMailList(maMailDetailDTO.getMailListId());
		// DB조회 쿼리문 
		List resultList = maMailDetailDAO.sendMessageQuery(maMailDetailDTO.getScript());
		
		// 메일 본문 내용(테이블 형식으로)
		String contents = MailUtil.getContents(resultList);
		
		// 메일 제목
		String title = maMailDetailDTO.getMailDesc();
		
		// 회사 번호
		String compNo = maMailDetailDTO.getCompNo();
		
		// 보내는사람 메일주소
		String mailSenderId = MwareConfig.getMailSenderId();
		// 보내는 사람 메일 패스워드
		String mailSenderPwd = MwareConfig.getMailSenderPwd();
		
		MailUtil.sendMail(receiveMailArr, mailSenderId, mailSenderPwd, contents, title, compNo); 
		
		return 0;
    }
}
