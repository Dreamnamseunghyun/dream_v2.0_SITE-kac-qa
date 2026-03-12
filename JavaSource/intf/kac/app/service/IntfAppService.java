package intf.kac.app.service;

import common.bean.User;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;
import intf.kac.app.dto.IntfAppDTO;

/**
 * 관리검사 - 상세 service
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface IntfAppService
{    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(IntfAppDTO intfAppDTO) throws Exception;
    
    public String[] xmlMake(IntfAppDTO intfAppDTO, User user) throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int insertAppRslt(String serialNum,String status, String jobId) throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int updateWrkDayRpt(String serialNum,String status, String jobId) throws Exception;
    
    public String[] mailReq(IntfAppDTO intfAppDTO, User user) throws Exception;

    /**
     * @author  user
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @throws Exception 
     * @since   1.0
     * 
     */
    public void sendMail(String sender, String recUser, String title, String contents, String type) throws Exception;
    public String requestMailIntf(IntfAppDTO intfAppDTO) throws Exception;

}
