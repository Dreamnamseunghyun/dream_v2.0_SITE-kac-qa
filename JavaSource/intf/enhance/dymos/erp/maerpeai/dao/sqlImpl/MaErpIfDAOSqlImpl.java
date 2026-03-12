package intf.enhance.dymos.erp.maerpeai.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.HEADER;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.RESULT;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY;
import intf.enhance.dymos.erp.maerpeai.dao.MaErpIfDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;

/**
 * dao
 * 
 * @author ssong
 * @version $Id: MaErpIfDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 * @spring.bean id="maErpIfDAOTarget"
 * @spring.txbn id="maErpIfDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaErpIfDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaErpIfDAO
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssCommonDTO
     * @return
     */
    public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                        ");
        query.append("        z.start_date startDate,                               ");
        query.append("        z.description woDesc,                                 ");
        query.append("        z.wo_no woNo,                                         ");
        query.append("        x.wopart_id wopartId,                                 ");
        query.append("        z.wkor_id wkorId,                                     ");
        query.append("        dbo.SFACODETODESC(z.wo_status,'WO_STATUS','SYS','') woStatusDesc,");        
        query.append("        STUFF((SELECT ',' + b.description             		");
        query.append("         		   FROM TAWOEQUIP a, TAEQUIPMENT b              ");
        query.append("         		  WHERE a.equip_id = b.equip_id                 ");
        query.append("             		AND a.wkor_id = z.wkor_id                   ");
        query.append("             		FOR XML PATH('')), 1, 1, '') equipDesc,     ");
        query.append("        STUFF((SELECT ',' + c.full_desc                       ");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c        ");
        query.append("            WHERE a.comp_no = b.comp_no                       ");
        query.append("                AND b.comp_no = c.comp_no                     ");
        query.append("                AND a.equip_id = b.equip_id                   ");
        query.append("                AND b.eqloc_id = c.eqloc_id                   ");
        query.append("                AND a.wkor_id = z.wkor_id                     ");
        query.append("                AND a.comp_no = z.comp_no                     ");
        query.append("            	  FOR XML PATH('')), 1, 1, '') eqLocDesc,       ");
        query.append("        x.part_id partId,                                     ");
        query.append("        (SELECT  a.part_no                                    ");
        query.append("         FROM  TAPARTS a                                      ");
        query.append("         WHERE a.part_id = x.part_id) partNo,                 ");
        query.append("         (SELECT description+', '+ pt_size                  ");
        query.append("          FROM TAPARTS a                                      ");
        query.append("          WHERE a.part_id = x.part_id) partDesc,              ");
        query.append("        dbo.SFACODETODESC(x.part_grade,'PART_GRADE','SYS','') partGradeDesc,                      ");
        query.append("        y.issue_qty issueQty,                                 ");
        query.append("        y.ptiss_status ptissStatus,                           ");
        query.append("        dbo.SFACODETODESC(y.ptiss_status,'PTISS_STATUS','SYS','') ptissStatusDesc,                ");
        query.append("       dbo.SFACODETODESC(y.ptiss_type,'PTISS_TYPE','SYS','') ptissTypeDesc,                       ");
        query.append("       y.erp_iss_no erpIssNo,                                 ");
        query.append("       y.erp_yyyy erpYyyy,                                    ");
        query.append("       y.ptisslist_id ptisslistId,                            ");
        query.append("       y.part_grade partGrade,                                ");
        query.append("       y.wcode_id wcodeId,                                    ");
        query.append("       (SELECT a.wname                                        ");
        query.append("        FROM TAWAREHOUSE a                                    ");
        query.append("        WHERE a.wcode_id = y.wcode_id) wname                  ");
        query.append("FROM   TAWORKORDER z, TAWOPARTS x, TAPTISSLIST y              ");
        query.append("WHERE  z.wkor_id = x.wkor_id                                  ");
        query.append("  AND  x.ptisslist_id = y.ptisslist_id                        ");
        query.getAndQuery("y.ptisslist_id", maPtIssCommonDTO.getPtisslistId());
    
        MaPtIssDetailDTO maPtIssDetailDTO = 
        		(MaPtIssDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPtIssDetailDTO()));
        
        return maPtIssDetailDTO;
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int insertPtIssList(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAPTISSLIST                           ");
        query.append("  (comp_no,       ptisslist_id,                   ");
        query.append("   wopart_id,     wkor_id,                        ");
        query.append("   wcode_id,      part_grade,                     ");
        query.append("   issue_date,    part_id,                        ");
        query.append("   issue_qty,     unit_price,                     ");
        query.append("   tot_price,     ptiss_status,                   ");
        query.append("   issue_dept,    issue_by,                       ");
        query.append("   rec_by,        ptiss_type                      ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?,        ");
        query.append("   ?,             ?,                              ");
        query.append("   ?,             ?,        ");
        query.append("   ?,             ?,                   ");
        query.append("   ?,(SELECT ISNULL(last_price,0) FROM TAPARTS       ");
        query.append("      WHERE comp_no = ?                           ");
        query.append("        AND part_id = ?),                         ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS         ");
        query.append("    WHERE comp_no = ?                             ");
        query.append("      AND part_id = ?)*ISNULL(?,0), ?,               ");
        query.append("   (SELECT a.dept_id FROM TAEMP a WHERE a.emp_id = ? AND a.comp_no = ?), ?,");
        query.append("   ?,             ?                               ");
        query.append("  )                                               ");
        
        objects = new Object[] {
                loginUser.getCompNo(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getIssueDate(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getIssueQty(),
                loginUser.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                loginUser.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getIssueQty(),
                "W",
                loginUser.getEmpId(),
                loginUser.getCompNo(),
                loginUser.getEmpId(),
                loginUser.getEmpId(),
                ""
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int insertWoPart(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAWOPARTS                         ");
        query.append("  (comp_no,       wopart_id,                  ");
        query.append("   wkor_id,       part_id,                    ");
        query.append("   wcode_id,      use_qty,                    ");
        query.append("   unit_price,    tot_price,                  ");
        query.append("   remark,        part_grade,                 ");
        query.append("   ptisslist_id                               ");
        query.append("  )   VALUES                                  ");
        query.append("  (?,             ?,                          ");
        query.append("   ?,             ?,                          ");
        query.append("   ?,             ?,                          ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_id = ?),                       ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_id = ?)*ISNULL(?,0),              ");
        query.append("   ?,             ?,                          ");
        query.append("   ?                                          ");
        query.append("  )                                           ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getIssueQty(),
                "",
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtisslistId()
        };
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public int updateWoPart(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAWOPARTS x SET            ");
        query.append("  part_id                 = ?,    ");
        query.append("  use_qty                 = ?,    ");
        query.append("  wcode_id                = ?,    ");
        query.append("  part_grade              = ?     ");
        query.append(" ,unit_price = (SELECT ISNULL(last_price,0)                           ");
        query.append("                  FROM TAPARTS                                     ");
        query.append("                  WHERE comp_no = x.comp_no                        ");
        query.append("                    AND part_id = ?)                               ");
        query.append(", tot_price = ((SELECT ISNULL(last_price,0)                           ");
        query.append("                  FROM TAPARTS                                     ");
        query.append("                  WHERE comp_no = x.comp_no                        ");
        query.append("                    AND part_id = ?)*ISNULL(use_qty,0))               ");
        query.append("WHERE wopart_id       = ?         ");
        query.append("  AND comp_no         = ?         ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getCompNo()
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail stock
     * stock_qty는 업데이트 하지 않는다. 입고확정,취소시 프로시져 통해 변경됨. 
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updatePtStock(MaPtIssDetailDTO maPtIssDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAPTSTOCK SET		       ");
    	query.append("	     bin_no        = ?         ");
    	query.append("WHERE  comp_no       = ?	       ");
    	query.append("  AND  wcode_id      = ?         ");
    	query.append("  AND  part_id       = ?         ");
    	query.append("  AND  part_grade    = ?         ");
    	
    	Object[] objects = new Object[] {
                maPtIssDetailDTO.getBinNo(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getPartGrade()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail stock
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updatePtSaftyStock(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAPTSAFTYSTOCK SET        ");
        query.append("	     safty_qty     = ?         ");
        query.append("WHERE  comp_no       = ?	       ");
        query.append("  AND  wcode_id      = ?         ");
        query.append("  AND  part_id       = ?         ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getSaftyQty(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String validPtIss(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                                           ");
        query.append("FROM   TAPTSTOCK x                                        ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getPartGrade()+"' ");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * find stockQty
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String getStockQty(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT stock_qty                                          ");
        query.append("FROM   TAPTSTOCK x                                        ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getPartGrade()+"' ");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String validPtSaftyIss(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                  ");
        query.append("FROM   TAPTSAFTYSTOCK x          ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()) );
    }
    
    /**
     * 입고 History insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param recQty
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertPtRecHistory(String ptRecHistId, String recQty,  
            MaPtIssDetailDTO maPtIssDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTRECHIST (                                 ");
        query.append("       comp_no,        ptrechist_id,                      ");
        query.append("       ptrec_mode,     ptrec_type,            reclist_id, ");
        query.append("       dept_id,        wcode_id,              rec_date,   ");
        query.append("       part_id,        part_grade,            rec_qty,    ");
        query.append("       unit_price,     tot_price                          ");
        query.append(")                                                         ");
        query.append("SELECT comp_no,        ? ptrechistId,                     ");
        query.append("       'C' ptrecMode,  'STOCK' ptrecType,     null reclistId,                 ");
        query.append("       ? deptId,       ? wcodeId,             CONVERT(VARCHAR, GETDATE(), 112),   ");
        query.append("       x.part_id,      ? partGrade,           ? recQty,         ");
        query.append("       x.last_price,   ISNULL(?, 0)*ISNULL(x.last_price, 0) totPrice  ");
        query.append("FROM   TAPARTS x                                          ");
        query.append("WHERE  x.comp_no = ?                                      ");
        query.append("  AND  x.part_id = ?                                      ");


        Object[] objects = new Object[] {
                ptRecHistId,
                loginUser.getDeptId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                recQty,
                recQty,
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 출고  History insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ptIssHistId
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertPtIssHistory(String ptIssHistId, String issQty, 
            MaPtIssDetailDTO maPtIssDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAPTISSHIST (                                 ");
        query.append("       comp_no,        ptisshist_id,                      ");
        query.append("       ptiss_mode,     ptiss_type,            isslist_id, ");
        query.append("       dept_id,        wcode_id,              iss_date,   ");
        query.append("       part_id,        part_grade,            iss_qty,    ");
        query.append("       unit_price,     tot_price                          ");
        query.append(")                                                         ");
        query.append("SELECT comp_no,        ? ptisshistId,                     ");
        query.append("       'C' ptissMode,  'STOCK' ptissType,     null isslistId,                 ");
        query.append("       ? deptId,       ? wcodeId,             CONVERT(VARCHAR, GETDATE(), 112),   ");
        query.append("       x.part_id,      ? partGrade,           ? issQty,         ");
        query.append("       x.last_price,   ISNULL(?, 0)*ISNULL(x.last_price, 0) totPrice  ");
        query.append("FROM   TAPARTS x                                          ");
        query.append("WHERE  x.comp_no = ?                                      ");
        query.append("  AND  x.part_id = ?                                      ");


        Object[] objects = new Object[] {
                ptIssHistId,
                loginUser.getDeptId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                issQty,
                issQty,
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executeSpPtInStock(String compNo, String ptRecHistId) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("EXEC dbo.SP_PT_INSTOCK '"+compNo+"', '"+ptRecHistId+"';          ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executeSpPtOutStock(String compNo, String ptIssHistId) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("EXEC dbo.SP_PT_OUTSTOCK '"+compNo+"', '"+ptIssHistId+"';          ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

    /**
     * Interface Part Stock 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param body
     * @return
     */
    public int updateStock(BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TAPTSTOCK a             ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  (SELECT c.wcode_id FROM TAWAREHOUSE c WHERE c.wcode_no = ? AND c.comp_no = ? ) wcodeId,  ");
        query.append("                  ? binNo,         ");           
        query.append("                  ? stockQty,      "); 
        query.append("                  (SELECT c.part_id FROM TAPARTS c WHERE c.part_no = ? AND c.comp_no = ? ) partId,        ");
        query.append("                  ? partNo,        "); 
        query.append("                  ? partGrade      ");                                                                   
        query.append("      ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.part_id = b.partId         ");
        query.append("  AND a.part_grade = b.partGrade   ");
        query.append("  AND a.bin_no = b.binNo           ");
        query.append("  AND a.wcode_id = b.wcodeId    )  ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("              a.stock_qty = b.stockQty");
        query.append("WHEN NOT MATCHED THEN                                         ");
        query.append("  INSERT (comp_no,          wcode_id,        part_id    		");
        query.append("          part_grade,       stock_qty,       bin_no     		");
        query.append("         )                                                    ");
        query.append("  VALUES (b.compNo,           b.wcodeId,         b.partId,    ");
        query.append("          b.partGrade,        b.stockQty,        b.binNo      ");
        query.append("         );                                                   ");
        
        Object[] objects = new Object[] {
                
                body.getBUKRS(),
                body.getWERKS(),
                body.getBUKRS(),
                body.getLGORT(),// 저장위치
                body.getLABST(), //사용가능 재고
                body.getMATNR(),
                body.getBUKRS(),
                body.getMATNR(), //품번
                "A", //part grade
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 자재 수량 업데이트
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updateStock(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAPTSTOCK SET                ");
        query.append("  stock_qty       = stock_qty - ?   ");
        query.append("WHERE 1 = 1                         ");
        query.append("  AND part_id     = ?               ");
        query.append("  AND part_grade  = ?               ");
        query.append("  AND wcode_id    = ?               ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getWcodeId()
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    

    public int updatePtIssList(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAPTISSLIST SET                        ");
        query.append("  wopart_id                 = ?,              ");
        query.append("  wkor_id                   = ?,              ");
        query.append("  part_id                   = ?,              ");
        query.append("  wcode_id                  = ?,              ");
        query.append("  part_grade                = ?,              ");
        query.append("  ptiss_status              = ?,              ");
        query.append("  issue_qty                 = ?,              ");
        query.append("  ptiss_type                = CASE ? WHEN 'A' THEN 'ERP' ELSE 'GMMS' END	");
        query.append("WHERE ptisslist_id          = ?               ");

        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtissStatus(),
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
        
    }

    /**
     * 인터페이스 결과 업로드
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @param loginUser
     * @return
     */
    public int updateErpPtIssList(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAPTISSLIST SET                        ");
        query.append("  issue_date                = CONVERT(VARCHAR, GETDATE(), 112),  ");
        query.append("  ptiss_status              = ?,              ");
        query.append("  issue_dept                = ?,              ");
        query.append("  rec_by                    = ?,              ");
        query.append("  erp_iss_no                = ?,              ");
        query.append("  erp_yyyy                  = ?,              ");
        query.append("  issue_by                  = ?               ");
        query.append("WHERE ptisslist_id          = ?               ");

        
        Object[] objects = new Object[] {

                maPtIssDetailDTO.getPtissStatus(),
                loginUser.getDeptId(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getErpIssNo(),
                maPtIssDetailDTO.getErpYyyy(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getPtisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxErpIssSnd(HEADER header, String erpisssndId, String ptisslistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissSndLog(RESULT result, String erpisssndId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 출고 취소 결과 로그
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param result
     * @param loginUser
     * @return
     */
    public int insertTxerpissCanLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.RESULT result, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 출고취소 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @return
     */
    public int insertTxerpissCan( intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.HEADER header)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCAN                                               ");
        query.append("  (mjahr,       erpisscan_id,                                         ");
        query.append("   mblnr,       budat                                                 ");
        query.append("  )   VALUES                                                          ");
        query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
        query.append("   ?,           ?                                                     ");
        query.append("  )                                                                   ");


        objects = new Object[] {
                header.getMJAHR(),
                header.getMBLNR(),
                header.getBUDAT()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 자재 현재고 조회 결과
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param body
     * @return
     */
    public int insertTxerpstkDay(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr,          peinh                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR(),
                body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 자재 현재고 Interface
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @param result 
     * @param loginUser
     */
    public int insertTxerpstkDayLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.HEADER header, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 자재 출고 내역 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @param result
     * @param loginUser
     */
    public int insertTxerpissueLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER header,intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissue( intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER header,intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                CommonUtil.convertDate(body.getBUDAT()),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void updateStock(String wcodeId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAPTSTOCK SET                       ");
        query.append("  stock_qty              = ?               ");
        query.append("WHERE wcode_id           = ?               ");
        query.append("  AND part_grade         = ?               ");

        
        Object[] objects = new Object[] {
                "0",
                wcodeId,
                "A"
        };
        
        getJdbcTemplate().update(query.toString(), objects);
    }

	public int insertTxerpstkDayCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.BODY body) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr,          peinh                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR(),
                body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpstkDayLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.RESULT result) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,   ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissueCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.BODY body) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                CommonUtil.convertDate(body.getBUDAT()),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissueLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.RESULT result) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpstkDaySlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.BODY body) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr,          peinh                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR(),
                body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpstkDayLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.RESULT result) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissueSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.BODY body) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                CommonUtil.convertDate(body.getBUDAT()),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissueLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.RESULT result) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxErpIssSndCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.HEADER header,
			String erpisssndId, String ptisslistId) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissSndLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.RESULT result,
			String erpisssndId, User loginUser) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxErpIssSndSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.HEADER header,
			String erpisssndId, String ptisslistId) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissSndLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.RESULT result,
			String erpisssndId, User loginUser) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissCanCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.HEADER header) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCAN                                               ");
        query.append("  (mjahr,       erpisscan_id,                                         ");
        query.append("   mblnr,       budat                                                 ");
        query.append("  )   VALUES                                                          ");
        query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
        query.append("   ?,           ?                                                     ");
        query.append("  )                                                                   ");


        objects = new Object[] {
                header.getMJAHR(),
                header.getMBLNR(),
                header.getBUDAT()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissCanLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.RESULT result,
			User loginUser) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissCanSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.HEADER header) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCAN                                               ");
        query.append("  (mjahr,       erpisscan_id,                                         ");
        query.append("   mblnr,       budat                                                 ");
        query.append("  )   VALUES                                                          ");
        query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
        query.append("   ?,           ?                                                     ");
        query.append("  )                                                                   ");


        objects = new Object[] {
                header.getMJAHR(),
                header.getMBLNR(),
                header.getBUDAT()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxerpissCanLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.RESULT result,
			User loginUser) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	/**
	 * 부품입고이력
	 * @param body
	 * @param compNo 
	 * @param prreclistId 
	 */
	public int insertTxpterpreclistCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY body, String compNo, String prreclistId) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("      ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr         	 ");
        query.append("  AND a.mjahr = b.mjahr   		 ");
        query.append("  AND a.buzei = b.zeile    )  	 ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (					     ");
        query.append("          comp_no,prreclist_id	 ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins            ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?                ");
        query.append("         );                        ");
        
        Object[] objects = new Object[] {
                
        		compNo,
        		body.getMBLNR(),
        		body.getMJAHR(),
        		body.getZEILE(),
        		body.getNAME1(),
        		
        		prreclistId,
        		body.getMBLNR(),
        		body.getZEILE(),
        		body.getLGORT(),
        		body.getLIFNR(),
        		body.getNAME1(),
        		body.getBWART(),
        		body.getBTEXT(),
        		body.getBUDAT(),
        		body.getMATNR(),
        		body.getMENGE(),
        		"",   //발주단가가 없네...
        		body.getEBELN(),
        		body.getEBELP(),
        		body.getBEDAT(),
        		body.getBANFN(),
        		body.getBNFPO(),
        		body.getBADAT(),
        		body.getAFNAM(),
        		body.getMJAHR(),
        		body.getMEINS()
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	/**
	 * 부품입고이력로그
	 * @param header
	 * @param result
	 * @return
	 */
	public int insertTxpterpreclistLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.RESULT result) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPTERPRECLISTLOG                                                ");
        query.append("  (cre_date,       PTERPRECLISTLOG_ID,                                    ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   I_BUDAT_F,      i_werks,                                               ");
        query.append("   i_lgort,        I_BUDAT_T,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPTERPRECLISTLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUDAT_F(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_BUDAT_T(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
		
	}

	public int insertTxpterpreclistSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY body, String compNo, String prreclistId) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("     ) b             				 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr         	 ");
        query.append("  AND a.mjahr = b.mjahr   		 ");
        query.append("  AND a.buzei = b.zeile    )  	 ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (					     ");
        query.append("          comp_no,a.prreclist_id	 ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins            ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?                ");
        query.append("         );                        ");
        
        Object[] objects = new Object[] {
                
        		compNo,
        		body.getMBLNR(),
        		body.getMJAHR(),
        		body.getZEILE(),
        		body.getNAME1(),
        		
        		prreclistId,
        		body.getMBLNR(),
        		body.getZEILE(),
        		body.getLGORT(),
        		body.getLIFNR(),
        		body.getNAME1(),
        		body.getBWART(),
        		body.getBTEXT(),
        		body.getBUDAT(),
        		body.getMATNR(),
        		body.getMENGE(),
        		"",   //발주단가가 없네...
        		body.getEBELN(),
        		body.getEBELP(),
        		body.getBEDAT(),
        		body.getBANFN(),
        		body.getBNFPO(),
        		body.getBADAT(),
        		body.getAFNAM(),
        		body.getMJAHR(),
        		body.getMEINS()
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int insertTxpterpreclistLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.RESULT result) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		Object[] objects = null;
		 
        query.append("INSERT INTO TXPTERPRECLISTLOG                                             ");
        query.append("  (cre_date,       PTERPRECLISTLOG_ID,                                    ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   I_BUDAT_F,      i_werks,                                               ");
        query.append("   i_lgort,        I_BUDAT_T,                                             ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPTERPRECLISTLOG_ID,           ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUDAT_F(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_BUDAT_T(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

    /**
     * 입고이력
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetail(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY body, String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTPRRECLIST (                               ");
        query.append("  comp_no,   prreclist_id, prreclist_no, prreclist_status,");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,        ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,       ");
        query.append("  inspector, remark,       part_grade                     ");
        query.append(") VALUES (                                                ");
        query.append("  ?,         ?,             ?,            ?,              ");
        query.append("  (SELECT dept_id FROM TAEMP WHERE emp_no ='ADMIN'),         (SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? ),             ?,            ?,              ");
        query.append("  (SELECT part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,              ");
        query.append("  (SELECT emp_id FROM TAEMP WHERE emp_no ='ADMIN'),         ?,       ?                                    ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
                compNo,
                prreclistId,
                prreclistId,
                "C",
                body.getLGORT(), //입고창고
                "",
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                "102".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량
                "", // unitPrice
                "", // totPrice
                "",  //remark
                "A"
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }

    /**
     * 입고이력
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetailSlova( intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY body,  String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTPRRECLIST (                               ");
        query.append("  comp_no,   prreclist_id, prreclist_no, prreclist_status,");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,        ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,       ");
        query.append("  inspector, remark,       part_grade                     ");
        query.append(") VALUES (                                                ");
        query.append("  ?,         ?,             ?,            ?,              ");
        query.append("  ?,         (SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? ),             ?,            ?,              ");
        query.append("  (SELECT part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,              ");
        query.append("  (SELECT emp_id FROM TAEMP WHERE emp_no ='ADMIN'),         ?,        ?                                          ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
                compNo,
                prreclistId,
                prreclistId,
                "C",
                "",
                body.getLGORT(), //입고창고
                "",
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                "102".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량
                "", // unitPrice
                "", // totPrice
                "",  //remark
                "A"
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String isRecExist(String mblnr, String mjahr, String zeile)
    {   //TXPTERPRECLIST
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TXPTERPRECLIST x                                   ");
        query.append("WHERE x.belnr = '"+mblnr+"'                               ");
        query.append("  AND x.mjahr = '"+mjahr+"'                               ");
        query.append("  AND x.buzei = '"+zeile+"'                               ");
    
        List resultList= getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }
  
    public int insertTxpterpreclistMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY body,
            String compNo, String fcreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("     ) b             				 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr            ");
        query.append("  AND a.mjahr = b.mjahr            ");
        query.append("  AND a.buzei = b.zeile    )       ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (                         ");
        query.append("          comp_no,fcreclist_id     ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins  ,peinh    ");
        query.append("         ,netwr  ,waers            ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?                ");
        query.append("         );                        ");
        
        Object[] objects = new Object[] {
                
                compNo,
                body.getMBLNR(),
                body.getMJAHR(),
                body.getZEILE(),
                body.getNAME1(),
                
                fcreclistId,
                body.getMBLNR(),
                body.getZEILE(),
                body.getLGORT(),
                body.getLIFNR(),
                body.getNAME1(),
                body.getBWART(),
                body.getBTEXT(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
                body.getNETPR(),   //발주단가
                body.getEBELN(),
                body.getEBELP(),
                body.getBEDAT(),
                body.getBANFN(),
                body.getBNFPO(),
                body.getBADAT(),
                body.getAFNAM(),
                body.getMJAHR(),
                body.getMEINS(),
                body.getPEINH(),
                body.getNETWR(),
                body.getWAERS()
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * GR vendor merge
     * @param compNo
     * @param vendorNo
     * @param vendorDesc
     * @return
     */
    public int insertGrVendor(String compNo, String vendorNo, String vendorDesc)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DECLARE @t1 TABLE( 															");
        query.append("	compNo NVARCHAR(1000), 														");
        query.append("	vendorNo NVARCHAR(1000), 													");
        query.append("	vendorDesc NVARCHAR(1000) 													");
        query.append(") 																			");
        query.append(" 																				");
        query.append("INSERT INTO @t1 VALUES(?,?,?) 												");
        query.append(" 																				");
        query.append("IF EXISTS( 																	");
        query.append("SELECT 1 																		");
        query.append("  FROM TAVENDOR a JOIN @t1 b 													");
        query.append("    ON a.comp_no = b.compNo          											");
        query.append("   AND a.vendor_no = b.vendorNo 												");
        query.append(") 																			");
        query.append("    BEGIN 																	");
        query.append("        UPDATE TAVENDOR SET  													");
        query.append("            description = b.vendorDesc  										");
        query.append("          FROM TAVENDOR a JOIN @t1 b 											");
        query.append("            ON a.comp_no = b.compNo          									");
        query.append("           AND a.vendor_no = b.vendorNo        								");
        query.append("    END 																		");
        query.append("ELSE 																			");
        query.append("    BEGIN 																	");
        query.append("        INSERT INTO TAVENDOR (comp_no,vendor_id,vendor_no,description,is_use)	");
        query.append("        SELECT  b.compNo, 													");
        query.append("                NEXT VALUE FOR SQAVENDOR_ID, 									");
        query.append("                b.vendorNo,       											");
        query.append("                b.vendorDesc, 												");
        query.append("                'Y' 															");
        query.append("          FROM @t1 b 															");
        query.append("    END 																		");

        
//        query.append("MERGE INTO TAVENDOR a              ");
//        query.append("USING(    SELECT                   ");
//        query.append("                  ? compNo,        ");
//        query.append("                  ? vendorNo,      ");
//        query.append("                  ? vendorDesc     ");
//        query.append("          FROM DUAL) b             ");
//        query.append("ON(   a.comp_no = b.compNo         ");
//        query.append("  AND a.vendor_no = b.vendorNo)    ");
//        query.append("WHEN MATCHED THEN                  ");
//        query.append("  UPDATE SET                       ");
//        query.append("    a.description = b.vendorDesc   ");
//        query.append("WHEN NOT MATCHED THEN              ");
//        query.append("  INSERT (                         ");
//        query.append("        a.comp_no,a.vendor_id      ");
//        query.append("      ,a.vendor_no  ,a.description ");
//        query.append("      ,a.is_use                    ");
//        query.append("         )                         ");
//        query.append("  VALUES (b.compNo,NEXT VALUE FOR SQAVENDOR_ID,");
//        query.append("          b.vendorNo,      b.vendorDesc,");
//        query.append("          'Y'                      ");
//        query.append("         )                         ");
        
        Object[] objects = new Object[] {
                compNo,
                vendorNo,
                vendorDesc
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 몬테레이 무상입고입력(Writing)
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetailMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY body,
            String compNo, String fcreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTFCRECLIST (                                   ");
        query.append("  comp_no,   fcreclist_id, fcreclist_no, fcreclist_status,    ");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,            ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,           ");
        query.append("  remark,    part_grade                                       ");
        query.append(") VALUES (                                                    ");
        query.append("  ?,         ?,             ?,            ?,                  ");
        query.append("  ?,         ISNULL((SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? ),(SELECT TOP 1 wcode_id FROM TAWAREHOUSE WHERE WH_TYPE='LEGACY' AND COMP_NO=?)),             ?,            ?,                                ");
        query.append("  (SELECT TOP 1 part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,                  ");
        query.append("  ?,         ?                                                ");
        query.append(")                                                             ");

        Object[] objects = new Object[] {
                compNo,
                fcreclistId,
                fcreclistId,
                "W",
                "",
                body.getLGORT(), //입고창고
                compNo,
                "",   //Vendor Id
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                "102".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량
                body.getNETPR(), // unitPrice
                body.getNETWR(), // totPrice
                "",  //remark
                "B" //part Grade
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertTxpterpreclistLogMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPTERPRECLISTLOG                                                ");
        query.append("  (cre_date,       PTERPRECLISTLOG_ID,                                    ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   I_BUDAT_F,      i_werks,                                               ");
        query.append("   i_lgort,        I_BUDAT_T,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPTERPRECLISTLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUDAT_F(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_BUDAT_T(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 몬테레이 자재싱크 결과
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     */
    public int insertTxerpstkDaySlp(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?                                                  ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR()//,
                //body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 몬테레이 자재싱크 로그
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param value
     */
    public int insertTxerpstkDayLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 자재 출고 History 결과
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param body
     */
    public int insertTxerpissueSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 자재 출고 History 로그
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param value
     */
    public int insertTxerpissueLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxErpIssSndSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.HEADER header,
            String erpisssndId, String ptisslistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissSndLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.RESULT result,
            String erpisssndId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                "",//result.getMJAHR(),
                "",//result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void insertTxerpissCanSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.HEADER header)
    {
//        QuerySqlBuffer query = new QuerySqlBuffer();
//        Object[] objects = null;
// 
//        query.append("INSERT INTO TXERPISSCAN                                               ");
//        query.append("  (mjahr,       erpisscan_id,                                         ");
//        query.append("   mblnr,       budat                                                 ");
//        query.append("  )   VALUES                                                          ");
//        query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
//        query.append("   ?,           ?                                                     ");
//        query.append("  )                                                                   ");
//
//
//        objects = new Object[] {
//                header.getMJAHR(),
//                header.getMBLNR(),
//                header.getBUDAT()
//        };
//            
//        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissCanLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.RESULT result,
            User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                "",//result.getMJAHR(),
                "",//result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxpterpreclistLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPTERPRECLISTLOG                                                ");
        query.append("  (cre_date,       PTERPRECLISTLOG_ID,                                    ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   I_BUDAT_F,      i_werks,                                               ");
        query.append("   i_lgort,        I_BUDAT_T,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPTERPRECLISTLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUDAT_F(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_BUDAT_T(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxpterpreclistSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY body,
            String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("      ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr            ");
        query.append("  AND a.mjahr = b.mjahr            ");
        query.append("  AND a.buzei = b.zeile    )       ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (                         ");
        query.append("          comp_no,prreclist_id     ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins  ,netwr    ");
        query.append("         ,waers            		 ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?                        ");
        query.append("         );                        ");
        
        Object[] objects = new Object[] {
                
                compNo,
                body.getMBLNR(),
                body.getMJAHR(),
                body.getZEILE(),
                body.getNAME1(),
                
                prreclistId,
                body.getMBLNR(),
                body.getZEILE(),
                body.getLGORT(),
                body.getLIFNR(),
                body.getNAME1(),
                body.getBWART(),
                body.getBTEXT(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
                body.getNETPR(),//발주단가
                body.getEBELN(),
                body.getEBELP(),
                body.getBEDAT(),
                body.getBANFN(),
                body.getBNFPO(),
                body.getBADAT(),
                body.getAFNAM(),
                body.getMJAHR(),
                body.getMEINS(),
                body.getNETWR(),
                body.getWAERS()  //통화
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void insertPtRecDetailSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY body,
            String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTPRRECLIST (                               ");
        query.append("  comp_no,   prreclist_id, prreclist_no, prreclist_status,");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,        ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,       ");
        query.append("  inspector, remark,       part_grade                                       ");
        query.append(") VALUES (                                                ");
        query.append("  ?,         ?,             ?,            ?,              ");
        query.append("  ?,         (SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? ),             ?,            ?,              ");
        query.append("  (SELECT part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,              ");
        query.append("  (SELECT emp_id FROM TAEMP WHERE emp_no ='ADMIN'),         ?,        ?                                            ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
                compNo,
                prreclistId,
                prreclistId,
                "C",
                "",
                body.getLGORT(), //입고창고
                "",
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                //"67".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량 (SLP 19:입고취소, ?:입고)
                body.getMENGE(), //Interface 값이 입고취소의 경우 -로 넘어옴. 그냥 입력.
                body.getNETPR(), // unitPrice
                body.getNETWR(), // totPrice
                "",  //remark
                "A" //Part Grade
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String getCurrency(String compNo, String waers)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("       ISNULL((SELECT TO_NUMBER(description) FROM TACDUSRD WHERE cdusrm_id = (SELECT a.cdusrm_id FROM TACDUSRM a WHERE comp_no ='"+compNo+"' AND dir_type ='CURRENCY') AND cdusrd_no ='"+waers+"'), 1)   ");
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }
    
    public String checkPartType(String matnr) 
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT TOP 1      														");
        query.append("       CASE CHARINDEX('ERSA',wgbez,1) WHEN 1 THEN '101' ELSE '105' END	");
        query.append("  FROM TXERPPARTS 														");
        query.append(" WHERE LTRIM(RTRIM(matnr)) = '"+matnr+"'									");
        
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }

    public int insertTxErpIssSndGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.HEADER header,
            String erpisssndId, String ptisslistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissSndLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.RESULT result,
            String erpisssndId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissCanGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.HEADER header)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCAN                                               ");
        query.append("  (mjahr,       erpisscan_id,                                         ");
        query.append("   mblnr,       budat                                                 ");
        query.append("  )   VALUES                                                          ");
        query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
        query.append("   ?,           ?                                                     ");
        query.append("  )                                                                   ");


        objects = new Object[] {
                header.getMJAHR(),
                header.getMBLNR(),
                header.getBUDAT()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissCanLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.RESULT result,
            User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                result.getMJAHR(),
                result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissueGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                CommonUtil.convertDate(body.getBUDAT()),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissueLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpstkDayGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr,          peinh                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR(),
                body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpstkDayLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxpterpreclistGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY body,
            String compNo, String fcreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("      ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr            ");
        query.append("  AND a.mjahr = b.mjahr            ");
        query.append("  AND a.buzei = b.zeile    )       ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (                         ");
        query.append("          comp_no,fcreclist_id     ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins  ,peinh    ");
        query.append("         ,netwr  ,waers            ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?                ");
        query.append("         );                        ");
        
        Object[] objects = new Object[] {
                
                compNo,
                body.getMBLNR(),
                body.getMJAHR(),
                body.getZEILE(),
                body.getNAME1(),
                
                fcreclistId,
                body.getMBLNR(),
                body.getZEILE(),
                body.getLGORT(),
                body.getLIFNR(),
                body.getNAME1(),
                body.getBWART(),
                body.getBTEXT(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
//                "",
                body.getNETPR(),   //발주단가
                body.getEBELN(),
                body.getEBELP(),
                body.getBEDAT(),
                body.getBANFN(),
                body.getBNFPO(),
                body.getBADAT(),
                body.getAFNAM(),
                body.getMJAHR(),
                body.getMEINS(),
                body.getPEINH(),
                body.getNETWR(),
                body.getWAERS()
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void insertPtRecDetailGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY body,
            String compNo, String fcreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTFCRECLIST (                                   ");
        query.append("  comp_no,   fcreclist_id, fcreclist_no, fcreclist_status,    ");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,            ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,           ");
        query.append("  remark,    part_grade                                       ");
        query.append(") VALUES (                                                    ");
        query.append("  ?,         ?,             ?,            ?,                  ");
        query.append("  ?,         ISNULL((SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? ),(SELECT TOP 1 wcode_id FROM TAWAREHOUSE WHERE WH_TYPE='LEGACY' AND COMP_NO=? )),	");
        query.append("  (SELECT a.vendor_id FROM TAVENDOR a WHERE a.comp_no = ? AND a.vendor_no = ?),            ?,                                ");
        query.append("  (SELECT TOP 1 part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,                  ");
        query.append("  ?,         ?                                                ");
        query.append(")                                                             ");

        Object[] objects = new Object[] {
                compNo,
                fcreclistId,
                fcreclistId,
                "W",
                "",
                body.getLGORT(), //입고창고
                compNo,
                compNo,
                body.getLIFNR(),
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                "102".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량
                body.getNETPR(), // unitPrice
                body.getNETWR(), // totPrice
                "",  //remark
                "B" //part Grade
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertTxpterpreclistLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPTERPRECLISTLOG                                                ");
        query.append("  (cre_date,       PTERPRECLISTLOG_ID,                                    ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   I_BUDAT_F,      i_werks,                                               ");
        query.append("   i_lgort,        I_BUDAT_T,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPTERPRECLISTLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUDAT_F(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_BUDAT_T(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxErpIssSndBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER header,
            String erpisssndId, String ptisslistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSND                                       ");
        query.append("  (erpisssnd_id,       bwart,                                 ");
        query.append("   budat,              werks,                                 ");
        query.append("   lgort,              gsber,                                 ");
        query.append("   kostl,              matnr,                                 ");
        query.append("   menge,              meins,                                 ");
        query.append("   ptisslist_id                                               ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?,                 ?,                                      ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        objects = new Object[] {
                erpisssndId,
                header.getBWART(),
                header.getBUDAT(),
                header.getWERKS(),
                header.getLGORT(),
                header.getGSBER(),
                header.getKOSTL(),
                header.getMATNR(),
                header.getMENGE(),
                header.getMEINS(),
                ptisslistId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissSndLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.RESULT result,
            String erpisssndId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSSNDLOG                                        ");
        query.append("  (cre_date,       erpisssndlog_id,                               ");
        query.append("   cre_time,       send_by,                                       ");
        query.append("   mjahr,          mblnr,                                         ");
        query.append("   o_rtntyp,       o_rtnmsg,                                      ");
        query.append("   ERPISSSND_ID                                                   ");
        query.append("  )   VALUES                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSSND_ID,         ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                               ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?,              ?,                                             ");
        query.append("   ?                                                              ");
        query.append("  )                                                               ");


        objects = new Object[] {
                loginUser.getEmpId(),
                "",//result.getMJAHR(),
                "",//result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG(),
                erpisssndId
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void insertTxerpissCanBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER header)
    {
//      QuerySqlBuffer query = new QuerySqlBuffer();
//      Object[] objects = null;
//
//      query.append("INSERT INTO TXERPISSCAN                                               ");
//      query.append("  (mjahr,       erpisscan_id,                                         ");
//      query.append("   mblnr,       budat                                                 ");
//      query.append("  )   VALUES                                                          ");
//      query.append("  (?,           NEXT VALUE FOR SQAERPISSCAN_ID,                              ");
//      query.append("   ?,           ?                                                     ");
//      query.append("  )                                                                   ");
//
//
//      objects = new Object[] {
//              header.getMJAHR(),
//              header.getMBLNR(),
//              header.getBUDAT()
//      };
//          
//      return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissCanLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.RESULT result,
            User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSCANLOG                                                ");
        query.append("  (cre_date,       txerpisscanlog_id,                                     ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   mjahr,          mblnr,                                                 ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQATXERPISSCANLOG_ID,            ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                loginUser.getEmpId(),
                "",//result.getMJAHR(),
                "",//result.getMBLNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissueBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUE                                    ");
        query.append("  (rec_date,     erpissue_id,                             ");
        query.append("   bukrs,        werks,                                   ");
        query.append("   bwart,        mjahr,                                   ");
        query.append("   mblnr,        zeile,                                   ");
        query.append("   budat,        matnr,                                   ");
        query.append("   menge,        verpr,                                   ");
        query.append("   dmbtr,        meins,                                   ");
        query.append("   maktx                                                  ");
        query.append("  )   VALUES                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUE_ID,  ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?,              ?,                                     ");
        query.append("   ?                                                      ");
        query.append("  )                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getBWART(),
                body.getMJAHR(),
                body.getMBLNR(),
                body.getZEILE(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
                body.getVERPR(),
                body.getDMBTR(),
                body.getMEINS(),
                body.getMAKTX()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpissueLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPISSUELOG                                                         ");
        query.append("  (cre_date,       erpissuelog_id,                                                ");
        query.append("   cre_time,       send_by,                                                       ");
        query.append("   i_werks,        i_lgort,                                                       ");
        query.append("   o_rtntyp,       o_rtnmsg                                                       ");
        query.append("  )   VALUES                                                                      ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPISSUELOG_ID,                       ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                               ");
        query.append("   ?,              ?,                                                             ");
        query.append("   ?,              ?                                                              ");
        query.append("  )                                                                               ");


        objects = new Object[] {
                "",
                header.getI_WERKS(),
                header.getI_LGORT(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpstkDayBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.BODY body)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAY                                                   ");
        query.append("  (rec_date,       erpstkday_id,                                          ");
        query.append("   bukrs,          werks,                                                 ");
        query.append("   lgort,          matnr,                                                 ");
        query.append("   maktx,          groes,                                                 ");
        query.append("   labst,          meins,                                                 ");
        query.append("   verpr                                                  ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAY_ID,                 ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?                                                  ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                body.getBUKRS(),
                body.getWERKS(),
                body.getLGORT(),
                body.getMATNR(),
                body.getMAKTX(),
                body.getGROES(),
                body.getLABST(),
                body.getMEINS(),
                body.getVERPR()//,
                //body.getPEINH()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxerpstkDayLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.RESULT result)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPSTKDAYLOG                                                ");
        query.append("  (cre_date,       erpstkdaylog_id,                                       ");
        query.append("   cre_time,       send_by,                                               ");
        query.append("   i_bukrs,        i_werks,                                               ");
        query.append("   i_lgort,        i_matnr,                                               ");
        query.append("   o_rtntyp,       o_rtnmsg                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAERPSTKDAYLOG_ID,              ");
        query.append("   REPLACE(CONVERT(VARCHAR, GETDATE(), 108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                                      ");
        query.append("  )                                                                       ");

        objects = new Object[] {
                "",
                header.getI_BUKRS(),
                header.getI_WERKS(),
                header.getI_LGORT(),
                header.getI_MATNR(),
                result.getO_RTNTYP(),
                result.getO_RTNMSG()
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxpterpreclistBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY body,
            String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("MERGE INTO TXPTERPRECLIST a        ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  ? mblnr,         ");           
        query.append("                  ? mjahr,         "); 
        query.append("                  ? zeile,         ");
        query.append("                  ? name1          ");
        query.append("      ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.belnr = b.mblnr            ");
        query.append("  AND a.mjahr = b.mjahr            ");
        query.append("  AND a.buzei = b.zeile    )       ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("         a.name1 = b.name1         ");
        query.append("WHEN NOT MATCHED THEN              ");
        query.append("  INSERT (                         ");
        query.append("          comp_no,prreclist_id     ");
        query.append("         ,belnr  ,buzei  ,lgort    ");
        query.append("         ,lifnr  ,name1  ,bwart    ");
        query.append("         ,btext  ,budat  ,matnr    ");
        query.append("         ,menge  ,netpr  ,ebeln    ");
        query.append("         ,ebelp  ,bedat  ,banfn    ");
        query.append("         ,bnfpo  ,badat  ,afnam    ");
        query.append("         ,mjahr  ,meins  ,netwr    ");
        query.append("         ,waers            ");
        query.append("         )                         ");
        query.append("  VALUES (b.compNo,       ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?,      ?,      ?,       ");
        query.append("          ?                        ");
        query.append("         )                         ");
        
        Object[] objects = new Object[] {
                
                compNo,
                body.getMBLNR(),
                body.getMJAHR(),
                body.getZEILE(),
                body.getNAME1(),
                
                prreclistId,
                body.getMBLNR(),
                body.getZEILE(),
                body.getLGORT(),
                body.getLIFNR(),
                body.getNAME1(),
                body.getBWART(),
                body.getBTEXT(),
                body.getBUDAT(),
                body.getMATNR(),
                body.getMENGE(),
                body.getNETPR(),//발주단가
                body.getEBELN(),
                body.getEBELP(),
                body.getBEDAT(),
                body.getBANFN(),
                body.getBNFPO(),
                body.getBADAT(),
                body.getAFNAM(),
                body.getMJAHR(),
                body.getMEINS(),
                body.getNETWR(),
                body.getWAERS()  //통화
                
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public void insertPtRecDetailBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY body,
            String compNo, String prreclistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPTPRRECLIST (                               ");
        query.append("  comp_no,   prreclist_id, prreclist_no, prreclist_status,");
        query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,        ");
        query.append("  part_id,   rec_qty,      unit_price,   tot_price,       ");
        query.append("  inspector, remark,       part_grade                                       ");
        query.append(") VALUES (                                                ");
        query.append("  ?,         ?,             ?,            ?,              ");
        query.append("  ?,         (SELECT wcode_id FROM TAWAREHOUSE WHERE out_wcode = ? AND comp_no  =? ),             ?,            ?,              ");
        query.append("  (SELECT part_id FROM TAPARTS WHERE part_no = LTRIM(RTRIM(?)) AND comp_no = ?),         ?,             ?,            ?,              ");
        query.append("  (SELECT emp_id FROM TAEMP WHERE emp_no ='ADMIN'),         ?,        ?                                            ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
                compNo,
                prreclistId,
                prreclistId,
                "C",
                "",
                body.getLGORT(), //입고창고
                compNo,
                "",
                body.getBUDAT(),
                body.getMATNR(),
                compNo,
                //"67".equals(body.getBWART())?"-"+body.getMENGE():body.getMENGE(), //입고수량 (SLP 19:입고취소, ?:입고)
                body.getMENGE(), //Interface 값이 입고취소의 경우 -로 넘어옴. 그냥 입력.
                body.getNETPR(), // unitPrice
                body.getNETWR(), // totPrice
                "",  //remark
                "A" //Part Grade
        };
        
        this.getJdbcTemplate().update(query.toString(), objects);
    }
    
//    public int updatePtIssHist(BODY body)
//    {
//        QuerySqlBuffer query = new QuerySqlBuffer();
//
//        query.append("MERGE INTO TAPTISSHIST a             ");
//        query.append("USING(    SELECT                   ");                                                                 
//        query.append("                  ? compNo,        ");                                                                            
//        query.append("                  (SELECT c.wcode_id FROM TAWAREHOUSE c WHERE c.wcode_no = ? AND c.comp_no = ? ) wcodeId,  ");
//        query.append("                  ? binNo,         ");           
//        query.append("                  ? stockQty,      "); 
//        query.append("                  (SELECT c.part_id FROM TAPARTS c WHERE c.part_no = ? AND c.comp_no = ? ) partId,        ");
//        query.append("                  ? partNo,        "); 
//        query.append("                  ? partGrade      ");                                                                   
//        query.append("          FROM DUAL) b             ");
//        query.append("ON(   a.comp_no = b.compNo         ");
//        query.append("  AND a.part_id = b.partId         ");
//        query.append("  AND a.part_grade = b.partGrade   ");
//        query.append("  AND a.bin_no = b.binNo           ");
//        query.append("  AND a.wcode_id = b.wcodeId    )  ");
//        query.append("WHEN MATCHED THEN                  ");
//        query.append("  UPDATE SET                       ");  
//        query.append("              a.stock_qty = b.stockQty");
//        query.append("WHEN NOT MATCHED THEN                                         ");
//        query.append("  INSERT (a.comp_no,          a.wcode_id,        a.part_id    ");
//        query.append("          a.part_grade,       a.stock_qty,       a.bin_no     ");
//        query.append("         )                                                    ");
//        query.append("  VALUES (b.compNo,           b.wcodeId,         b.partId,    ");
//        query.append("          b.partGrade,        b.stockQty,        b.binNo      ");
//        query.append("         )                                                    ");
//        
//        Object[] objects = new Object[] {
//                
//                body.getBUKRS(),
//                body.getWERKS(),
//                body.getBUKRS()
//                
//        };
//        
//        return getJdbcTemplate().update(query.toString(), getObject(objects));
//    }
}