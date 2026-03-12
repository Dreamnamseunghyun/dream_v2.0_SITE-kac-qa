package dream.part.pur.req.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.part.pur.req.dao.MaPtPurReqDetailDAO;
import dream.part.pur.req.dto.MaPtPurReqDetailDTO;
import dream.part.pur.req.dto.MaPtReqCommonDTO;

/**
 * 부품수리 - 상세 dao
 * 
 * @author ssong
 * @version $Id: $
 * @since 1.2
 * @spring.bean id="maPtPurReqDetailDAOTarget"
 * @spring.txbn id="maPtPurReqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtPurReqDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtPurReqDetailDAO
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtReqCommonDTO111
     * @param loginUser
     * @return
     */
    public MaPtPurReqDetailDTO findDetail(MaPtReqCommonDTO maPtReqCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                        ");
        query.append("       x.DEPT_ID entDept,     ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) entDeptDesc, ");
        query.append("       x.DESCRIPTION partDesc,");
        query.append("       x.PART_ID partId,      ");
        query.append("       y.part_no partNo,      ");
        query.append("       x.PT_SIZE ptSize,      ");
        query.append("       x.PTPNLIST_ID reqId,   ");
        query.append("       x.PTPNLIST_NO reqNo,   ");
        query.append("       x.PTPNLIST_STATUS inputStatus,");
        query.append("       dbo.SFACODE_TO_DESC(x.ptpnlist_status, 'PTPNLIST_STATUS', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') inputStatusDesc,");
        query.append("        REC_QTY qty,          ");
        query.append("        x.REMARK remark,      ");
        query.append("        x.REQ_DATE reDate,    ");
        query.append("        x.REc_DATE recDate,    ");
        query.append("        x.rec_by recBy,       ");
        query.append("             (SELECT emp_name                                                        ");
        query.append("                FROM TAEMP                                                           ");
        query.append("               WHERE comp_no = x.comp_no                                              ");
        query.append("                 AND emp_id = x.rec_by)                                recByName,    ");
        query.append("        x.USER_ID enterById,  ");
        query.append("             (SELECT emp_name                                                        ");
        query.append("                FROM TAEMP                                                           ");
        query.append("               WHERE comp_no = x.comp_no                                             ");
        query.append("                 AND emp_id = x.user_id)                                  enterByName,   ");
        query.append("        y.part_no+(CASE y.part_no WHEN NULL THEN '' ELSE ',' END)+x.description+(CASE x.description WHEN NULL THEN '' ELSE ',' END)+x.pt_size detailTitle   ");
        query.append("FROM   TAPTPNLIST x LEFT OUTER JOIN TAPARTS y					");
        query.append("	ON  x.comp_no      = y.comp_no                          	");
        query.append(" AND  x.part_id      = y.part_id                          	");
        query.append("WHERE 1=1                         							");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.PTPNLIST_ID", maPtReqCommonDTO.getReqId());
    
        return (MaPtPurReqDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPtPurReqDetailDTO()));
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailDTO
     * @return
     */
    public int insertDetail(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTPNLIST (                                 ");
        query.append("  COMP_NO,   PTPNLIST_ID, PTPNLIST_NO, PTPNLIST_STATUS,  ");
        query.append("  DEPT_ID,   USER_ID,     REQ_DATE,    PART_ID,          ");
        query.append("  DESCRIPTION,PT_SIZE,    REC_QTY,     REMARK            ");

        query.append(") VALUES (                                               ");
        query.append("  ?,          ?,             ?,            ?,            ");
        query.append("  ?,          ?,             ?,            ?,            ");
        query.append("  ?,          ?,             ?,            ?             ");
        query.append(")                                                        ");
        
        Object[] objects = new Object[] {
                maPtPurReqDetailDTO.getCompNo(),
                maPtPurReqDetailDTO.getReqId(),
                maPtPurReqDetailDTO.getReqNo(),
                maPtPurReqDetailDTO.getInputStatus(),
                maPtPurReqDetailDTO.getEntDept(),
                maPtPurReqDetailDTO.getEnterById(),
                maPtPurReqDetailDTO.getReDate(),
                maPtPurReqDetailDTO.getPartId(),
                maPtPurReqDetailDTO.getPartDesc(),
                maPtPurReqDetailDTO.getPtSize(),
                maPtPurReqDetailDTO.getQty(),
                maPtPurReqDetailDTO.getRemark()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail 
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailDTO
     * @return
     */
    public int updateDetail(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAPTPNLIST SET           ");

        query.append("       dept_id        = ?,      ");   
        query.append("       DESCRIPTION    = ?,      ");    
        query.append("       PART_ID        = ?,      ");    
        query.append("       PT_SIZE        = ?,      ");
        query.append("       REC_QTY        = ?,      ");
        query.append("       REMARK         = ?,      ");     
        query.append("       USER_ID        = ?       ");  
        query.append("WHERE  comp_no        = ?       ");
        query.append("  AND  PTPNLIST_ID    = ?       ");
        
        Object[] objects = new Object[] {
                maPtPurReqDetailDTO.getEntDept(),
                maPtPurReqDetailDTO.getPartDesc(),
                maPtPurReqDetailDTO.getPartId(),
                maPtPurReqDetailDTO.getPtSize(),
                maPtPurReqDetailDTO.getQty(),
                maPtPurReqDetailDTO.getRemark(),
                maPtPurReqDetailDTO.getEnterById(),
                maPtPurReqDetailDTO.getCompNo(),
                maPtPurReqDetailDTO.getReqId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * update 
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailDTO
     * @return
     */
    public int updateStatus(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAPTPNLIST SET             ");
        query.append("       ptpnlist_status  = 'W'     ");
        query.append("       ,req_date  	  = ?       ");
        query.append("WHERE  comp_no          = ?       ");
        query.append("  AND  ptpnlist_id      = ?       ");
        
        Object[] objects = new Object[] {
        		maPtPurReqDetailDTO.getReDate(),
                maPtPurReqDetailDTO.getCompNo(),
                maPtPurReqDetailDTO.getReqId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * update rec
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailDTO
     * @return
     */
    public int recStatus(MaPtPurReqDetailDTO maPtPurReqDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAPTPNLIST SET             ");
    	query.append("       ptpnlist_status  = 'P'     ");
    	query.append("       ,rec_date  	  = ?       ");
    	query.append("       ,rec_by     	  = ?       ");
    	query.append("WHERE  comp_no          = ?       ");
    	query.append("  AND  ptpnlist_id      = ?       ");
    	
    	Object[] objects = new Object[] {
    			maPtPurReqDetailDTO.getRecDate(),
    			loginUser.getEmpId(),
    			maPtPurReqDetailDTO.getCompNo(),
    			maPtPurReqDetailDTO.getReqId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}