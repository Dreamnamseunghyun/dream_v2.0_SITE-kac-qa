package enhance.kac.edu.cert.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.cert.dao.EduCertListDAO;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;

/**
 * 자격증마스터 목록 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduCertListDAOTarget"
 * @spring.txbn id="eduCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCertListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduCertListDAO
{
    public List findList(EduCertCommonDTO eduCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,x.educert_no             AS eduCertNo      ");
        query.append("      ,x.description            AS eduCertDesc    ");
        query.append("      ,x.cert_eq_parent         AS certEqParent   ");
        query.append("      ,x.cert_eq_num            AS certEqNum      ");
        query.append("      ,x.cert_eq_desc           AS certEqDesc     ");
        query.append("      ,x.validity_year          AS validityYear   ");
        query.append("      ,x.validity_time          AS validityTime   ");
        query.append("      ,x.issue_auth             AS issueAuth      ");
        query.append("      ,x.educert_id             AS eduCertId      ");
        query.append("FROM  TAEDUCERT x                                 ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduCertCommonDTO, user)); 
        query.getOrderByQuery("x.educert_id", eduCertCommonDTO.getOrderBy(), eduCertCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduCertCommonDTO.getIsLoadMaxCount(),eduCertCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduCertCommonDTO eduCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduCertCommonDTO.getCompNo();
        
        query.append("SELECT            ");
        query.append("      count(1)    ");
        query.append("FROM  TAEDUCERT x ");
        query.append("WHERE 1=1         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduCertCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduCertCommonDTO eduCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        if(eduCertCommonDTO.getEduCertId() != null && !"".equals(eduCertCommonDTO.getEduCertId()))
        {
            query.getAndQuery("x.educert_id", eduCertCommonDTO.getEduCertId());
            return query.toString();
        }
        
        query.getLikeQuery("x.description", eduCertCommonDTO.getFilterEduCertDesc());
        query.getLikeQuery("x.issue_auth", eduCertCommonDTO.getFilterIssueAuth());
        query.getLikeQuery("x.cert_eq_desc", eduCertCommonDTO.getFilterCertEqDesc());

        return query.toString();
    }

    public int deleteList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUCERT                   ");
        query.append("WHERE  1=1                              ");
        query.append("AND    comp_no        =   '"+compNo+"'  ");
        query.append("AND    educert_id     =   '"+id+"'      ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
}