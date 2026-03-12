package dream.mgr.audtrail.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.mgr.audtrail.dao.MgrAudTrailDetailDAO;
import dream.mgr.audtrail.dto.MgrAudTrailCommonDTO;
import dream.mgr.audtrail.dto.MgrAudTrailDetailDTO;

/**
 * 상세 dao
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="mgrAudTrailDetailDAOTarget"
 * @spring.txbn id="mgrAudTrailDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrAudTrailDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrAudTrailDetailDAO
{
    public MgrAudTrailDetailDTO findDetail(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT                                  		");
    	query.append("      x.datachangelog_id	TRACELOGID    		");
    	query.append("    , x.update_time       UPDTIME        		");
    	query.append("    , (SELECT a.emp_name FROM TAEMP a WHERE a.comp_no = x.comp_no AND a.emp_no = x.emp_no) UPDBYDESC	");
    	query.append("    , SFACODE_TO_DESC(x.proc_sub_type, 'PROC_SUB_TYPE', 'SYS', '', ?)     DATACUDTYPEDESC        		");
    	query.append("    , x.change_reason     changeReason   		");
    	query.append("FROM TADATACHANGELOG x                   		");
    	query.append("WHERE 1=1										");
    	query.append("AND x.comp_no 	= ? 						");
    	query.append("AND x.datachangelog_id = ? 					");

    	Object[] objects = new Object[] {
    			user.getLangId()
    			, user.getCompNo()
    			, mgrAudTrailCommonDTO.getTracelogId()
    	};
    	
    	MgrAudTrailDetailDTO mgrAudTrailDetailDTO = 
        		(MgrAudTrailDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MgrAudTrailDetailDTO()));
        
        return mgrAudTrailDetailDTO;
    }
}