package dream.consult.program.page.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.consult.program.page.dao.MaPgMngFieldDetailDAO;
import dream.consult.program.page.dto.MaPgMngCommonDTO;
import dream.consult.program.page.dto.MaPgMngFieldDetailDTO;

/**
 * 화면별 필드 상세 dao
 * @author  kim21017
 * @version $Id: MaPgMngFieldDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPgMngFieldDetailDAOTarget"
 * @spring.txbn id="maPgMngFieldDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPgMngFieldDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPgMngFieldDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaPgMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pageId
     * @param pgFieldId
     * @return
     */
    public MaPgMngFieldDetailDTO findDetail(MaPgMngFieldDetailDTO maPgMngFieldDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT														");
        query.append("       x.page_id			pageId,								");
        query.append("       x.pgfield_id		pgFieldId,							");
        query.append("       x.field_id			fieldId,							");
        query.append("       (SELECT key_name										");
        query.append("        FROM TALANG											");
        query.append("        WHERE key_no = x.key_no								");
        query.append("          AND key_type = x.key_type							");
        query.append("          AND lang = '"+maPgMngFieldDetailDTO.getUserLang()+"'");
        query.append("        ) keyName,											");
        query.append("       x.key_type		keyType,								");
        query.append("       x.key_no		keyNo,									");
        query.append("       x.hidden_yn	hiddenYn,								");
        query.append("       x.ord_no		ordNo,		     						");
        query.append("       x.display_yn   displayYn,								");
        query.append("       x.readonly_yn  readonlyYn,                             ");
        query.append("       x.check_yn   checkYn,	     							");
        query.append("       dbo.SFACODE_TO_DESC(x.field_option,'FIELD_OPTION','SYS','','"+maPgMngFieldDetailDTO.getUserLang()+"') fieldOptionDesc,		");
        query.append("       x.field_option fieldOption,               				");
        query.append("       x.description  fieldDesc								");
        query.append("FROM   TAPGFIELD x											");
        query.append("WHERE  1 = 1   												");
        query.getAndQuery("x.page_id", maPgMngFieldDetailDTO.getPageId());
        query.getAndQuery("x.pgfield_id", maPgMngFieldDetailDTO.getPgFieldId());
        
        MaPgMngFieldDetailDTO resultDTO = 
        		(MaPgMngFieldDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPgMngFieldDetailDTO()));
        
        return resultDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaPgMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngFieldDetailDTO
     * @param maPgMngCommonDTO
     * @return
     */
    public int updateDetail(MaPgMngFieldDetailDTO maPgMngFieldDetailDTO, MaPgMngCommonDTO maPgMngCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPGFIELD SET	");
    	query.append("	field_id	 = ?,	");
    	query.append("	hidden_yn	 = ?,	");
    	query.append("	ord_no		 = ?,	");
    	query.append("	display_yn	 = ?,	");
    	query.append("  readonly_yn  = ?,   ");
    	query.append("	check_yn	 = ?,	");
    	query.append("  description  = ?,   ");
    	query.append("  key_no       = ?,   ");
    	query.append("  field_option = ?,   ");
    	query.append("  key_type     = ?	");
    	query.append("WHERE pgfield_id = ?	");
    	query.append("  AND page_id  = ?	");
    	
    	Object[] objects = new Object[] {
    			maPgMngFieldDetailDTO.getFieldId(),
    			maPgMngFieldDetailDTO.getHiddenYn(),
    			maPgMngFieldDetailDTO.getOrdNo(),
    			maPgMngFieldDetailDTO.getDisplayYn(),
    			maPgMngFieldDetailDTO.getReadonlyYn(),
    			maPgMngFieldDetailDTO.getCheckYn(),
    			maPgMngFieldDetailDTO.getFieldDesc(),
    			maPgMngFieldDetailDTO.getKeyNo(),
    			maPgMngFieldDetailDTO.getFieldOption(),
    			maPgMngFieldDetailDTO.getKeyType(),
    			maPgMngFieldDetailDTO.getPgFieldId(),
    			maPgMngCommonDTO.getPageId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaPgMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngFieldDetailDTO
     * @param maPgMngCommonDTO
     * @return
     */
    public int insertDetail(MaPgMngFieldDetailDTO maPgMngFieldDetailDTO, MaPgMngCommonDTO maPgMngCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPGFIELD					");
    	query.append("	(page_id,		pgfield_id,			");
    	query.append("	 field_id,		hidden_yn,			");
    	query.append("	 ord_no,   		display_yn,			");
    	query.append("	 description,   key_no,		    	");
    	query.append("	 key_type,      check_yn,    		");
    	query.append("	 field_option,  readonly_yn    		");
    	query.append("	)	VALUES							");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("   ?,             ?,                  ");
    	query.append("	 ?,             ?,  				");
    	query.append("	 ?,             ?  					");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maPgMngCommonDTO.getPageId(),
    			maPgMngFieldDetailDTO.getPgFieldId(),
    			maPgMngFieldDetailDTO.getFieldId(),
    			maPgMngFieldDetailDTO.getHiddenYn(),
    			maPgMngFieldDetailDTO.getOrdNo(),
    			maPgMngFieldDetailDTO.getDisplayYn(),
    			maPgMngFieldDetailDTO.getFieldDesc(),
    			maPgMngFieldDetailDTO.getKeyNo(),
    			maPgMngFieldDetailDTO.getKeyType(),
    			maPgMngFieldDetailDTO.getCheckYn(),
    			maPgMngFieldDetailDTO.getFieldOption(),
    			maPgMngFieldDetailDTO.getReadonlyYn()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
}