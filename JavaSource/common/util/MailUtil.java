package common.util;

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

import javax.mail.internet.MimeUtility;

import common.bean.MwareConfig;
import common.bean.User;

public class MailUtil
{
    public static String MAIL_ACCOUNT = ""; 
    public static String MAIL_PASSWORD = ""; 
    
    /**
     * 여러명한테 전송시 사용한다.
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @return
     * @throws Exception 
     */
    public static int sendMail(String[] receiver, String sender, String senderPwd, String content, String title, User user) throws Exception
    {
        return setMail(receiver, sender, senderPwd, content, title, user);       
    }
    
    /**
     * 여러명한테 전송시 사용한다.(로그아웃상태)
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @return
     * @throws Exception 
     */
    public static int sendMail(String[] receiver, String sender, String senderPwd, String content, String title, String compNo) throws Exception
    {
        return setMail(receiver, sender, senderPwd, content, title, compNo);       
    }
    
    /**
     * 받는 사람이 한명인 경우 전송한다.
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @return
     * @throws Exception 
     */
    public static int sendMail(String receiver, String sender, String senderPwd, String content, String title, User user) throws Exception
    {
        String[] receiverArray = new String[1];
        receiverArray[0] = receiver;
        return setMail(receiverArray, sender, senderPwd, content, title, user);
    }
    /**
     * 받는 사람이 한명인 경우 전송한다.(로그아웃상태)
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @param compNo
     * @return
     */
    public static int sendMail(String receiver, String sender, String senderPwd, String content, String title, String compNo) throws Exception
    {
        String[] receiverArray = new String[1];
        receiverArray[0] = receiver;
        return setMail(receiverArray, sender, senderPwd, content, title, compNo);
    }

    /**
     * 메일을 전송한다.
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @return
     */
    private static int setMail(String[] receiver, String sender, String senderPwd, String content, String title, User user) throws Exception
    {
        int result = 0;
        
        Properties properties = System.getProperties();
        properties.put("mail.smtp.host", MwareConfig.getMailSenderServer());
        properties.put("mail.smtp.auth", "true");

        MAIL_ACCOUNT =  sender;
        MAIL_PASSWORD =  senderPwd;
        //패스워드와 아이디를 넘겨서 인증 확인
        Session session = Session.getDefaultInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(MAIL_ACCOUNT, MAIL_PASSWORD);
            }
        });
        
        // 메일을 보낼 Message클래스를 생성한다.
        Message msg = new MimeMessage(session);
        
        // 메일 구성요소 설정
        try 
        {
            int cnt = receiver.length;
            InternetAddress[] receiver_ia = new InternetAddress[cnt];
            for( int i=0 ; i<cnt ; i++ )
            {
                receiver_ia[i] = new InternetAddress(receiver[i]);
            }
            
            msg.setFrom(new InternetAddress(sender));
            msg.setRecipients(Message.RecipientType.TO, receiver_ia);
            msg.setSubject(MimeUtility.encodeText(title,"UTF-8","B"));
            msg.setSentDate(new Date());

            msg.setContent( content, "text/html;charset=utf-8" );
             
        } 
        catch (AddressException e) 
        {
            e.printStackTrace();
        } 
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }   
        
        // 메일을 전송한다.
        try 
        {
            Transport.send(msg);
            result = 1;
        } 
        catch (NoSuchProviderException e1) 
        {
            e1.printStackTrace();
        } 
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }
        
        // 1 : 정상 전송, 이외 오류.
        return result;
    }
    
    /**
     * 메일을 전송한다.(로그아웃 상태)
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @param compNo
     * @return
     */
    private static int setMail(String[] receiver, String sender, String senderPwd, String content, String title, String compNo) throws Exception
    {
        int result = 0;
        
        Properties properties = System.getProperties();
        properties.put("mail.smtp.host", MwareConfig.getMailSenderServer());
        properties.put("mail.smtp.auth", "true");

        MAIL_ACCOUNT = sender;
        MAIL_PASSWORD = senderPwd;
        //패스워드와 아이디를 넘겨서 인증 확인
        Session session = Session.getDefaultInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(MAIL_ACCOUNT, MAIL_PASSWORD);
            }
        });
        
        // 메일을 보낼 Message클래스를 생성한다.
        Message msg = new MimeMessage(session);
        
        // 메일 구성요소 설정
        try 
        {
            int cnt = receiver.length;
            InternetAddress[] receiver_ia = new InternetAddress[cnt];
            for( int i=0 ; i<cnt ; i++ )
            {
                receiver_ia[i] = new InternetAddress(receiver[i]);
            }
            
            msg.setFrom(new InternetAddress(sender));
            msg.setRecipients(Message.RecipientType.TO, receiver_ia);
            msg.setSubject(MimeUtility.encodeText(title,"UTF-8","B"));
            msg.setSentDate(new Date());

            msg.setContent( content, "text/html;charset=utf-8" );
             
        } 
        catch (AddressException e) 
        {
            e.printStackTrace();
        } 
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }   
        
        // 메일을 전송한다.
        try 
        {
            Transport.send(msg);
            result = 1;
        } 
        catch (NoSuchProviderException e1) 
        {
            e1.printStackTrace();
        } 
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }
        
        // 1 : 정상 전송, 이외 오류.
        return result;
    }
    
    /**
     * 메일 본문 내용 제작
     * @author  Administrator
     * @version $Id: MwareMail.java,v 1.3 2015/10/14 00:18:29 wany Exp $
     * @since   1.0
     * 
     * @param receiver
     * @param sender
     * @param content
     * @param title
     * @param compNo
     * @return
     */
    public static String getContents(List resultList)
	{
		QueryBuffer contents = new QueryBuffer();
		
		contents.append("<TABLE width='100%' border='1' cellpadding='0' cellspacing='0'>");
		
		for (int i=0;i<resultList.size(); i++){
			Map map = (Map) resultList.get(i);
			Set key = map.keySet();
			
			contents.append("<TR>");
			
			if(i==0)
			{
				for(Iterator it = key.iterator(); it.hasNext();)
				{
					contents.append("<TH>");
					contents.append((String)it.next());
					contents.append("</TH>");
				}
				contents.append("</TR><TR>");
			}
			
			for(Iterator it = key.iterator(); it.hasNext();)
			{
				String keyName = (String)it.next();
				String valueName = String.valueOf(map.get(keyName));
				
				contents.append("<TD>");
				contents.append(valueName);
				contents.append("</TD>");
			}
			
			contents.append("</TR>");
		}
			
		contents.append("</TABLE>");
		
		return contents.toString();
	}
}
