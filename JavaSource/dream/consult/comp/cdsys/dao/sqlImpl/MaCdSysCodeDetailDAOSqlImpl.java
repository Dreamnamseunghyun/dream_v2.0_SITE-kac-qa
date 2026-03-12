package dream.consult.comp.cdsys.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.consult.comp.cdsys.dao.MaCdSysCodeDetailDAO;
import dream.consult.comp.cdsys.dto.MaCdSysCodeDetailDTO;
import dream.consult.comp.cdsys.dto.MaCdSysCommonDTO;

/**
 * 시스템코드-분류 dao
 * @author  kim21017
 * @version $Id: MaCdSysCodeDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maCdSysCodeDetailDAOTarget"
 * @spring.txbn id="maCdSysCodeDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCdSysCodeDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaCdSysCodeDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaCdSysCodeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param cdSysMId
     * @param cdSysDId
     * @return
     */
    public MaCdSysCodeDetailDTO findDetail(String cdSysMId, String cdSysDId, String lang)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT												");
        query.append("       x.CDSYSD_NO		code,						");
        query.append("       (select aa.key_name                            ");
        query.append("         from talang aa                               ");
        query.append("         where  lang = '"+lang+"'                     ");
        query.append("             and x.key_type = aa.key_type             ");
        query.append("             and x.key_no = aa.key_no) as codeDesc,   ");
        
        //query.append("       x.description		codeDesc,					");
        query.append("       x.ord_no			ordNo,						");
        query.append("       x.remark			remark,						");
        query.append("       x.is_use			isUse,						");
        query.append("       x.param1			param1,						");
        query.append("       x.param2			param2,						");
        query.append("       x.key_no			keyNo,		                ");
        query.append("       x.key_type			keyType,	                ");
        query.append("       x.cdsysd_id		cdSysDId					");
        query.append("FROM   TACDSYSD x										");
        query.append("WHERE  x.cdsysm_id 		= '"+cdSysMId+"'			");
        query.append("  AND  x.cdsysd_id 		= '"+cdSysDId+"'			");
    
        MaCdSysCodeDetailDTO maCdSysCodeDetailDTO = 
        		(MaCdSysCodeDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaCdSysCodeDetailDTO()));
        
        return maCdSysCodeDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaCdSysCodeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCdSysCodeDetailDTO
     * @param maCdSysCommonDTO
     * @return
     */
    public int updateDetail(MaCdSysCodeDetailDTO maCdSysCodeDetailDTO, MaCdSysCommonDTO maCdSysCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TACDSYSD SET	");
    	query.append("	description		= ?,");
    	query.append("	remark			= ?,");
    	query.append("	ord_no			= ?,");
    	query.append("	is_use			= ?,");
    	query.append("	param1			= ?,");
    	query.append("	param2			= ?,");
    	query.append("	key_no			= ?,");
    	query.append("	key_type		= ?,");
    	query.append("	CDSYSD_NO		= ? ");
    	query.append("WHERE cdsysm_id 	= ?	");
    	query.append("  AND cdsysd_id	= ? ");
    	
    	Object[] objects = new Object[] {
    			maCdSysCodeDetailDTO.getCodeDesc(),
    			maCdSysCodeDetailDTO.getRemark(),
    			maCdSysCodeDetailDTO.getOrdNo(),
    			maCdSysCodeDetailDTO.getIsUse(),
    			maCdSysCodeDetailDTO.getParam1(),
    			maCdSysCodeDetailDTO.getParam2(),
    			maCdSysCodeDetailDTO.getKeyNo(),
    			maCdSysCodeDetailDTO.getKeyType(),
    			maCdSysCodeDetailDTO.getCode(),
    			maCdSysCommonDTO.getCdSysMId(),
    			maCdSysCodeDetailDTO.getCdSysDId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaCdSysCodeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCdSysCodeDetailDTO
     * @param maCdSysCommonDTO
     * @return
     */
    public int insertDetail(MaCdSysCodeDetailDTO maCdSysCodeDetailDTO, MaCdSysCommonDTO maCdSysCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TACDSYSD (					");
    	query.append("	cdsysm_id,		cdsysd_id,		CDSYSD_NO,	");
    	query.append("	description,	ord_no,			is_use,	");
    	query.append("	remark,			param1,			param2,	");
    	query.append("	key_no,			key_type            	");
    	query.append("	)	VALUES				(				");
    	query.append("	?,				?,				?,		");
    	query.append("	?,				?,				?,		");
    	query.append("	?,				?,				?,		");
    	query.append("	?,				?		                ");
    	query.append("	)										");
    	
    	Object[] objects = new Object[] {
    			maCdSysCommonDTO.getCdSysMId(),
    			maCdSysCodeDetailDTO.getCdSysDId(),
    			maCdSysCodeDetailDTO.getCode(),
    			maCdSysCodeDetailDTO.getCodeDesc(),
    			maCdSysCodeDetailDTO.getOrdNo(),
    			maCdSysCodeDetailDTO.getIsUse(),
    			maCdSysCodeDetailDTO.getRemark(),
    			maCdSysCodeDetailDTO.getParam1(),
    			maCdSysCodeDetailDTO.getParam2(),
    			maCdSysCodeDetailDTO.getKeyNo(),
    			maCdSysCodeDetailDTO.getKeyType()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QuerySqlBuffer();

    	query.append("UPDATE TACDSYSD SET										");
    	query.append("list_type = (												");
    	query.append("			SELECT list_type								");
    	query.append("			  FROM TACDSYSM									");
    	query.append("			 WHERE cdsysm_id = x.cdsysm_id)					");
    	query.append("FROM TACDSYSD x											");
    	query.append("WHERE x.cdsysm_id = "+maCdSysCommonDTO.getCdSysMId()+"	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}