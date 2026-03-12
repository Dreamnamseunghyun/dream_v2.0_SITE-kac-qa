package dream.work.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngErListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngErListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngErListDAOTarget"
 * @spring.txbn id="workMngErListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngErListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngErListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngErListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngErListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                        ");
        query.append("       ''                                                         isDelCheck                  ");
        query.append("       ,''                                                        seqNo                       ");
        query.append("       ,x.mnginslst_id                                            mnginslstId                 ");
        query.append("       ,x.mnginser_id                                             mnginserId                  ");
        query.append("       ,x.aploc_id                                                aplocId                     ");
        query.append("       ,x.fdloc_id                                                fdlocId                     ");
        query.append("        ,(SELECT a.description                                                                ");
        query.append("       FROM TAEQLOC a                                                                         ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.eqloc_id=x.aploc_id                                                              ");
        query.append("       AND a.eqloc_lvl_type='F')                                  aplocDesc                   ");
//        query.append("		 ,(SELECT A.description																	");
//        query.append("        FROM TAEQLOC A ,TAMNGINSBEST y 														");
//        query.append("        WHERE A.comp_no=y.comp_no																");
//        query.append("        AND eqloc_lvl_type='T'																");
//        query.append("        START WITH A.eqloc_id =y.fdloc_id														");
//        query.append("        CONNECT BY A.eqloc_id=PRIOR p_eqloc_id												");
//        query.append("       )         teamDesc         															");
        query.append("       ,(SELECT description       ");
        query.append("           FROM TAEQLOC a     ");
        query.append("          WHERE a.comp_no = x.comp_no     ");
        query.append("            AND a.eqloc_id  = tLoc.p_eqloc_id     ");
        query.append("                                      )                           teamDesc        ");
        query.append("       ,(SELECT a.full_desc	                                                                 ");
        query.append("       FROM TAEQLOC a                                                                         ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.eqloc_id=x.fdloc_id                                                              ");
        query.append("       AND a.eqloc_lvl_type='L')                                  fdlocDesc                   ");
        query.append("       ,x.description                                             description                 ");
        query.append("       ,x.tleader                                                 tleader                     ");
        query.append("       ,(SELECT a.emp_name                                                                    ");
        query.append("       FROM TAEMP a                                                                           ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.emp_name=x.tleader)                                  tleaderDesc                 ");
        query.append("       ,x.examiner                                                examiner                    ");
        query.append("       ,(SELECT a.emp_name                                                                    ");
        query.append("       FROM TAEMP a                                                                           ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.emp_name=x.examiner)                                 examinerDesc                ");
        query.append("       ,x.impt_grade                                              imptGrade                   ");
        query.append("       ,SFACODE_TO_DESC(x.impt_grade,'IMPT_GRADE','SYS',?,'ko')   imptGradeDesc               ");
        query.append("       ,x.mnginser_status             mnginserStatus        ");
        query.append("       ,SFACODE_TO_DESC(x.mnginser_status,'MNGINSER_STATUS','SYS',?,'ko')        mnginserStatusDesc       ");
        query.append("       ,x.nonconformity                                           nonconformity               ");
        query.append("       ,x.recommend                                               recommend                       ");
        query.append("       ,x.result                                                  result                          ");
        query.append("FROM TAMNGINSER x                     ");
        query.append("  left outer JOIN TAEQLOC tLoc ON x.comp_no = tLoc.comp_no AND x.fdloc_id = tLoc.eqloc_id     ");
        query.append("WHERE 1=1                     ");
        query.getAndQuery("x.mnginslst_id", workMngCommonDTO.getMnginslstId());
        query.append(this.getWhere(workMngCommonDTO,workMngErListDTO,loginUser));
        query.getOrderByQuery("x.mnginser_id DESC", workMngCommonDTO.getOrderBy(), workMngCommonDTO.getDirection());
        
        
        Object[] objects = new Object[] {
                workMngCommonDTO.getCompNo()
                ,workMngCommonDTO.getCompNo()
        };
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngErListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE TAMNGINSER            ");
    	query.append("WHERE 1=1     ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("mnginser_id", id);
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", workMngErListDTO.getCompNo());
    	if(!"".equals(workMngErListDTO.getMnginserId())&&workMngErListDTO.getMnginserId()!=null){
    	query.getAndQuery("x.mnginser_id", workMngErListDTO.getMnginserId());
    	}
    	
    	return query.toString();
    }
}