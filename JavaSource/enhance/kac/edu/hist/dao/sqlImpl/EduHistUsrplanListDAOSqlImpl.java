package enhance.kac.edu.hist.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrplanListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;

/**
 * 교육훈련기록 교육  dao
 * @author  kim21017
 * @version $Id: EduHistUsrplanListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrplanListDAOTarget"
 * @spring.txbn id="eduHistUsrplanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrplanListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduHistUsrplanListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrplanListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrplanListDTO eduHistUsrplanListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							isDelCheck		");
        query.append("       ,'' 							seqNo			");
        query.append("       ,x.description 				description		");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','','"+loginUser.getLangId()+"')    eduCrsLstType    ");
        query.append("       ,x.edu_inst 					eduInst			");
        query.append("       ,y.start_date 					startDate		");
        query.append("       ,y.end_date 					endDate			");
        query.append("       ,x.remark 										");
        query.append("       ,x.eduusrplan_id				eduUsrplanId 	");
        query.append("FROM   TAEDUUSRPLAN x LEFT OUTER JOIN TAEDUUSRSCHED Y	");
        query.append("		ON  x.comp_no = y.comp_no						");
        query.append("		AND x.eduusrplan_id = y.eduusrplan_id			");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(eduHistCommonDTO,eduHistUsrplanListDTO,loginUser));
        query.append("ORDER BY x.eduusrplan_id DESC							");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(EduHistCommonDTO eduHistCommonDTO, EduHistUsrplanListDTO eduHistUsrplanListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getAndQuery("x.emp_id", eduHistCommonDTO.getEmpId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(eduHistUsrplanListDTO.getEduUsrplanId()))
        {
            query.getAndQuery("x.eduusrplan_id", eduHistUsrplanListDTO.getEduUsrplanId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}