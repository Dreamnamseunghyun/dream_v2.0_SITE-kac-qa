package intf.kac.app.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;
import intf.kac.app.dto.IntfAppDTO;

/**
 * 관리검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface IntfAppDAO extends BaseJdbcDaoSupportIntf
{

    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertDetail(IntfAppDTO intfAppDTO);
  
    public int updateDetail(IntfAppDTO intfAppDTO);
    
    public int updateMailRslt(IntfAppDTO intfAppDTO);
    
    
    public int woDayRptUpdate(IntfAppDTO intfAppDTO);

    /**
     * @author  user
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param serialNum
     * @param status
     * @return
     */
    public int insertAppRslt(String serialNum, String status, String jobId);
    
    public int updateWrkDayRpt(String serialNum, String status, String jobId);
    
    public int insertTxMail(IntfAppDTO intfAppDTO);
    
    public List findAppInfo(String serialNum);
    
    public List findWrkdayrptId(String docId);
}