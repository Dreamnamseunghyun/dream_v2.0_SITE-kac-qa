package enhance.kac.edu.trplan.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobTchDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobTchDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobTchDetailDAOTarget"
 * @spring.txbn id="eduTrplanJobTchDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobTchDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobTchDetailDAO
{
    public EduTrplanJobTchDetailDTO findDetail(EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                        ");
        query.append("      y.emp_id                  AS eduTchEmpId                ");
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
        query.append("      ,x.remark                 AS remark                     ");
        query.append("      ,x.edutch_id              AS eduTchId                   ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId               ");
        query.append("      ,x.eduspecialtch_id       AS eduSpecialTchId            ");
        query.append("FROM  TAEDUSPECIALTCH x                                       ");
        query.append("      ,TAEDUTCH y                                             ");
        query.append("WHERE 1=1                                                     ");
        query.append("AND   x.comp_no = y.comp_no                                   ");
        query.append("AND   x.edutch_id = y.edutch_id                               ");
        query.append("AND   x.comp_no = '"+user.getCompNo()+"'                      ");
        query.getAndQuery("x.eduspecialtch_id", eduTrplanJobTchListDTO.getEduSpecialTchId());

        EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO = 
        		(EduTrplanJobTchDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobTchDetailDTO()));
        
        return eduTrplanJobTchDetailDTO;
    }
    
    public int insertDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUSPECIALTCH (    ");
    	query.append("    comp_no                      ");
    	query.append("    ,eduspecialtch_id            ");
    	query.append("    ,eduspecial_id               ");
    	query.append("    ,edutch_id                   ");
    	query.append("    ,REMARK                      ");
    	query.append(") VALUES (                       ");
    	query.append("    ?                            ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append(")                                ");

    	Object[] objects = new Object[] {
    	        user.getCompNo()
    			,eduTrplanJobTchDetailDTO.getEduSpecialTchId()
    			,eduTrplanJobTchDetailDTO.getEduSpecialId()
    			,eduTrplanJobTchDetailDTO.getEduTchId()
    			,eduTrplanJobTchDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                                ");
        query.append("      TAEDUSPECIALTCH                 ");
        query.append("SET                                   ");
        query.append("      edutch_id             = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   eduspecialtch_id      = ?       ");

        Object[] objects = new Object[] {
                eduTrplanJobTchDetailDTO.getEduTchId()
                ,eduTrplanJobTchDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduTrplanJobTchDetailDTO.getEduSpecialTchId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
