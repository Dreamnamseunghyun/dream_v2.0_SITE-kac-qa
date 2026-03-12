package dream.consult.comp.cdsys.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.consult.comp.cdsys.dao.MaCdSysDetailDAO;
import dream.consult.comp.cdsys.dto.MaCdSysDetailDTO;

/**
 * 시스템코드 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaCdSysDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maCdSysDetailDAOTarget"
 * @spring.txbn id="maCdSysDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCdSysDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaCdSysDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaCdSysDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param cdSysMId
     * @return
     */
    public MaCdSysDetailDTO findDetail(String cdSysMId, String lang)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT									");
        query.append("       x.list_type		listType,		");
        query.append("       (select aa.key_name                ");
        query.append("         from talang aa                   ");
        query.append("         where  lang = '"+lang+"'         ");
        query.append("             and x.key_type = aa.key_type ");
        query.append("             and x.key_no = aa.key_no) as listTypeDesc,   ");
        //query.append("       x.description		listTypeDesc,	");
        query.append("       x.remark			remark,			");
        query.append("       x.is_use			isUse,			");
        query.append("       x.list_categ		listCateg,		");
        query.append("       x.key_no			keyNo,		        ");
        query.append("       x.key_type			keyType,	        ");
        query.append("       x.cdsysm_id		cdSysMId		");
        query.append("FROM   TACDSYSM x							");
        query.append("WHERE  x.cdsysm_id = '"+cdSysMId+"'		");
    
        MaCdSysDetailDTO maCdSysDetailDTO = 
        		(MaCdSysDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaCdSysDetailDTO()));
        
        return maCdSysDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaCdSysDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCdSysDetailDTO
     * @return
     */
    public int insertDetail(MaCdSysDetailDTO maCdSysDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TACDSYSM								");
    	query.append("	(cdsysm_id,		list_type,		description,	");
    	query.append("	 remark,		is_use,							");
    	query.append("	 key_no,		key_type,						");
    	query.append("	 list_categ         							");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,								");
    	query.append("	 ?,				?,								");
    	query.append("	 ?               								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			maCdSysDetailDTO.getCdSysMId(),
    			maCdSysDetailDTO.getListType(),
    			maCdSysDetailDTO.getListTypeDesc(),
    			maCdSysDetailDTO.getRemark(),
    			maCdSysDetailDTO.getIsUse(),
    			maCdSysDetailDTO.getKeyNo(),
    			maCdSysDetailDTO.getKeyType(),
    			maCdSysDetailDTO.getListCateg()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaCdSysDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCdSysDetailDTO
     * @return
     */
    public int updateDetail(MaCdSysDetailDTO maCdSysDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TACDSYSM SET		");
    	query.append("	list_type		= ?,	");
    	query.append("	description		= ?,	");
    	query.append("	remark			= ?,	");
    	query.append("	key_no			= ?,	");
    	query.append("	key_type		= ?,	");
    	query.append("	list_categ		= ?,	");
    	query.append("	is_use			= ?		");
    	query.append("WHERE cdsysm_id 	= ?		");
    	
    	Object[] objects = new Object[] {
    			maCdSysDetailDTO.getListType(),
    			maCdSysDetailDTO.getListTypeDesc(),
    			maCdSysDetailDTO.getRemark(),
    			maCdSysDetailDTO.getKeyNo(),
    			maCdSysDetailDTO.getKeyType(),
    			maCdSysDetailDTO.getListCateg(),
    			maCdSysDetailDTO.getIsUse(),
    			maCdSysDetailDTO.getCdSysMId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}