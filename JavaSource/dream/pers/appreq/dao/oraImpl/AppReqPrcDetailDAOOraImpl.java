package dream.pers.appreq.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dao.AppReqPrcDetailDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;

/**
 * 결제요청내역 상세 dao
 * 
 * @author kim21017
 * @version $Id: AppReqPrcDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="appReqPrcDetailDAOTarget"
 * @spring.txbn id="appReqPrcDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AppReqPrcDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AppReqPrcDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AppReqPrcDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return
     */
    public AppReqPrcDetailDTO findDetail(AppReqPrcCommonDTO appReqPrcCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                													");
        query.append("        x.title               															");
        query.append("        ,x.appr_status 												AS apprStatus     	");
        query.append("        ,SFACODE_TO_DESC(x.appr_status, 'APPR_STATUS', 'SYS', ?, ?) 	AS apprStatusDesc	");
        query.append("        ,x.appr_type 													AS apprType      	");
        query.append("        ,SFACODE_TO_DESC(x.appr_type, 'APPR_TYPE', 'SYS', ?, ?) 		AS apprTypeDesc		");
        query.append("        ,x.req_date 													AS apprReqDate 		");
        query.append("        ,REMARK                        													");
        query.append("        ,x.apprlist_id   												AS apprlistId		");
        query.append("  FROM TAAPPRLIST x                      													");
        query.append(" WHERE 1 = 1 	                        													");
        query.append("   AND apprlist_id	= ?																	");
        
        Object[] objects = new Object[] {
        		user.getCompNo()
    			,user.getLangId()
    			,user.getCompNo()
    			,user.getLangId()
    			,appReqPrcCommonDTO.getApprlistId()
    	};

        AppReqPrcDetailDTO appReqPrcDetailDTO = 
        		(AppReqPrcDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new AppReqPrcDetailDTO()));
        
        return appReqPrcDetailDTO;
    }
    
}