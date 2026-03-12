package enhance.kac.edu.hist.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrcertListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격  dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrcertListDAOTarget"
 * @spring.txbn id="eduHistUsrcertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrcertListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduHistUsrcertListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertListDTO eduHistUsrcertListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							isDelCheck		");
        query.append("      ,'' 							seqNo			");
        query.append("      ,y.description 									");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+loginUser.getLangId()+"')    eduUsrcertType    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+loginUser.getLangId()+"')    eduUsrcertStatus    ");
        query.append("      ,x.issue_date 					issueDate		");
        query.append("      ,x.issue_auth 					issueAuth		");
        query.append("      ,x.eduusrcert_id 				eduUsrcertId	");
        query.append("FROM  TAEDUUSRCERT x INNER JOIN TAEDUCRSCERT	y 		");
        query.append("		ON  x.comp_no = y.comp_no						");
        query.append("		AND x.educrscert_id	= y.educrscert_id			");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(eduHistCommonDTO,eduHistUsrcertListDTO,loginUser));
        query.append("ORDER BY x.eduusrcert_id DESC							");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertListDTO eduHistUsrcertListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getAndQuery("x.emp_id", eduHistCommonDTO.getEmpId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(eduHistUsrcertListDTO.getEduUsrcertId()))
        {
            query.getAndQuery("x.eduusrcert_id", eduHistUsrcertListDTO.getEduUsrcertId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}