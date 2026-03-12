package dream.mgr.lang.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.mgr.lang.dao.MaResDetailDAO;
import dream.mgr.lang.dto.MaResDetailDTO;

/**
 * 언어 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maResDetailDAOTarget"
 * @spring.txbn id="maResDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaResDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaResDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param keyTypeNo
     * @param langId
     * @return
     */
    public MaResDetailDTO findDetail(User user, String keyTypeNo, String langId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT															");
        query.append("	x.key_type										keyTypeId		");
        query.append("	,SFACODE_TO_DESC(x.key_type, 'KEY_TYPE','SYS','','"+user.getLangId()+"') keyTypeDesc		");
        query.append("	,x.key_no										keyNo			");
        query.append("	,x.key_type||x.key_no							keyTypeNo		");
        query.append("  ,'"+langId+"'                                   langId			");
        query.append("  ,SFACODE_TO_DESC('"+langId+"','LANG','SYS','','"+user.getLangId()+"')    langDesc		");
        query.append("	,(SELECT key_name 												");
        query.append("	   FROM TALANG													");
        query.append("	  WHERE key_type = x.key_type									");
        query.append("	    AND key_no	 = x.key_no										");
        query.getStringEqualQuery("lang", langId);
        query.append("	 ) keyName														");
        query.append("	 ,(SELECT key_name 												");
        query.append("	   FROM TALANG													");
        query.append("	  WHERE key_type = x.key_type									");
        query.append("	    AND key_no	 = x.key_no										");
        query.getStringEqualQuery("lang", "en");
        query.append("	 ) keyNameEn													");
        query.append("	 ,(SELECT key_name 												");
        query.append("	   FROM TALANG													");
        query.append("	  WHERE key_type = x.key_type									");
        query.append("	    AND key_no	 = x.key_no										");
        query.getStringEqualQuery("lang", "ko");
        query.append("	 ) keyNameKo													");
        query.append("FROM   TALANG x													");
        query.append("WHERE 1=1															");
        query.getStringEqualQuery("x.key_type||x.key_no", keyTypeNo);
        query.append("GROUP BY x.key_type,x.key_no										");
    
        MaResDetailDTO maResDetailDTO = 
        		(MaResDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaResDetailDTO()));
        
        return maResDetailDTO;
    }

    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maResDetailDTO
     * @return
     */
    public int updateDetail(MaResDetailDTO maResDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	Object[] objects = null;
    	int rtnValue  = 0;
    	String langId = maResDetailDTO.getLangId();
    	
    	query.append("MERGE INTO TALANG a													");
    	query.append("USING ( SELECT ? keyType,												");
    	query.append("				 ? keyNo,												");
    	query.append("				 '"+langId+"' lang,										");
    	query.append("				 ? keyName												");
    	query.append("			 FROM DUAL) b												");
    	query.append("ON (  a.key_type = b.keyType											");
    	query.append("	AND a.key_no = b.keyNo												");
    	query.append("	AND a.lang = b.lang		)											");
    	query.append("WHEN MATCHED THEN														");
    	query.append("	UPDATE SET a.key_name = b.keyName									");
    	query.append("WHEN NOT MATCHED THEN													");
    	query.append("INSERT (a.lang_id, a.lang, a.key_type, a.key_no, a.key_name)			");
    	query.append("VALUES (SQALANG_ID.NEXTVAL, b.lang, b.keyType, b.keyNo, b.keyName)	");
    	
    	
    	objects = new Object[] {
    			maResDetailDTO.getKeyTypeId(),
    			maResDetailDTO.getKeyNo(),
    			maResDetailDTO.getKeyName()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}