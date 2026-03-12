package common.util;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.util.MessageResources;

import common.bean.ServletContextProvider;
import common.config.service.ResourceService;

/**
 * Message Util
 * @author  javaworker
 * @version $Id: MessageUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
 * @since   1.0
 *
 */
public class MessageUtil
{
    /**
     * 셋팅된 내용은 commonInclude.jsp 파일에서 
     * alert로 내용을 출력하게 된다.
     * @author  javaworker
     * @version $Id: MessageUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param message
     * @throws Exception
     */
    static public void setMessage(HttpServletRequest request, String message) throws Exception
    {
        request.setAttribute("MESSAGE", message);        
    }
    
    /**
     * TALANG에서 key_name 반환
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param locale
     * @param keyType
     * @param keyNo
     * @return
     */
    public static String getMessage(Locale locale, String keyType, String keyNo)
    {
        String msg = "";
        
        if(CommonUtil.isNullCheck(locale)) locale = new Locale("ko");
        
        if(locale!=null && !"".equals(keyType) && !"".equals(keyNo)) {
            
            if(ServletContextProvider.getServletContext().getAttribute(org.apache.struts.Globals.MESSAGES_KEY) == null)
            {
                ResourceService resourceService = (ResourceService)CommonUtil.getBean("resourceService");
                msg = resourceService.getMessage(locale.getLanguage(), locale.getLanguage()+"."+keyType+"."+keyNo);
            }
            else
            {                
                MessageResources messages = (MessageResources) ServletContextProvider.getServletContext().getAttribute(org.apache.struts.Globals.MESSAGES_KEY);
                msg = messages.getMessage(locale, keyType+"."+keyNo);
            }
        }
        return msg;
    }
    
    public static String makeMessage(Locale locale, String mainKeyType, String mainKeyNo, String keyType, String keyNo)
    {
    	String rtnMsg = "";
    	
    	if (!CommonUtil.isNullCheck(keyType) && !CommonUtil.isNullCheck(keyNo))
    	{
    		rtnMsg = MessageUtil.makeMessage(locale, mainKeyType, mainKeyNo, new String[] {keyType}, new String[] {keyNo});
    	}
    	
    	return rtnMsg;
    }
    
    /**
     * (LABEL1, LABEL2, LABEL3)
     * MESSAGE
     * 위 모양으로 만들어서 return
     * @author  js.lee
     * @version $Id: $
     * @since   1.0
     * @return
     */
    public static String makeMessage(Locale locale, String mainKeyType, String mainKeyNo, String... keys)
    {
        String rtnMsg = "";
        
        if (keys.length == 0 || keys.length % 2 != 0) {
            return getMessage(locale, mainKeyType, mainKeyNo);
        }
        
        if (keys.length >= 2) {
            String[] keyType = new String[keys.length/2];
            String[] keyNo = new String[keys.length/2];
            int i = 0;
            for (int j = 0; j < keys.length; j=j+2) {
                keyType[i] = keys[j];
                keyNo[i] = keys[j+1];
                i++;
            }
            rtnMsg = MessageUtil.makeMessage(locale, mainKeyType, mainKeyNo, keyType, keyNo);
        }
        
        return rtnMsg;
    }
    
    /**
     * (LABEL1, LABEL2, LABEL3)
     * MESSAGE
     * 위 모양으로 만들어서 return
     * @author  js.lee
     * @version $Id: $
     * @since   1.0
     * @return
     */
    public static String makeMessage(Locale locale, String mainKeyType, String mainKeyNo, String[] keyType, String[] keyNo)
    {
        StringBuffer msgBuffer = new StringBuffer();
        
        if (null != keyType && null != keyNo && keyType.length > 0 && keyType.length == keyNo.length)
        {
        	msgBuffer.append("(");
        	for (int i = 0; i < keyType.length; i++)
        	{
        		if (i != 0)
        			msgBuffer.append(",");
                msgBuffer.append(MessageUtil.getMessage(locale, keyType[i], keyNo[i]));
			}
			
        	msgBuffer.append(") ");
        	
        	msgBuffer.append(System.getProperty("line.separator")); 
		}
        
        msgBuffer.append(MessageUtil.getMessage(locale, mainKeyType, mainKeyNo));
        
        return msgBuffer.toString();
    }
}
