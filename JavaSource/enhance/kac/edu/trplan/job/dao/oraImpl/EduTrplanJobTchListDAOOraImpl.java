package enhance.kac.edu.trplan.job.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobTchListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관  dao
 * @author  kim21017
 * @version $Id: EduTrplanJobTchListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobTchListDAOTarget"
 * @spring.txbn id="eduTrplanJobTchListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobTchListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobTchListDAO
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                        ");
        query.append("      ''                        AS isDelCheck                 ");
        query.append("      ,''                       AS seqNo                      ");
        query.append("      ,y.emp_id                 AS eduTchEmpId                ");
        query.append("      ,(SELECT                                                ");
        query.append("              a.emp_name                                      ");
        query.append("        FROM  TAEMP a                                         ");
        query.append("        WHERE 1=1                                             ");
        query.append("        AND   a.comp_no = y.comp_no                           ");
        query.append("        AND   a.emp_id = y.emp_id                             ");
        query.append("      )                         AS eduTchDesc                 ");
        query.append("      ,(SELECT                                                ");
        query.append("              b.description                                   ");
        query.append("        FROM  TADEPT b                                        ");
        query.append("        WHERE 1=1                                             ");
        query.append("        AND   b.comp_no = x.comp_no                           ");
        query.append("        AND   b.dept_id = (SELECT                             ");
        query.append("                                 bb.dept_id                   ");
        query.append("                           FROM  TAEMP bb                     ");
        query.append("                           WHERE 1=1                          ");
        query.append("                           AND   bb.comp_no = y.comp_no       ");
        query.append("                           AND   bb.emp_id = y.emp_id         ");
        query.append("                          )                                   ");
        query.append("      )                         AS eduTchDeptDesc             ");
        query.append("      ,x.edutch_id              AS eduTchId                   ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId               ");
        query.append("      ,x.eduspecialtch_id       AS eduSpecialTchId            ");
        query.append("FROM  TAEDUSPECIALTCH x                                       ");
        query.append("      ,TAEDUTCH y                                             ");
        query.append("WHERE 1=1                                                     ");
        query.append("AND   x.comp_no = y.comp_no                                   ");
        query.append("AND   x.edutch_id = y.edutch_id                               ");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobTchListDTO,loginUser));
        query.append("ORDER BY x.eduspecialtch_id                                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUSPECIALTCH x                                       ");
        query.append("      ,TAEDUTCH y                                             ");
        query.append("WHERE 1=1                                                     ");
        query.append("AND   x.comp_no = y.comp_no                                   ");
        query.append("AND   x.edutch_id = y.edutch_id                               ");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobTchListDTO,loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);        
    }
    
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE                               ");
    	query.append("FROM  TAEDUSPECIALTCH                ");
    	query.append("WHERE 1=1                            ");
    	query.append("AND   comp_no = '"+compNo+"'         ");
    	query.append("AND   eduspecialtch_id = '"+id+"'    ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getEduSpecialId());
    	
    	if (!"".equals(eduTrplanJobTchListDTO.getEduSpecialTchId()))
        {
            query.getAndQuery("x.eduspecialtch_id", eduTrplanJobTchListDTO.getEduSpecialTchId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}
