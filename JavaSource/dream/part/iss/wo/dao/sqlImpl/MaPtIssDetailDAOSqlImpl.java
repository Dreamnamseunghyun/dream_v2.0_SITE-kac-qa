package dream.part.iss.wo.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.part.iss.wo.dao.MaPtIssDetailDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY;

/**
 * 자재출고확정 - 상세 dao
 * 
 * @author ssong
 * @version $Id: MaPtIssDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 * @spring.bean id="maPtIssDetailDAOTarget"
 * @spring.txbn id="maPtIssDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtIssDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtIssDetailDAO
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
    public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                        			");
        query.append("        z.start_date startDate,                                    		");
        query.append("        z.description woDesc,                                      		");
        query.append("        z.wo_no woNo,                                              		");
        query.append("        y.wopart_id wopartId,                                             ");
        query.append("        y.wkor_id wkorId,                                          		");
        query.append("        dbo.SFACODE_TO_DESC(z.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"') woStatusDesc,");        
        query.append("        STUFF((SELECT ',' + b.description                 				");
        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b                           		");
        query.append("         WHERE a.equip_id = b.equip_id                             		");
        query.append("             AND a.comp_no = b.comp_no                                	");
        query.append("             AND a.comp_no = y.comp_no                                	");
        query.append("             AND a.wkor_id = y.wkor_id                         			");
        query.append("             FOR XML PATH('')), 1, 1, '') equipDesc,                      ");
        query.append("         STUFF((SELECT b.equip_id                                         ");
        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b                                  ");
        query.append("         WHERE a.equip_id = b.equip_id                                    ");
        query.append("             and a.comp_no = b.comp_no                                    ");
        query.append("             and a.comp_no = y.comp_no                                    ");
        query.append("             AND a.wkor_id = y.wkor_id                                    ");
        query.append("             FOR XML PATH('')),1,1,'' )  equipId,                         ");
        query.append("        STUFF((SELECT ',' + c.full_desc                            		");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c                    ");
        query.append("            WHERE a.comp_no = b.comp_no                                   ");
        query.append("                AND b.comp_no = c.comp_no                                 ");
        query.append("                AND a.equip_id = b.equip_id                               ");
        query.append("                AND b.eqloc_id = c.eqloc_id                               ");
        query.append("                AND a.wkor_id = y.wkor_id                                 ");
        query.append("                AND a.comp_no = y.comp_no                                 ");
        query.append("            FOR XML PATH('')), 1, 1, '') eqLocDesc,                  		");
        query.append("        y.part_id partId,                                          		");
        query.append("        (SELECT  a.part_no                                         		");
        query.append("         FROM  TAPARTS a                                           		");
        query.append("         WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) partNo,	");
        query.append("         (SELECT description+', '+ pt_size                       			");
        query.append("          FROM TAPARTS a                                           		");
        query.append("          WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) partDesc,	");
        query.append("        dbo.SFACODE_TO_DESC(y.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,                 ");
        query.append("        y.issue_qty issueQty,                                      		");
        query.append("        y.ptiss_status ptissStatus,                                		");
        query.append("        dbo.SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"') ptissStatusDesc,           ");
        query.append("       dbo.SFACODE_TO_DESC(y.ptiss_type,'PTISS_TYPE','SYS','','"+user.getLangId()+"') ptissTypeDesc,					");
        query.append("       y.erp_iss_no erpIssNo,                                      		");
        query.append("       y.erp_yyyy erpYyyy,                                         		");
        query.append("       y.ptisslist_id ptisslistId,                                 		");
        query.append("       y.part_grade partGrade,                                     		");
        query.append("       y.wcode_id wcodeId,                                         		");
        query.append("       y.budat,                                                    		");
        query.append("       y.comp_no compNo,                                           		");
        query.append("       (SELECT a.uom                                               		");
        query.append("        FROM TAPARTS a                                             		");
        query.append("        WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) uom, 		");
        query.append("       (SELECT a.wname                                             		");
        query.append("        FROM TAWAREHOUSE a                                         		");
        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) wname,	");
        query.append("       (SELECT a.wh_type                                           		");
        query.append("        FROM TAWAREHOUSE a                                         		");
        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) whType,	");
        query.append("       (SELECT a.out_wcode                                         		");
        query.append("        FROM TAWAREHOUSE a                                         		");
        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) outWcode,	");
        query.append("       (SELECT a.out_plant                                         		");
        query.append("        FROM TAWAREHOUSE a                                         		");
        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) outPlant,	");
        query.append("       ISNULL((SELECT a.stock_qty                                 		");
        query.append("        FROM TAPTSTOCK a                                          		");
        query.append("        WHERE a.part_id = y.part_id                               		");
        query.append("        AND a.part_grade = y.part_grade and a.comp_no =y.comp_no and a.wcode_id = y.wcode_id),0) stockQty             ");
        query.append("       (SELECT a.is_serial_part                                                             ");
        query.append("        FROM TAPARTS a                                                       ");
        query.append("        WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) isSerial          ");
        query.append("FROM (SELECT z.comp_no,z.start_date,z.description,z.wo_no,z.wo_status, x.ptisslist_id FROM TAWORKORDER z, TAWOPARTS x	");
        query.append("		 WHERE z.comp_no=x.comp_no AND z.wkor_id = x.wkor_id ) z RIGHT OUTER JOIN TAPTISSLIST y                   		");
        query.append("  	ON  z.ptisslist_id = y.ptisslist_id									");
        query.append("      AND z.comp_no  = y.comp_no                        			 		");
        query.append("WHERE 1=1										                     		");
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
        query.append("  (?,             ?,        						");
        query.append("   ?,             ?,                              ");
        query.append("   ?,             ?,        						");
        query.append("   ?,             ?,                   			");
        query.append("   ?,(SELECT ISNULL(last_price,0) FROM TAPARTS    ");
        query.append("      WHERE comp_no = ?                           ");
        query.append("        AND part_id = ?),                         ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS      ");
        query.append("    WHERE comp_no = ?                             ");
        query.append("      AND part_id = ?)*ISNULL(?,0), ?,            ");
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
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS  ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_id = ?),                       ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS  ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_id = ?)*ISNULL(?,0),           ");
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

        query.append("UPDATE TAWOPARTS SET            							");
        query.append("  part_id                 = ?,    						");
        query.append("  use_qty                 = ?,    						");
        query.append("  wcode_id                = ?,    						");
        query.append("  part_grade              = ?     						");
        query.append(" ,unit_price = (SELECT ISNULL(last_price,0)               ");
        query.append("                  FROM TAPARTS                            ");
        query.append("                  WHERE comp_no = x.comp_no               ");
        query.append("                    AND part_id = ?)                      ");
        query.append(", tot_price = ((SELECT ISNULL(last_price,0)               ");
        query.append("                  FROM TAPARTS                            ");
        query.append("                  WHERE comp_no = x.comp_no               ");
        query.append("                    AND part_id = ?)*ISNULL(use_qty,0))	");
        query.append("FROM TAWOPARTS x          								");
        query.append("WHERE wopart_id       = ?         						");
        query.append("  AND comp_no         = ?         						");
        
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
        query.append("SELECT comp_no,       ?,                     				");
        query.append("       'C',  	  		STOCK',     		null,            ");
        query.append("       ?,       		?,          CONVERT(VARCHAR, GETDATE(), 112),   ");
        query.append("       x.part_id,     ?,          ?,         				");
        query.append("       x.last_price,  CONVERT(FLOAT, ISNULL(?, 0))*CONVERT(FLOAT,ISNULL(x.last_price, 0)) ");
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
        query.append("       x.last_price,   CONVERT(FLOAT, ISNULL(?, 0))*CONVERT(FLOAT, ISNULL(x.last_price, 0)) totPrice  ");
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
        query.append("       ) b             			 ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.part_id = b.partId         ");
        query.append("  AND a.part_grade = b.partGrade   ");
        query.append("  AND a.bin_no = b.binNo           ");
        query.append("  AND a.wcode_id = b.wcodeId    )  ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("              a.stock_qty = b.stockQty						");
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
        query.append("  budat                     = ?,              ");
        query.append("  issue_by                  = ?               ");
        query.append("WHERE ptisslist_id          = ?               ");

        
        Object[] objects = new Object[] {

                maPtIssDetailDTO.getPtissStatus(),
                loginUser.getDeptId(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getErpIssNo(),
                maPtIssDetailDTO.getErpYyyy(),
                maPtIssDetailDTO.getBudat(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getPtisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertPtIssHist(MaPtIssDetailDTO maPtIssDetailDTO, String ptisshistId, String ptissMode)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO  TAPTISSHIST                                          ");
        query.append("(comp_no,             ptisshist_id,       ptiss_mode,             ");
        query.append(" ptiss_type,          isslist_id,         dept_id,                ");
        query.append(" wcode_id,            iss_date,           part_id,                ");
        query.append(" iss_qty,             unit_price,         tot_price,  part_grade) ");
        query.append("SELECT x.comp_no                                                  ");
        query.append("      ,?                                                          ");
        query.append("      ,?                                                          ");
        query.append("      ,'WOISS'                                                    ");
        query.append("      ,(SELECT ptisslist_id                                       ");
        query.append("          FROM TAPTISSLIST                                        ");
        query.append("          WHERE comp_no = x.comp_no                               ");
        query.append("            AND wopart_id = x.wopart_id                           ");
        query.append("       )                              							");
        query.append("      ,'"+maPtIssDetailDTO.getIssueDept()+"'                      ");
        query.append("      ,ISNULL(x.wcode_id,0)                                          ");
        query.append("      ,CONVERT(VARCHAR, GETDATE(), 112)                                ");
        query.append("      ,x.part_id                                                  ");
        query.append("      ,ISNULL(x.use_qty,0)                                           ");
        query.append("      ,(SELECT ISNULL(last_price,0) FROM TAPARTS                     ");
        query.append("        WHERE comp_no = x.comp_no AND part_id = x.part_id)        ");
        query.append("      ,ISNULL(x.use_qty,0)*(SELECT ISNULL(last_price,0) FROM TAPARTS    ");
        query.append("        WHERE comp_no = x.comp_no AND part_id = x.part_id)        ");
        query.append("      ,part_grade                                                 ");
        query.append("FROM TAWOPARTS x                                                  ");
        query.append("WHERE comp_no         = ?                                         ");
//        query.append("  AND wkor_id         = ?                                         ");
        query.append("  AND wopart_id       = ?                                         ");
        Object[] objects = new Object[] {
                ptisshistId,
                ptissMode,
                maPtIssDetailDTO.getCompNo(),
//                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getWopartId()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    public int updateIssDate(MaPtIssDetailDTO maPtIssDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPARTS SET last_iss_date = CONVERT(VARCHAR, GETDATE(), 112)     ");
    	query.append("WHERE comp_no         = ?                                          ");
    	query.append("  AND part_id       = ?                                            ");
    	Object[] objects = new Object[] {
    			maPtIssDetailDTO.getCompNo(),
    			maPtIssDetailDTO.getPartId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }

    public void execSP_PT_OUTSTOCK(MaPtIssDetailDTO maPtIssDetailDTO, String ptisshistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("EXEC dbo.SP_PT_OUTSTOCK                                        ");
        query.append("                  '"+maPtIssDetailDTO.getCompNo()+"'           ");
        query.append("                 ,"+ptisshistId+"                              ");
        query.append("                 ;                                             ");
    
        this.getJdbcTemplate().execute(query.toString());
    }

    public String[] getErpWcode(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       x.out_wcode outWcode,                              ");
        query.append("       x.out_plant outPlant,                              ");
        query.append("       x.gsber,                                           "); //사업영역
        query.append("       x.bwat                                             "); //이동유형
        query.append("FROM   TAWAREHOUSE x                                      ");
        query.append("WHERE  1 = 1                                              ");
        query.getAndQuery("wcode_id", maPtIssDetailDTO.getWcodeId());
        
        List resultList =  getJdbcTemplate().queryForList(query.toString());
        
        return QuerySqlBuffer.singleRowToStringArray(resultList);

    }

    
    /**
     * 코스트 센터 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String findClnList(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT TOP 1                                          ");
        query.append("       (SELECT a.ctctr_no                             ");
        query.append("         FROM  TACTCTR a                              ");
        query.append("         WHERE a.ctctr_id = z.ctctr_id) ctctrNo       ");
        query.append("FROM   TAWOEQUIP x, TAEQUIPMENT y, TAEQLOC z          ");
        query.append("WHERE x.equip_id = y.equip_id                         ");
        query.append("  AND z.eqloc_id = y.eqloc_id                         ");
        query.getAndQuery("x.wkor_id", maPtIssDetailDTO.getWkorId());
        query.append("  AND z.ctctr_id IS NOT NULL                          ");
        
        List resultList =  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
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
    public String validSerialCount(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*) serialCount                               ");
        query.append("FROM   TAPTISSLIST_SERIAL x                             ");
        query.append("WHERE  comp_no      = '"+maPtIssDetailDTO.getCompNo()+"'  ");
        query.append("  AND  ptisslist_id = '"+maPtIssDetailDTO.getPtisslistId()+"'  ");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }

    /*
     * 해당 출고에서 순환자재의 equip_id를 가지고 온다.
     * 
     */
    public List serialUnit(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("      x.equip_id     EQUIPID                                           ");
        query.append("from  TAPTISSLIST_SERIAL x ,TAPTISSLIST y                              ");
        query.append("where 1=1                                                              ");
        query.append("AND x.ptisslist_id=y.ptisslist_id                                      ");
        query.append("  AND  y.ptisslist_id = '"+maPtIssDetailDTO.getPtisslistId()+"'        ");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /*
     * 그와 동시에 이 설비에 연결되어있는 창고id를 비워준다.
     * 
     */
    public int eqUpdateIss(MaPtIssDetailDTO maPtIssDetailDTO, String equipId)
    {
        QuerySqlBuffer query= new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("UPDATE TAEQUIPMENT SET                            ");
        query.append("       eq_status=        'R'                     ");
        query.append("WHERE equip_id=           ?                       ");
        
        objects = new Object[] {
                        equipId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    /*
     * 그와 동시에 이 설비에 연결되어있는 창고id를 비워준다.
     * 
     */
    public int eqUpdateIssWc(String equipId)
    {
        QuerySqlBuffer query= new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("UPDATE TAEQDEVICE SET                            ");
        query.append("        wcode_id=         ''                       ");
        query.append("WHERE  equip_id=           ?                       ");
        
        objects = new Object[] {
                equipId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    /*
     * 이건 wkordId가 존재 하지 않을 때.
     */
    public int pequipStatus(String equipId)
    {
        QuerySqlBuffer query= new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("UPDATE TAEQUIPMENT SET                            ");
        query.append("        p_equip_id=       ''                       ");
        query.append("       ,eq_status=        'S'                     ");
        query.append("WHERE equip_id=           ?                       ");
        
        objects = new Object[] {
                    equipId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    /*
     * 순환자재의 P_equip_id '' 설정하고 eq_status는 예비설비S로 설정
     */
    public int eqCancleIss(MaPtIssDetailDTO maPtIssDetailDTO,String equipId)
    {
        QuerySqlBuffer query= new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("UPDATE TAEQUIPMENT SET                            ");
        query.append("        p_equip_id=       ''                       ");
        query.append("       ,eq_status=        'S'                     ");
        query.append("WHERE comp_no=            ?                       ");
        query.append("  AND equip_id=           ?                       ");
        
        objects = new Object[] {
                    maPtIssDetailDTO.getCompNo()
                    ,equipId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    

    /*
     * 그와 동시에 이 설비에 연결되어있는 창고id를 다시설정.
     * 
     */
    public int eqCancleIssWc(MaPtIssDetailDTO maPtIssDetailDTO,String equipId)
    {
        QuerySqlBuffer query= new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("UPDATE TAEQDEVICE SET                              ");
        query.append("        wcode_id=          ?                       ");
        query.append("WHERE comp_no=            ?                       ");
        query.append("  AND equip_id=           ?                       ");
        
        objects = new Object[] {
                 maPtIssDetailDTO.getWcodeId()
                ,maPtIssDetailDTO.getCompNo()
                ,equipId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    /*
     * 부품 변경 후에 그 부품과 serialNo가 알맞게 맵핑되어 있는지 확인.
     */
    public int serialPartDelete(MaPtIssDetailDTO maPtIssDetailDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE TAPTISSLIST_SERIAL x                                             ");
        query.append("WHERE x.ptisslist_serial_id NOT IN (SELECT                              ");
        query.append("                                    y.ptisslist_id                      ");
        query.append("                                    FROM TAPTISSLIST_SERIAL y           ");
        query.append("                                    WHERE y.ptisslist_id='"+maPtIssDetailDTO.getPtisslistId()+"'          ");
        query.append("                                    AND     y.part_id='"+maPtIssDetailDTO.getPartId()+"'            ");
        query.append("                                    )                                   ");
        query.append("AND x.ptisslist_id='"+maPtIssDetailDTO.getPtisslistId()+"'                                                ");

        rtnValue = this.getJdbcTemplate().update(query.toString());
        return rtnValue;
        
    }
    
    public int eqHistory(MaPtIssDetailDTO maPtIssDetailDTO,User user,String equipId,String status)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects=null;
        
        query.append("INSERT INTO TAEQHISTORY(          ");
        query.append("       comp_no   ,eqhistory_id             ");
        query.append("       ,item_no   ,serial_no   ,wkor_id          ");
        query.append("       ,pminslist_id   ,ptrepairlist_id   ,description          ");
        query.append("       ,eq_status   ,wo_type   ,wkor_date          ");
        query.append("       ,tot_amt   ,start_date   ,start_time          ");
        query.append("       ,end_date   ,end_time   ,work_time          ");
        query.append("       ,dept_id   ,wkctr_id   ,emp_id          ");
        query.append("       ,perform           ");
        query.append(")VALUES(          ");
        query.append("        ?         ,SQAEQHISTORY_ID.NEXTVAL   ");
        query.append("        ,(SELECT item_no                                        ");
        query.append("         FROM TAEQUIPMENT                                      ");
        query.append("         WHERE equip_id= ? AND comp_no= ?)                                    ");
        query.append("        ,?                                   ");//serialNo
        query.append("        ,?                                     ");//wkor_id
        query.append("        ,''                                     ");//pminslist_id
        query.append("        ,''                                         ");//ptrepairlist
        query.append("        ,NVL((SELECT description FROM TAWORKORDER WHERE comp_no= ? AND wkor_id= ? ),'')  ");//작업명
        query.append("       ,?                                       ");//설비상태
        query.append("       ,NVL((SELECT wo_type                     ");
        query.append("       FROM TAWORKORDER                 ");
        query.append("       WHERE comp_no=? AND wkor_id=    ?),'')                 ");//작업종류
        query.append("       ,''                                     ");//작업일자
        query.append("       ,''                                      ");//총작업금액
        query.append("       ,''                                     ");//from작업일자
        query.append("       ,''                                     ");//from 작업시간
        query.append("       ,''                                     ");//to작업일자
        query.append("       ,''                                     ");//to작업시간
        query.append("       ,''                                     ");//=작업시간
        query.append("       ,?                                      ");//부서
        query.append("       ,''                                     ");//워크센터
        query.append("       ,?                                       ");//emp
        query.append("       ,NVL((SELECT                            ");
        query.append("           perform                             ");
        query.append("           FROM TAWORKORDER                    ");
        query.append("           WHERE comp_no=? AND wkor_id= ? ),'')              ");
        query.append(")                                              ");

        
        objects = new Object[] {
                maPtIssDetailDTO.getCompNo()//
                ,equipId//itemNo
                ,maPtIssDetailDTO.getCompNo()
                ,maPtIssDetailDTO.getSerialNo()//
                ,maPtIssDetailDTO.getWkorId()//eqstatus
                //pminslist_id
                ,maPtIssDetailDTO.getCompNo()
                ,maPtIssDetailDTO.getWkorId()//작업명
                ,status//설비상태
                ,maPtIssDetailDTO.getCompNo()
                ,maPtIssDetailDTO.getWkorId()//작업종류
                //작업일자
                //from작업일자
                //작업시간
                //to작업일자
                //to작업시간
                //작업시간
                ,user.getDeptId()//
                //워크센터Id
                ,user.getEmpId()//
                ,maPtIssDetailDTO.getCompNo()
                ,maPtIssDetailDTO.getWkorId()//
       };
        return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public String getStockInfo(MaPtIssDetailDTO maPtIssDetailDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateResult(String ptisslistSerialId, String issNo,
			String issYyyy, String budat) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String[] getErpWcode(String wcodeId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateSerialStatus(String ptisslistSerialId, String issStatus) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateNormalStatus(String ptisslistId, String string) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateRecycleStatus(String recptisslistId, String string) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateTotalStatus(String ptisslistId, String string) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updatePtStock(String sPartId, String wcodeId, String charg,
			String string) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int insertTaptprList(MaPtIssDetailDTO maPtIssDetailDTO, String ptprlistId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int insertTaptprItem(MaPtIssDetailDTO maPtIssDetailDTO, String ptpritemId, String ptprlistId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
}