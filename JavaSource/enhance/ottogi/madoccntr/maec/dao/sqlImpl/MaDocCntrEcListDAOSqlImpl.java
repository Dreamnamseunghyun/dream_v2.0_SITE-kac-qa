package enhance.ottogi.madoccntr.maec.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.ottogi.madoccntr.maec.dao.MaDocCntrEcListDAO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcListDTO;

/**
 * 동종기계정보 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maDocCntrEcListDAOTarget"
 * @spring.txbn id="maDocCntrEcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocCntrEcListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDocCntrEcListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @return List
     */
    public List findList(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.doccntr_id                           docCntrId,  ");
        query.append("       x.doccntr_no                           docCntrNo,  ");
        query.append("       x.description                          description,");
        query.getDate("x.reg_date", "regDate,");
        query.append("      (SELECT full_desc FROM TAEQCTG                      ");
        query.append("       WHERE  comp_no  = x.comp_no                        ");
        query.append("         AND  eqctg_id = x.eqctg_id )         eqCtgDesc,  ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)      deptDesc,        ");
        query.append("       dbo.SFAIDTODESC(x.user_id, '', 'EMP', x.comp_no)       userName         ");
        query.append("FROM   TADOCCNTR x                                        ");
        query.append("WHERE  1 = 1                                              ");
//    	query.append("WHERE  x.comp_no = '"+maDocCntrEcCommonDTO.getFilterCompNo()+"' ");
//    	query.append("  AND  x.doccntr_type = '"+MaDocCntrEcCommonDTO.DOCCNTR_TYPE+"' ");
        query.append(this.getWhere(maDocCntrEcCommonDTO));
    	query.append("ORDER  BY doccntr_no                                      ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maDocCntrEcCommonDTO.getFilterCompNo());
        if (!"".equals(maDocCntrEcCommonDTO.getDocCntrId()))
        {
            query.getAndQuery("x.doccntr_id", maDocCntrEcCommonDTO.getDocCntrId());
            return query.toString();
        }
        query.getLikeQuery("x.description", maDocCntrEcCommonDTO.getFilterDescription());
        query.getAndDateQuery("x.reg_date", maDocCntrEcCommonDTO.getFilterFromDate(), maDocCntrEcCommonDTO.getFilterToDate());
        query.getLikeQuery("x.doccntr_no", maDocCntrEcCommonDTO.getFilterDocCntrNo());
        query.getAndQuery("x.doccntr_type", maDocCntrEcCommonDTO.getDocCntrType());
        
        // 설비종류
        query.getEqCtgLevelQuery("x.eqctg_id", maDocCntrEcCommonDTO.getFilterEqCtgId(), maDocCntrEcCommonDTO.getFilterEqCtgDesc(), maDocCntrEcCommonDTO.getFilterCompNo());
        
        
        // 부서
        query.getDeptLevelQuery("x.dept_id", maDocCntrEcCommonDTO.getFilterDeptId(), maDocCntrEcCommonDTO.getFilterDeptDesc(), maDocCntrEcCommonDTO.getFilterCompNo());
        
        // 등록자 
        if(!"".equals(maDocCntrEcCommonDTO.getFilterUserId()))
        {
            query.getAndQuery("x.user_id", maDocCntrEcCommonDTO.getFilterUserId());
        }
        else if(!"".equals(maDocCntrEcCommonDTO.getFilterUserName()))
        {
            query.append("AND x.user_id IN (SELECT user_id FROM TAEMP           ");
            query.append("                  WHERE  comp_no = x.comp_no          ");
            query.getLikeQuery("emp_name", maDocCntrEcCommonDTO.getFilterUserName());
            query.append("                 )                                    ");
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
     * @param docCntrId
     * @return
     */
    public int deleteDocCntr(MaDocCntrEcListDTO maDocCntrEcListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TADOCCNTR                                          ");
        query.append("WHERE  comp_no    = ?                                     ");
        query.append("  AND  doccntr_id = ?                                     ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                maDocCntrEcListDTO.getDocCntrId()
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 자재 첨부파일 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param docCntrId
     * @return
     */
    public int deleteObjDoc(MaDocCntrEcListDTO maDocCntrEcListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAOBJDOC                                           ");
        query.append("WHERE  comp_no     = ?                                    ");
        query.append("  AND  object_id   = ?                                    ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                maDocCntrEcListDTO.getDocCntrId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}