package dream.doc.data.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.doc.data.dao.MaDocDataSendMailLocDetailDAO;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 상세 daoImpl(ORACLE)
 * 
 * @author  nhkim8548
 * @version $Id: MaDocDataSendMailLocDetailDAOOraImpl.java, v1.0 2018/09/29 14:56:27 nhkim8548 Exp $
 * @since   1.0
 * 
 * @spring.bean id="maDocDataSendMailLocDetailDAOTarget"
 * @spring.txbn id="maDocDataSendMailLocDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocDataSendMailLocDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDocDataSendMailLocDetailDAO
{
    /**
     * 메일발송현장 상세 find
     * @author  nhkim8548
     * @version $Id: MaDocDataSendMailLocDetailDAOOraImpl.java, v1.0 2018/09/29 14:56:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocDetailDTO
     * @param user
     * @return maDocDataSendMailLocDetailDTO
     */
    public MaDocDataSendMailLocDetailDTO findDetail(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT                                                     ");
        query.append("        x.doccntrmail_id                   AS DOCCNTRMAILID ");
        query.append("      , x.doccntr_id                       AS DOCCNTRID     ");
        query.append("      , x.eqloc_id                         AS EQLOCID       ");
        query.append("      , ( SELECT                                            ");
        query.append("                 a.full_desc                                ");
        query.append("            FROM TAEQLOC a                                  ");
        query.append("           WHERE a.comp_no = x.comp_no                      ");
        query.append("             AND a.eqloc_id = x.eqloc_id ) AS EQLOCDESC     ");
        query.append("   FROM TADOCCNTRMAIL  x                                    ");
        query.append("  WHERE 1 = 1	                                              ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.doccntrmail_id", maDocDataSendMailLocListDTO.getDocCntrMailId());
    
        MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO = 
        		(MaDocDataSendMailLocDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaDocDataSendMailLocDetailDTO()));
        
        return maDocDataSendMailLocDetailDTO;
    }
    
    /**
     * 메일발송현장 상세 insert
     * @author  nhkim8548
     * @version $Id: MaDocDataSendMailLocDetailDAOOraImpl.java, v1.0 2018/09/29 14:56:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocDetailDTO
     * @param user
     * @return
     */
    public int insertDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append(" INSERT INTO TADOCCNTRMAIL (                       ");
    	query.append("     comp_no ,doccntrmail_id ,doccntr_id ,eqloc_id ");
    	query.append(" )VALUES(							                 ");
    	query.append("	   ?	   ,?		       ,?          ,?        ");
    	query.append(" )												 ");
    	
    	Object[] objects = new Object[] {
    			 user.getCompNo()
    		   , maDocDataSendMailLocDetailDTO.getDocCntrMailId()
    		   , maDocDataSendMailLocDetailDTO.getDocCntrId()
    		   , maDocDataSendMailLocDetailDTO.getEqLocId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 메일발송현장 상세 update
     * @author  nhkim8548
     * @version $Id: MaDocDataSendMailLocDetailDAOOraImpl.java, v1.0 2018/09/29 14:56:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocDetailDTO
     * @param user
     * @return
     */
    public int updateDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append(" UPDATE TADOCCNTRMAIL SET     ");
    	query.append("  	  eqloc_id       = ?    ");
    	query.append(" WHERE  comp_no        = ?    ");
    	query.append("   AND  doccntrmail_id = ?    ");
    	
    	Object[] objects = new Object[] {
    	         maDocDataSendMailLocDetailDTO.getEqLocId()
    	       , user.getCompNo()
    	       , maDocDataSendMailLocDetailDTO.getDocCntrMailId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
}