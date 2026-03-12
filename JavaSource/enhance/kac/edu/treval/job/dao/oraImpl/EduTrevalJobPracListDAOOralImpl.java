package enhance.kac.edu.treval.job.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.treval.job.dao.EduTrevalJobPracListDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;

/**
 * 직무교육훈련실기 - 목록 dao
 * @author  hyosung
 * @version EduTrevalJobPracListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrevalJobPracListDAOTarget"
 * @spring.txbn id="eduTrevalJobPracListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrevalJobPracListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrevalJobPracListDAO
{
    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCheck             ");
        query.append("      ,''                       AS seqNo                  ");
        query.append("      ,x.description            AS eduPracticalListDesc   ");
        query.append("      ,x.list_points            AS listPoints             ");
        query.append("      ,x.list_score             AS listScore              ");
        query.append("      ,x.edupractical_id        AS eduPracticalId         ");
        query.append("      ,x.edupracticallist_id    AS eduPracticalListId     ");
        query.append("FROM  TAEDUPRACTICALLIST x                                ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edupractical_id", eduTrevalJobCommonDTO.getEduPracticalId());
        query.getAndQuery("x.edupracticallist_id", eduTrevalJobPracCommonDTO.getEduPracticalListId());

        query.getOrderByQuery("x.edupracticallist_id", eduTrevalJobCommonDTO.getOrderBy(), eduTrevalJobCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduTrevalJobCommonDTO.getIsLoadMaxCount(),eduTrevalJobCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
        query.append("DELETE                                ");
        query.append("FROM  TAEDUPRACTICALLIST              ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no = '"+compNo+"'          ");
        query.append("AND   edupracticallist_id = '"+id+"'  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
  
    public String  findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                        ");
        query.append("      count(1)                ");
        query.append("FROM  TAEDUPRACTICALLIST x    ");
        query.append("WHERE 1=1                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edupractical_id", eduTrevalJobCommonDTO.getEduPracticalId());
        query.getAndQuery("x.edupracticallist_id", eduTrevalJobPracCommonDTO.getEduPracticalListId());
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
}
