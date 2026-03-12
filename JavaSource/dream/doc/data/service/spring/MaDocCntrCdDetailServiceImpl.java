package dream.doc.data.service.spring;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import common.bean.MwareConfig;
import common.bean.User;
import common.util.MailUtil;
import common.util.QueryBuffer;
import dream.doc.data.dao.MaDocCntrCdDetailDAO;
import dream.doc.data.dto.MaDocCntrCdCommonDTO;
import dream.doc.data.dto.MaDocCntrCdDetailDTO;
import dream.doc.data.service.MaDocCntrCdDetailService;
import intf.kac.app.dto.IntfAppDTO;
import intf.kac.app.service.IntfAppService;

/**
 * 일반자료실 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maDocCntrCdDetailServiceTarget"
 * @spring.txbn id="maDocCntrCdDetailService"
 * @spring.property name="maDocCntrCdDetailDAO" ref="maDocCntrCdDetailDAO"
 * @spring.property name="intfAppService" ref="intfAppService"
 */
public class MaDocCntrCdDetailServiceImpl implements MaDocCntrCdDetailService
{
    private MaDocCntrCdDetailDAO maDocCntrCdDetailDAO = null;
    
    private IntfAppService intfAppService = null;
    
    public IntfAppService getIntfAppService()
    {
        return intfAppService;
    }

    public void setIntfAppService(IntfAppService intfAppService)
    {
        this.intfAppService = intfAppService;
    }

    public MaDocCntrCdDetailDAO getMaDocCntrCdDetailDAO() 
    {
        return maDocCntrCdDetailDAO;
    }

    public void setMaDocCntrCdDetailDAO(MaDocCntrCdDetailDAO maDocCntrCdDetailDAO) 
    {
        this.maDocCntrCdDetailDAO = maDocCntrCdDetailDAO;
    }

    public MaDocCntrCdDetailDTO findDetail(MaDocCntrCdCommonDTO maDocCntrCdCommonDTO, User loginUser)
    {       
        return maDocCntrCdDetailDAO.findDetail(maDocCntrCdCommonDTO, loginUser);
    }
    
    public int insertDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser) throws Exception
    {        
        return maDocCntrCdDetailDAO.insertDetail(maDocCntrCdDetailDTO, loginUser);
    }
    
    public int updateDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser) throws Exception
    {        
        return maDocCntrCdDetailDAO.updateDetail(maDocCntrCdDetailDTO, loginUser);
    }

    @Override
    public void sendMail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user) throws Exception
    {
        String[] receiveMailArr = new String[0];
        String recUserId = "";
        String sender = "";
        
        receiveMailArr = maDocCntrCdDetailDAO.findMailLocUserList(maDocCntrCdDetailDTO, user);
        sender = maDocCntrCdDetailDAO.findMailSender(maDocCntrCdDetailDTO, user);
        
        for(int i = 0; i<receiveMailArr.length; i++) 
        {
            if(i == 0) recUserId = receiveMailArr[i];
            else recUserId += '^' + receiveMailArr[i];
        }
    
        if(receiveMailArr.length > 0) {
//            String contents = setMailFormatWoReqDetail(maDocCntrCdDetailDAO.selectMaDocCntrCdDetail(maDocCntrCdDetailDTO, user));
            
            intfAppService.sendMail(sender, recUserId, maDocCntrCdDetailDTO.getDescription(), maDocCntrCdDetailDTO.getRemark(), "0");
        }
    }
                    
    public String setMailFormatWoReqDetail(List detailInfo)
    {
        QueryBuffer contents = new QueryBuffer();
        
        contents.append("<html><head></head><table width='100%'><tr><td width='100%'>");
        
        for (int i=0;i<detailInfo.size(); i++) {
            Map map = (Map) detailInfo.get(i);
            Set key = map.keySet();
            
            for(Iterator it = key.iterator(); it.hasNext();)
            {
                String keyName = (String)it.next();
                String valueName = String.valueOf(map.get(keyName));
                
                if("TITLE".equals(keyName)){
                    contents.append("<table width='100%' style='font-family:'맑은 고딕','Malgun Gothic','돋움',Dotum,Arial,Helvetica,sans-serif; font-size:12px; margin:10px auto; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("<caption style='padding:6px 10px; border-collapse:collapse; border:1px solid #ccc; font-size:20px; border:none; color:#000; font-weight:bold;'>");
                    contents.append(valueName);
                    contents.append("</caption>");
                    contents.append("<tbody>");
                } else if("REMARK".equals(keyName)) {
                    contents.append("<tr height='22'>");
                    contents.append("<td colspan='4'  height='22' align='center' style='background-color:#eee; font-weight:bold; padding:6px 10px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("내용");
                    contents.append("</td>");
                    contents.append("</tr>");
                    contents.append("<tr height='200'>");
                    contents.append("<td colspan='4' valign='top'  align='left' style=' padding:6px 10px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                    contents.append("</tr>");
                }
            }
        }
        contents.append("<tbody>");
        contents.append("</TABLE>");
        contents.append("</td></tr>");
        contents.append("</TABLE>");
        contents.append("</html>");
        
        return contents.toString();
    }
}
