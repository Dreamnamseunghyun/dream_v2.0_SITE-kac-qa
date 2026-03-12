package enhance.kac.edu.hist.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrcertHistListDAO;
import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 자격 발급이력 목록 dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrcertHistListDAOTarget"
 * @spring.txbn id="eduHistUsrcertHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrcertHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduHistUsrcertHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param eduHistUsrcertHistListDTO
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT         									");
        query.append("       '' 					isDelCheck          ");
        query.append("       ,'' 					seqNo     			");
        query.append("       ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"')    eduUsrcertType    ");
        query.append("       ,x.issue_auth 			issueAuth			");
        query.append("       ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')    eduUsrcertStatus    ");
        query.append("       ,x.issue_date 			issueDate			");
        query.append("       ,x.exp_date 			expDate				");
        query.append("       ,x.remark 				remark				");
        query.append("       ,x.eduusrcerthist_id	eduUsrcertHistId	");
        query.append("FROM TAEDUUSRCERTHIST x							");
        query.append("WHERE 1 =	1										");
        query.append("AND x.comp_no = '"+user.getCompNo()+"'			");
        query.append(this.getWhere(eduHistCommonDTO,eduHistUsrcertHistListDTO));
        query.append("ORDER BY x.eduusrcerthist_id DESC					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.eduusrcert_id", eduHistUsrcertHistListDTO.getEduUsrcertId());
    	if (!"".equals(eduHistUsrcertHistListDTO.getEduUsrcertHistId()))
        {
            query.getAndQuery("x.eduusrcerthist_id", eduHistUsrcertHistListDTO.getEduUsrcertHistId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}