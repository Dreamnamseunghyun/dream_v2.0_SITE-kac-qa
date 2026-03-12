package enhance.ottogi.madoccntr.maec.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.ottogi.madoccntr.maec.dao.MaDocCntrEcDetailDAO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;

/**
 * 동종기계정보 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maDocCntrEcDetailDAOTarget"
 * @spring.txbn id="maDocCntrEcDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocCntrEcDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDocCntrEcDetailDAO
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
    public MaDocCntrEcDetailDTO findDetail(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT								                    ");
        query.append("       x.comp_no		                      compNo,       ");
        query.append("       x.doccntr_id                         docCntrId,    ");
        query.append("       x.doccntr_no                         docCntrNo,    ");
        query.append("       x.description		                  description,  ");
        query.append("       x.eqctg_id                           eqCtgId,      ");
        query.append("      (SELECT full_desc FROM TAEQCTG                      ");
        query.append("        WHERE comp_no  = x.comp_no                        ");
        query.append("          AND eqctg_id = x.eqctg_id )       eqCtgDesc,    ");        
        query.append("       x.dept_id                            deptId,       ");
        query.append("       x.reg_date                           regDate,      ");
        query.append("       x.user_id                            userId,       ");
        query.append("       dbo.SFACODE_TO_DESC(x.doccntr_categ, 'DOCCNTR_CATEG', 'USR', x.comp_no,'"+loginUser.getLangId()+"') docCntrCategDesc, ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  deptDesc,   ");
        query.append("       dbo.SFAIDTODESC(x.user_id, '', 'EMP', x.comp_no)   userName,   ");
        query.append("       remark,                                            ");
        query.append("       doccntr_type docCntrType                           ");
        query.append("FROM   TADOCCNTR x						                ");
        query.append("WHERE  1=1                                            	");
        query.getAndQuery("x.comp_no", maDocCntrEcCommonDTO.getCompNo());
        query.getAndQuery("x.doccntr_id", maDocCntrEcCommonDTO.getDocCntrId());
    
        MaDocCntrEcDetailDTO maDocCntrEcDetailDTO = 
        		(MaDocCntrEcDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaDocCntrEcDetailDTO()));
        
        return maDocCntrEcDetailDTO;
    }
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @return
     */
    public int insertDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TADOCCNTR(                                    ");
    	query.append("   comp_no,   doccntr_id,     doccntr_no,   doccntr_type,	");
    	query.append("   eqctg_id,  doccntr_categ,  description,  remark,	    ");
    	query.append("   dept_id,   user_id,        reg_date                    ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			?,		        ?,            ?,            ");
    	query.append("	 ?,			?,		        ?,            ?,            ");
    	query.append("	 ?,			?,		        CONVERT(VARCHAR, GETDATE(), 112)");
    	query.append(")													        ");
    	
    	Object[] objects = new Object[] {
    			maDocCntrEcDetailDTO.getCompNo(),
    			maDocCntrEcDetailDTO.getDocCntrId(),
    			maDocCntrEcDetailDTO.getDocCntrNo(),
    			maDocCntrEcDetailDTO.getDocCntrType(),
    			maDocCntrEcDetailDTO.getEqCtgId(),
    			maDocCntrEcDetailDTO.getDocCntrCateg(),
    			maDocCntrEcDetailDTO.getDescription(),
    			maDocCntrEcDetailDTO.getRemark(),
    			maDocCntrEcDetailDTO.getDeptId(),
    			maDocCntrEcDetailDTO.getUserId()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @return
     */
    public int updateDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TADOCCNTR SET	                ");
    	query.append("	     description    = ?,	        ");
    	query.append("       eqCtg_id       = ?,            ");
        query.append("       doccntr_categ  = ?,            ");
        query.append("       remark         = ?             ");
    	query.append("WHERE  comp_no        = ?	            ");
    	query.append("  AND  doccntr_id     = ?	            ");
    	
    	Object[] objects = new Object[] {
                maDocCntrEcDetailDTO.getDescription(),
                maDocCntrEcDetailDTO.getEqCtgId(),
                maDocCntrEcDetailDTO.getDocCntrCateg(),
                maDocCntrEcDetailDTO.getRemark(),
                maDocCntrEcDetailDTO.getCompNo(),
                maDocCntrEcDetailDTO.getDocCntrId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
}