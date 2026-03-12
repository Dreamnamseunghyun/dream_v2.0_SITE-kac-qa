package dream.pers.appreq.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.pers.appreq.dao.AppReqPrcLineListDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;

/**
 * 결재요청목록 결재선 목록 dao
 * @author  kim21017
 * @version $Id: AppReqPrcLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="appReqPrcLineListDAOTarget"
 * @spring.txbn id="appReqPrcLineListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AppReqPrcLineListDAOOraImpl extends BaseJdbcDaoSupportOra implements AppReqPrcLineListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AppReqPrcLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @param appReqPrcLineListDTO
     * @return List
     */
    public List findList(AppReqPrcCommonDTO appReqPrcCommonDTO, AppReqPrcLineListDTO appReqPrcLineListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT            															");
        query.append("        '' 									seqNo     						");
        query.append("       ,'' 									isDelCheck        				");
        query.append("       ,x.appr_seq 							apprSeq       					");
        query.append("       ,y.emp_name 							apprByName        				");
        query.append("       ,y.grade								position	                    ");
        query.append("       ,(SELECT description                        							");
        query.append("         FROM   TADEPT                     									");
        query.append("         WHERE  dept_id = y.dept_id) 			deptDesc             			");
        query.append("  	 ,SFACODE_TO_DESC(x.apprusr_action, 'APPRUSR_ACTION', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') 	AS apprStatusDesc ");
        query.append("       ,x.appr_date || ' '  || substr(x.appr_time,0,2) ||':'|| substr(x.appr_time,3,2) ||':'|| substr(x.appr_time,5,2)  		apprDateTime       				");
        query.append("       ,x.remark 								appRemark       				");
        query.append("FROM  TAAPPRUSR x             												");
        query.append("	LEFT OUTER JOIN TAEMP y ON x.comp_no = y.comp_no AND x.appr_by = y.emp_id	");
        query.append("WHERE 1=1      																");
        query.append("AND   x.apprlist_id = '"+appReqPrcCommonDTO.getApprlistId()+"'				");
        query.append("ORDER BY x.appr_seq															");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}