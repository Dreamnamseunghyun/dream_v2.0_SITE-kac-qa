package dream.mgr.mail.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.mgr.mail.dao.MaMailDetailDAO;
import dream.mgr.mail.dto.MaMailCommonDTO;
import dream.mgr.mail.dto.MaMailDetailDTO;

/**
 * 메일수신자설정 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaMailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maMailDetailDAOTarget"
 * @spring.txbn id="maMailDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMailDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMailDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaMailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailCommonDTO
     * @return
     */
    public MaMailDetailDTO findDetail(MaMailCommonDTO maMailCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = maMailCommonDTO.getUserLang();
        
        query.append("SELECT									");
        query.append("       x.mail_list_id AS mailListId,		");
        query.append("       x.mail_list_no AS mailListNo,		");
        query.append("       x.description  AS mailDesc,    	");
        query.append("       x.remark		AS remark,			");
        query.append("       x.cycle		AS cycle,			");
        query.append("       x.time_type	AS timeType,		");
        query.append("		 dbo.SFACODE_TO_DESC(x.time_type,'TIME_TYPE','SYS','','"+lang+"') AS timeTypeDesc,			");
        query.append("       x.method_type	AS methodType,		");
        query.append("		 dbo.SFACODE_TO_DESC(x.method_type,'METHOD_TYPE','SYS','','"+lang+"') AS methodTypeDesc,	");
        query.append("       x.is_use		AS isActive,		");
        query.append("       x.script		AS script			");
        query.append("FROM   TAMAILLIST x						");
        query.append("WHERE  1=1								");
        query.append("  AND  x.mail_list_id = '"+maMailCommonDTO.getMailListId()+"'		");
    
        MaMailDetailDTO maMailDetailDTO = 
        		(MaMailDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMailDetailDTO()));
        
        return maMailDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaMailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailDetailDTO
     * @return
     */
    public int insertDetail(MaMailDetailDTO maMailDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAMAILLIST							");
    	query.append("	(comp_no,		mail_list_id,	mail_list_no,	");
    	query.append("	 description,	remark,			cycle,			");
    	query.append("	 time_type,		method_type,	is_use,			");
    	query.append("	 script											");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?												");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			maMailDetailDTO.getCompNo(),
    			maMailDetailDTO.getMailListId(),
    			maMailDetailDTO.getMailListNo(),
    			maMailDetailDTO.getMailDesc(),
    			maMailDetailDTO.getRemark(),
    			maMailDetailDTO.getCycle(),
    			maMailDetailDTO.getTimeType(),
    			maMailDetailDTO.getMethodType(),
    			maMailDetailDTO.getIsActive(),
    			maMailDetailDTO.getScript()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaMailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailDetailDTO
     * @return
     */
    public int updateDetail(MaMailDetailDTO maMailDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAMAILLIST SET			");
    	query.append("	mail_list_no		= ?,	");
    	query.append("	description			= ?,	");
    	query.append("	remark				= ?,	");
    	query.append("	cycle				= ?,	");
    	query.append("	time_type			= ?,	");
    	query.append("	method_type			= ?,	");
    	query.append("	is_use				= ?,	");
    	query.append("	script				= ?		");
    	query.append("WHERE mail_list_id	= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			maMailDetailDTO.getMailListNo(),
    			maMailDetailDTO.getMailDesc(),
    			maMailDetailDTO.getRemark(),
    			maMailDetailDTO.getCycle(),
    			maMailDetailDTO.getTimeType(),
    			maMailDetailDTO.getMethodType(),
    			maMailDetailDTO.getIsActive(),
    			maMailDetailDTO.getScript(),
    			maMailDetailDTO.getMailListId(),
    			maMailDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public List sendMessageQuery(String strQuery)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append(strQuery);
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * mail list
     * @author hankyul
     * @version $Id: MaMailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailCommonDTO
     * @return
     */
    public String[] findMailList(String mailListId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT									");
        query.append("       x.e_mail  		AS eMail    		");
        query.append("FROM   TAMAILUSR x						");
        query.append("WHERE  1=1								");
        query.append("  AND  x.mail_list_id = '"+mailListId+"'	");
    
        return QuerySqlBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
}