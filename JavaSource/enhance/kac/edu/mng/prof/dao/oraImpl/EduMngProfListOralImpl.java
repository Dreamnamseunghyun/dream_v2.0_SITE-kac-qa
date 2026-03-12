package enhance.kac.edu.mng.prof.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.prof.dao.EduMngProfListDAO;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;

/**
 * 교수목록 - 목록 dao
 * @author  hyosung
 * @version EduMngProfListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduMngProfListDAOTarget"
 * @spring.txbn id="eduMngProfListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngProfListOralImpl extends BaseJdbcDaoSupportOra implements EduMngProfListDAO
{
    public List findList(EduMngProfCommonDTO eduMngProfCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("        ''                      AS isDelCheck         ");
        query.append("        ,''                     AS seqNo              ");
        query.append("        ,y.emp_name             AS empName            ");
        query.append("        ,(SELECT                                      ");
        query.append("                b.description                         ");
        query.append("          FROM  TAEDUDEPT b                           ");
        query.append("          WHERE 1=1                                   ");
        query.append("          AND   b.comp_no = x.comp_no                 ");
        query.append("          AND   b.edudept_id = x.edudept_id           ");
        query.append("        )                       AS eduDeptDesc        ");
        query.append("        ,y.occ_affil            AS occAffil           ");//직렬
        query.append("        ,y.occ_group            AS occGroup           ");//직군
        query.append("        ,y.position             AS position           ");//직급
        query.append("        ,SFACODE_TO_DESC(x.edu_field,'EDU_FIELD','SYS', '"+compNo+"','"+user.getLangId()+"') AS eduField");
        query.append("        ,x.is_charge            AS isCharge           ");
        query.append("        ,x.resp_work            AS respWork           ");
        query.append("        ,x.eduprof_id           AS eduProfId          ");
        query.append("FROM  TAEDUPROF x                                     ");
        query.append("      ,TAEMP y                                        ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   y.comp_no = x.comp_no                           ");
        query.append("AND   y.emp_id = x.emp_id                             ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngProfCommonDTO, user)); 
        query.getOrderByQuery("x.eduprof_id", eduMngProfCommonDTO.getOrderBy(), eduMngProfCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngProfCommonDTO.getIsLoadMaxCount(),eduMngProfCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUPROF		  	                 ");
    	query.append("WHERE  comp_no               =  '"+compNo+"'   ");
    	query.append("  AND  eduprof_id            =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(EduMngProfCommonDTO eduMngProfCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(eduMngProfCommonDTO.getEduProfId())&&eduMngProfCommonDTO.getEduProfId()!=null)
        {
            query.getAndQuery("x.eduprof_id", eduMngProfCommonDTO.getEduProfId());
            return query.toString();
        }
        
        query.getAndQuery("x.is_charge", eduMngProfCommonDTO.getFilterIsCharge());
        if(("".equals(eduMngProfCommonDTO.getFilterIsCharge()) || eduMngProfCommonDTO.getFilterIsCharge() == null) 
                && !"".equals(eduMngProfCommonDTO.getFilterIsChargeDesc()))
        {
            query.getAndQuery("x.is_charge", eduMngProfCommonDTO.getFilterIsChargeDesc());
        }
        
        query.getAndQuery("y.emp_id", eduMngProfCommonDTO.getEmpId());
        query.getLikeQuery("y.emp_name", eduMngProfCommonDTO.getEmpName());

        query.getCodeLikeQuery("x.edudept_id","(SELECT y.description "
                                                + "FROM TAEDUDEPT y "
                                                + "WHERE y.comp_no=x.comp_no "
                                                + "AND y.edudept_id=x.edudept_id)", eduMngProfCommonDTO.getEduDeptId(), eduMngProfCommonDTO.getEduDeptDesc());

        query.getLikeQuery("x.resp_work", eduMngProfCommonDTO.getRespWork());
        
        
        return query.toString();
    }

    public String  findTotalCount(EduMngProfCommonDTO eduMngProfCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngProfCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM  TAEDUPROF x                                     ");
        query.append("      ,TAEMP y                                        ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   y.comp_no = x.comp_no                           ");
        query.append("AND   y.emp_id = x.emp_id                             ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngProfCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
