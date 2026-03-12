package dream.doc.data.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.doc.data.dao.MaDocCntrCdDetailDAO;
import dream.doc.data.dto.MaDocCntrCdCommonDTO;
import dream.doc.data.dto.MaDocCntrCdDetailDTO;

/**
 * 일반자료실 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maDocCntrCdDetailDAOTarget"
 * @spring.txbn id="maDocCntrCdDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocCntrCdDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDocCntrCdDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param docCntrId
     * @return
     */
    public MaDocCntrCdDetailDTO findDetail(MaDocCntrCdCommonDTO maDocCntrCdCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT								                    ");
        query.append("       x.comp_no		                      compNo,       ");
        query.append("       x.doccntr_id                         docCntrId,    ");
        query.append("       x.doccntr_no                         docCntrNo,    ");
        query.append("       x.description		                  description,  ");
        query.append("       x.eqctg_id                           eqCtgId,      ");
        query.append("      (SELECT full_desc FROM TAEQCTG                      ");
        query.append("       WHERE  comp_no  = x.comp_no                        ");
        query.append("         AND  eqctg_id = x.eqctg_id )       eqCtgDesc,    ");        
        query.append("       x.dept_id                            deptId,       ");
        query.append("       x.reg_date                           regDate,      ");
        query.append("       x.user_id                            userId,       ");
        query.append("       x.doccntr_categ                  docCntrCateg,        ");
        query.append("       SFACODE_TO_DESC(x.doccntr_categ, 'DOCCNTR_CATEG', 'USR', x.comp_no,'"+loginUser.getLangId()+"') docCntrCategDesc, ");
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  deptDesc,   ");
        query.append("       SFAIDTODESC(x.user_id, '', 'EMP', x.comp_no)   userName,   ");
        query.append("       is_notice		isNotice,                           ");
        query.append("       remark,                                            ");
        query.append("       doccntr_type docCntrType                           ");
        query.append("FROM   TADOCCNTR x						                ");
        query.append("WHERE  1=1	                                            ");
        query.getAndQuery("x.comp_no", maDocCntrCdCommonDTO.getCompNo());
        query.getAndQuery("x.doccntr_id", maDocCntrCdCommonDTO.getDocCntrId());
    
        MaDocCntrCdDetailDTO maDocCntrCdDetailDTO = 
        		(MaDocCntrCdDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaDocCntrCdDetailDTO()));
        
        return maDocCntrCdDetailDTO;
    }
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public int insertDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TADOCCNTR(                                    ");
    	query.append("   comp_no,   doccntr_id,     doccntr_no,   doccntr_type,	");
    	query.append("   eqctg_id,  doccntr_categ,  description,  remark,	    ");
    	query.append("   dept_id,   user_id,        reg_date,     is_notice     ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			?,		        ?,            ?,            ");
    	query.append("	 ?,			?,		        ?,            ?,            ");
    	query.append("	 ?,			?,		        TO_CHAR(SYSDATE, 'YYYYMMDD'), ? ");
    	query.append(")													        ");
    	
    	Object[] objects = new Object[] {
    			maDocCntrCdDetailDTO.getCompNo(),
    			maDocCntrCdDetailDTO.getDocCntrId(),
    			maDocCntrCdDetailDTO.getDocCntrNo(),
    			maDocCntrCdDetailDTO.getDocCntrType(),
    			maDocCntrCdDetailDTO.getEqCtgId(),
    			maDocCntrCdDetailDTO.getDocCntrCateg(),
    			maDocCntrCdDetailDTO.getDescription(),
    			maDocCntrCdDetailDTO.getRemark(),
    			maDocCntrCdDetailDTO.getDeptId(),
    			maDocCntrCdDetailDTO.getUserId(),
    			maDocCntrCdDetailDTO.getIsNotice()
    			
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public int updateDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TADOCCNTR SET	                ");
    	query.append("	     description    = ?,	        ");
    	query.append("       eqCtg_id       = ?,            ");
        query.append("       doccntr_categ  = ?,            ");
        query.append("       is_notice		= ?,            ");
        query.append("       remark         = ?             ");
    	query.append("WHERE  comp_no        = ?	            ");
    	query.append("  AND  doccntr_id     = ?	            ");
    	
    	Object[] objects = new Object[] {
                maDocCntrCdDetailDTO.getDescription(),
                maDocCntrCdDetailDTO.getEqCtgId(),
                maDocCntrCdDetailDTO.getDocCntrCateg(),
                maDocCntrCdDetailDTO.getIsNotice(),
                maDocCntrCdDetailDTO.getRemark(),
                maDocCntrCdDetailDTO.getCompNo(),
                maDocCntrCdDetailDTO.getDocCntrId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public String findTitle(String keyNo, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT a.key_name AS msg ");
        query.append("   FROM TALANG a          ");
        query.append("  WHERE a.key_type = ?    ");
        query.append("    AND a.lang     = ?    ");
        query.append("    AND a.key_no   = ?    ");
        
        Object[] objects = new Object[] {
                "MESSAGE"
                ,user.getLangId()
                ,keyNo
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),objects));
    }

    @Override
    public String[] findMailLocUserList(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT DISTINCT y.user_no                                                ");
        query.append("   FROM TAEDUWORKTABLE x                                                  ");
        query.append("  INNER JOIN TAUSER y                                                     ");
        query.append("          ON x.comp_no = y.comp_no                                        ");
        query.append("         AND x.emp_id = y.emp_id                                          ");
        query.append("  INNER JOIN TADAILYWORKTABLE z                                           ");
        query.append("          ON x.comp_no      = z.comp_no                                   ");
        query.append("         AND x.worktable_id = z.worktable_id                              ");
        query.append("  WHERE x.comp_no = ?                                                     ");
        query.append("    AND x.eqloc_id IN (SELECT a.eqloc_id                                  ");
        query.append("                         FROM TAEQLOC a                                   ");
        query.append("                        START WITH a.eqloc_id = (SELECT b.eqloc_id        ");
        query.append("                                                   FROM TADOCCNTRMAIL b   ");
        query.append("                                                  WHERE b.doccntr_id = ?) ");
        query.append("                      CONNECT BY PRIOR a.p_eqloc_id = a.eqloc_id)         ");
        query.append("    AND z.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                        ");

        Object[] objects = new Object[] {
                 user.getCompNo()
               , maDocCntrCdDetailDTO.getDocCntrId()
        };
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString(),objects));
    }
    
    @Override
    public String findMailSender(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT x.emp_no    ");
        query.append("   FROM taemp x     ");
        query.append("  WHERE comp_no = ? ");
        query.append("    AND emp_id  = ? ");
       
        Object[] objects = new Object[] {
                 user.getCompNo()
               , maDocCntrCdDetailDTO.getUserId()
        };
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),objects));
    }

    @Override
    public List selectMaDocCntrCdDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT DISTINCT                         ");
        query.append("       x.description      AS TITLE      ");
        query.append("     , x.remark           AS REMARK     ");
        query.append("  FROM TADOCCNTR x                      ");
        query.append(" INNER JOIN TADOCCNTRMAIL y             ");
        query.append("         ON y.comp_no    = x.comp_no    ");
        query.append("        AND y.doccntr_id = x.doccntr_id ");
        query.append("  WHERE x.comp_no    = ?                ");
        query.append("    AND x.doccntr_id = ?                ");

        Object[] objects = new Object[] {
                 user.getCompNo()
               , maDocCntrCdDetailDTO.getDocCntrId() 
        };
        return getJdbcTemplate().queryForList(query.toString(), objects); 
    }
}