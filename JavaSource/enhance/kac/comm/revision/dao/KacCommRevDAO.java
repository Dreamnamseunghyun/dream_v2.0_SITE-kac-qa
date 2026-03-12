package enhance.kac.comm.revision.dao;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.comm.revision.dto.CommRevCommonDTO;



/**
 * 제정 및 Copy Freq - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacCommRevDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface KacCommRevDAO extends BaseJdbcDaoSupportIntf
{
   //제정 FREQ
    public int insertFreq(CommRevCommonDTO commRevCommonDTO) throws Exception;
    //개정시 copy파일 
    public int insertCopyEqFreq(String newId, String oldId, User user) throws Exception;
    
    //제정 장애물
    public int insertBlock(CommRevCommonDTO commRevCommonDTO) throws Exception;
    //개정시 copy 파일 block 
    public int insertCopyEqBlock(String newId, String oldId, User user) throws Exception;
    
}