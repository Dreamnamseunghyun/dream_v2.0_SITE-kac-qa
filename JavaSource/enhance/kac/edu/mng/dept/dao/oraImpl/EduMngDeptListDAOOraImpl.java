package enhance.kac.edu.mng.dept.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.dept.dao.EduMngDeptListDAO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;

/**
 * 교육조직관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduMngDeptListDAOTarget"
 * @spring.txbn id="eduMngDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngDeptListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngDeptListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptCommonDTO
     * @return List
     */
    public List findList(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                                                        ");
        query.append("       x.edudept_id                                            id             ");
        query.append("       ,''                                                     seqNo          ");
        query.append("       ,''                                                     isDelCheck     ");
        query.append("       ,x.comp_no                                              compNo         ");
        query.append("       ,x.edudept_id                                           eduDeptId      ");
        query.append("       ,x.edudept_no                                           eduDeptNo      ");
        query.append("       ,x.description                                          description    ");
        query.append("       ,x.p_edudept_id                                         pEduDeptId     ");
        query.append("       ,(SELECT a.description                                                 ");
        query.append("       FROM TAEDUDEPT a                                                       ");
        query.append("       WHERE x.comp_no=a.comp_no                                              ");
        query.append("       AND     a.edudept_id= x.p_edudept_id)                   pEduDeptDesc   ");
        query.append("       ,x.ord_no                                               ordNo          ");
        query.append("       ,x.is_use                                               isUse          ");
        query.append("       ,MIN(LEVEL) OVER(ORDER BY ord_no)                       AS minLvl      ");
        query.append("       ,LEVEL                                                                 ");
        query.append("FROM   TAEDUDEPT x                                                            ");
    	query.append("WHERE  1=1                                                                    ");
    	query.getAndQuery("x.comp_no", compNo);
    	query.append(this.getWhere(eduMngDeptCommonDTO, user));
        query.append("START WITH p_edudept_id = '0'                                                 ");
        query.append("CONNECT BY PRIOR edudept_id = p_edudept_id                                    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        //조직ID
        query.getAndQuery("x.edudept_id", eduMngDeptCommonDTO.getEduDeptId());
        //조직코드
        query.getLikeQuery("x.edudept_no", eduMngDeptCommonDTO.getFilterEduDeptNo());
        
        //조직명
        //query.getLikeQuery("x.description", eduMngDeptCommonDTO.getFilterDescription());
        query.getCodeLikeQuery("x.edudept_id", "x.description", eduMngDeptCommonDTO.getFilterEduDeptId(), eduMngDeptCommonDTO.getFilterDescription());
        
        // 사용여부 
        query.getLikeQuery("x.is_use", eduMngDeptCommonDTO.getIsUse());
        
        //상위조직
        if(!"".equals(eduMngDeptCommonDTO.getFilterPeduDeptId()))
        {
            query.getAndQuery("x.p_edudept_id", eduMngDeptCommonDTO.getFilterPeduDeptId());
        }
        else if(!"".equals(eduMngDeptCommonDTO.getFilterPeduDeptDesc()))
        {
            query.append("AND x.p_edudept_id IN (SELECT a.edudept_id              ");
            query.append("                    FROM   TAEDUDEPT a                  ");
            query.append("                    WHERE  1=1                          ");
            query.getLikeQuery("a.description", eduMngDeptCommonDTO.getFilterPeduDeptDesc());
            query.append("                    )                             ");
        }
        
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deptId
     * @return
     */
    public int deleteDept(String compNo, String eduDeptId)
    {
        int rtnValue=0;
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAEDUDEPT          ");
        query.append("WHERE  comp_no     = ?    ");
        query.append("  AND  edudept_id  = ?    ");      
        
        Object[] objects = new Object[] {   
                compNo,
                eduDeptId
                };
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        query = new QueryBuffer();
        query.append("UPDATE TAEDUDEPT SET              ");
        query.append("       p_edudept_id       = '0'   ");
        query.append("WHERE  comp_no            = ?     ");
        query.append("  AND  p_edudept_id       = ?     ");
        
        objects = new Object[] {
                    compNo
                    ,eduDeptId
        };
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
        
    }
}