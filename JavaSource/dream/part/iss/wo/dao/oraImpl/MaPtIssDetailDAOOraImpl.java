package dream.part.iss.wo.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.iss.wo.dao.MaPtIssDetailDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.pur.buy.dto.MaPtBuyReqDetailDTO;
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
public class MaPtIssDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtIssDetailDAO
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
        QueryBuffer query = new QueryBuffer();
        
//        query.append("SELECT                                                        		     ");
//        query.append("        z.start_date startDate,                                            ");
//        query.append("        z.description woDesc,                                              ");
//        query.append("        z.wo_no woNo,                                                      ");
//        query.append("        y.wopart_id wopartId,                                              ");
//        query.append("        y.wkor_id wkorId,                                                  ");
//        query.append("        SFACODE_TO_DESC(z.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"') woStatusDesc,");        
//        query.append("        (SELECT TO_CHAR(wm_concat(b.description))                          ");
//        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b                                   ");
//        query.append("         WHERE a.equip_id = b.equip_id                                     ");
//        query.append("             and a.comp_no = b.comp_no                                     ");
//        query.append("             and a.comp_no = y.comp_no                                     ");
//        query.append("             AND a.wkor_id = y.wkor_id) equipDesc,                         ");
//        query.append("         (SELECT b.equip_id                                                ");
//        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b                                   ");
//        query.append("         WHERE a.equip_id = b.equip_id                                     ");
//        query.append("             and a.comp_no = b.comp_no                                     ");
//        query.append("             and a.comp_no = y.comp_no                                     ");
//        query.append("             AND a.wkor_id = y.wkor_id) equipId,                           ");
//        query.append("        (SELECT TO_CHAR(WM_CONCAT(c.full_desc))                            ");
//        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c                     ");
//        query.append("            WHERE a.comp_no = b.comp_no                                    ");
//        query.append("                AND b.comp_no = c.comp_no                                  ");
//        query.append("                AND a.equip_id = b.equip_id                                ");
//        query.append("                AND b.eqloc_id = c.eqloc_id                                ");
//        query.append("                AND a.wkor_id = y.wkor_id                                  ");
//        query.append("                AND a.comp_no = y.comp_no                                  ");
//        query.append("            GROUP BY a.comp_no, a.wkor_id    ) eqLocDesc,                  ");
//        query.append("        y.part_id partId,                                          ");
//        query.append("        (SELECT  a.part_no                                         ");
//        query.append("         FROM  TAPARTS a                                           ");
//        query.append("         WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) partNo,                      ");
//        query.append("         (SELECT description||', '|| pt_size                       ");
//        query.append("          FROM TAPARTS a                                           ");
//        query.append("          WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) partDesc,                   ");
//        query.append("        SFACODE_TO_DESC(y.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,                      ");
//        query.append("        y.issue_qty issueQty,                                      ");
//        query.append("        y.ptiss_status ptissStatus,                                ");
//        query.append("        SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"') ptissStatusDesc,                ");
//        query.append("       SFACODE_TO_DESC(y.ptiss_type,'PTISS_TYPE','SYS','','"+user.getLangId()+"') ptissTypeDesc,                       ");
//        query.append("       y.erp_iss_no erpIssNo,                                      ");
//        query.append("       y.erp_yyyy erpYyyy,                                         ");
//        query.append("       y.ptisslist_id ptisslistId,                                 ");
//        query.append("       y.part_grade partGrade,                                     ");
//        query.append("       y.wcode_id wcodeId,                                         ");
//        query.append("       y.budat,                                                    ");
//        query.append("       y.comp_no compNo,                                           ");
//        query.append("       y.bwart_code bwartCode,                               	     ");
//        query.append("       y.iss_status issStatus,                               	     ");
//        query.append("       y.charg,                                           	     ");
//        query.append("       y.charg chargDesc,                                    	     ");
//        query.append("        SFACODE_TO_DESC(y.bwart_code,'BWART_CODE','SYS','','"+user.getLangId()+"') bwartCodeDesc,  ");
//        query.append("       (SELECT a.uom                                               ");
//        query.append("        FROM TAPARTS a                                             ");
//        query.append("        WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) uom,                          ");
//        query.append("       (SELECT a.wname                                             ");
//        query.append("        FROM TAWAREHOUSE a                                         ");
//        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) wname,                      ");
//        query.append("       (SELECT a.wh_type                                           ");
//        query.append("        FROM TAWAREHOUSE a                                         ");
//        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) whType,                     ");
//        query.append("       (SELECT a.out_wcode                                         ");
//        query.append("        FROM TAWAREHOUSE a                                         ");
//        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) outWcode,                   ");
//        query.append("       (SELECT a.out_plant                                         ");
//        query.append("        FROM TAWAREHOUSE a                                         ");
//        query.append("        WHERE a.wcode_id = y.wcode_id and a.comp_no =y.comp_no) outPlant,                   ");
//        query.append("       NVL((SELECT a.stock_qty                                     ");
//        query.append("        FROM TAPTSTOCK a                                           ");
//        query.append("        WHERE a.part_id = y.part_id                                ");
//        query.append("        AND a.part_grade = y.part_grade and a.comp_no =y.comp_no and a.wcode_id = y.wcode_id AND a.charg = y.charg),0) stockQty,               ");
//        query.append("       (SELECT a.is_serial_part                                                             ");
//        query.append("        FROM TAPARTS a                                                       ");
//        query.append("        WHERE a.part_id = y.part_id and a.comp_no =y.comp_no) isSerial          ");
//        query.append("FROM (select z.comp_no,z.start_date,z.description,z.wo_no,z.wo_status, x.ptisslist_id from   TAWORKORDER z, TAWOPARTS x                   ");
//        query.append("WHERE  z.comp_no=x.comp_no and z.wkor_id = x.wkor_id )  z, TAPTISSLIST y                   ");
//        query.append("  where  z.ptisslist_id(+) = y.ptisslist_id                        ");
//        query.append("         and z.comp_no (+) = y.comp_no                        ");
//        
        query.append("SELECT                                                                     		");
        query.append("        d.start_date startDate,                                            		");
        query.append("        d.description woDesc,                                              		");
        query.append("        d.wo_no woNo,                                                      		");
        query.append("        x.wopart_id wopartId,                                              		");
        query.append("        d.wkor_id wkorId,                                                  		");
        query.append("        SFACODE_TO_DESC(d.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"') woStatusDesc,		");
        query.append("        (SELECT TO_CHAR(wm_concat(b.description))                          		");
        query.append("         FROM   TAWOEQUIP A, TAEQUIPMENT b                                   		");
        query.append("         WHERE  A.equip_id = b.equip_id                                     		");
        query.append("           AND  A.comp_no = b.comp_no                                     		");
        query.append("           AND  A.comp_no = y.comp_no                                     		");
        query.append("           AND  A.wkor_id = y.wkor_id) equipDesc,                         		");
        query.append("        (SELECT b.equip_id                                                		");
        query.append("         FROM   TAWOEQUIP A, TAEQUIPMENT b                                   		");
        query.append("         WHERE  A.equip_id = b.equip_id                                     		");
        query.append("           AND  A.comp_no = b.comp_no                                     		");
        query.append("           AND  A.comp_no = y.comp_no                                     		");
        query.append("           AND  A.wkor_id = y.wkor_id) equipId,                           		");
        query.append("        (SELECT c.full_desc                            							");
        query.append("         FROM   TAEQLOC c                     									");
        query.append("         WHERE  1= 1                              								");
        query.append("           AND  y.eqloc_id = c.eqloc_id                                      		");
        query.append("           AND  y.comp_no = c.comp_no ) eqLocDesc,       					");
        query.append("        y.eqloc_id eqlocId,           									");
        query.append("        y.part_id partId,                                          		");
        query.append("        A.part_no partNo,                      							");
        query.append("        A.description||', '|| A.pt_size    partDesc,                      ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = A.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = A.part_id)      ");
        query.append("       )              AS parentPart,                           ");
        query.append("        SFACODE_TO_DESC(y.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,                      		");
        query.append("        y.issue_qty issueQty,                                      		");
        query.append("        y.ptiss_status ptissStatus,                                		");
        query.append("        SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"') ptissStatusDesc,                		");
        query.append("        SFACODE_TO_DESC(y.ptiss_type,'PTISS_TYPE','SYS','','"+user.getLangId()+"') ptissTypeDesc,                       		");
        query.append("        y.erp_iss_no erpIssNo,                                      		");
        query.append("        y.erp_yyyy erpYyyy,                                         		");
        query.append("        y.ptisslist_id ptisslistId,                                 		");
        query.append("        y.part_grade partGrade,                                     		");
        query.append("        y.wcode_id wcodeId,                                         		");
        query.append("        y.budat,                                                    		");
        query.append("        y.comp_no compNo,                                           		");
        query.append("        y.bwart_code bwartCode,                                        	");
        query.append("        y.iss_status issStatus,                                        	");
        query.append("        y.charg,                                                    		");
        query.append("        y.charg chargDesc,                                             	");
        query.append("        SFACODE_TO_DESC(y.bwart_code,'BWART_CODE','SYS','','"+user.getLangId()+"') bwartCodeDesc,  		");
        query.append("        A.uom,                                                            ");
        query.append("        c.wname wname,                      								");
        query.append("        c.wh_type  whType,                     							");
        query.append("        c.out_wcode  outWcode,                   							");
        query.append("        c.out_plant  outPlant,                   							");
        query.append("        NVL((SELECT A.stock_qty                                     		");
        query.append("             FROM   TAPTSTOCK A                                           ");
        query.append("             WHERE  A.part_id = y.part_id                                	");
        query.append("               AND  A.part_grade = y.part_grade AND A.comp_no =y.comp_no AND A.wcode_id = y.wcode_id AND A.charg = y.charg),0) stockQty,               		");
        query.append("        A.is_serial_part   isSerial          								");
        query.append("FROM TAPTISSLIST y INNER JOIN TAPARTS A ON y.part_id = A.part_id AND y.comp_no = A.comp_no		");
        query.append("         LEFT OUTER JOIN TAWAREHOUSE c ON y.wcode_id = c.wcode_id AND y.comp_no = c.comp_no		");
        query.append("         LEFT OUTER JOIN TAWOPARTS x ON x.ptisslist_id = y.ptisslist_id	");
        query.append("         LEFT OUTER JOIN TAWORKORDER d ON x.wkor_id = d.wkor_id			");
        query.append("WHERE 1= 1																");
        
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
    	QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAPTISSLIST                           ");
        query.append("  (comp_no,       ptisslist_id,                   ");
        query.append("   wopart_id,     wkor_id,                        ");
        query.append("   wcode_id,      part_grade,                     ");
        query.append("   issue_date,    part_id,                        ");
        query.append("   issue_qty,     unit_price,                     ");
        query.append("   tot_price,     ptiss_status,                   ");
        query.append("   issue_dept,    issue_by,                       ");
        query.append("   rec_by,        ptiss_type,                     ");
        query.append("   charg,         bwart_code,                     ");
        query.append("   eqloc_id                      					");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?,        						");
        query.append("   ?,             ?,                              ");
        query.append("   ?,             ?,        						");
        query.append("   ?,             ?,                   ");
        query.append("   ?,(SELECT NVL(last_price,0) FROM TAPARTS       ");
        query.append("      WHERE comp_no = ?                           ");
        query.append("        AND part_id = ?),                         ");
        query.append("   (SELECT NVL(last_price,0) FROM TAPARTS         ");
        query.append("    WHERE comp_no = ?                             ");
        query.append("      AND part_id = ?)*NVL(?,0), ?,               ");
        query.append("   (SELECT a.dept_id FROM TAEMP a WHERE a.emp_id = ? AND a.comp_no = ?), ?,");
        query.append("   ?,             ?,                              ");
        query.append("   ?,             ?,                              ");
        query.append("   ?				                                ");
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
                "",
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getBwartCode(),
                maPtIssDetailDTO.getEqlocId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAWOPARTS                         ");
        query.append("  (comp_no,       wopart_id,                  ");
        query.append("   wkor_id,       part_id,                    ");
        query.append("   wcode_id,      use_qty,                    ");
        query.append("   unit_price,    tot_price,                  ");
        query.append("   remark,        part_grade,                 ");
        query.append("   ptisslist_id,  charg                       ");
        query.append("  )   VALUES                                  ");
        query.append("  (?,             ?,                          ");
        query.append("   ?,             ?,                          ");
        query.append("   ?,             ?,                          ");
        
        query.append("	(SELECT NVL(unit_price,0)                              				");
        query.append("	   FROM TAPTSTOCK                                      				");
        query.append("	  WHERE comp_no = ?                          						");
        query.append("	 	AND part_id = ? 												");
        query.append("		AND charg = DECODE(?, '',(SELECT b.charg 						");
        query.append("                                	FROM TAPTISSLIST_SERIAL A 			");
        query.append("									INNER JOIN TAPTSERNR b  			");
    	query.append("                                  	ON A.comp_no = b.comp_no  		");
    	query.append("                                      AND A.part_id = b.part_id  		");
    	query.append("                                   	AND A.serial_no = b.sernr		");
        query.append("                                 WHERE A.comp_no = ?  				");
        query.append("                                   AND A.ptisslist_id = ?  			");
        query.append("                                   AND A.part_id = ?) 				");
        query.append("                               ,?)                                	");
        query.append("		AND wcode_id = DECODE(?, '', (SELECT b.wcode_id  				");
        query.append("                                      FROM TAPTISSLIST_SERIAL A 		");
        query.append("                                      INNER JOIN TAPTSERNR b  		");
    	query.append("                                      	ON A.comp_no = b.comp_no  	");
    	query.append("                                          AND A.part_id = b.part_id  	");
    	query.append("                                          AND A.serial_no = b.sernr	");
        query.append("                                     WHERE A.comp_no = ?  			");
        query.append("                                       AND A.ptisslist_id = ?  		");
        query.append("                                       AND A.part_id = ?) 			");
        query.append("                                  , ?) 	 							");
        query.append("   ), 																");
        
        query.append("	(SELECT NVL(unit_price,0)                              				");
        query.append("	   FROM TAPTSTOCK                                      				");
        query.append("	  WHERE comp_no = ?                          						");
        query.append("	 	AND part_id = ? 												");
        query.append("		AND charg = DECODE(?, '',(SELECT b.charg 						");
        query.append("                                	FROM TAPTISSLIST_SERIAL A 			");
        query.append("									INNER JOIN TAPTSERNR b  			");
    	query.append("                                  	ON A.comp_no = b.comp_no  		");
    	query.append("                                      AND A.part_id = b.part_id  		");
    	query.append("                                   	AND A.serial_no = b.sernr		");
        query.append("                                 WHERE A.comp_no = ?  				");
        query.append("                                   AND A.ptisslist_id = ?  			");
        query.append("                                   AND A.part_id = ?) 				");
        query.append("                               ,?)                                	");
        query.append("		AND wcode_id = DECODE(?, '', (SELECT b.wcode_id  				");
        query.append("                                      FROM TAPTISSLIST_SERIAL A 		");
        query.append("                                      INNER JOIN TAPTSERNR b  		");
    	query.append("                                      	ON A.comp_no = b.comp_no  	");
    	query.append("                                          AND A.part_id = b.part_id  	");
    	query.append("                                          AND A.serial_no = b.sernr	");
        query.append("                                     WHERE A.comp_no = ?  			");
        query.append("                                       AND A.ptisslist_id = ?  		");
        query.append("                                       AND A.part_id = ?) 			");
        query.append("                                  , ?) 	 							");
        query.append("   )*NVL(?,0), 														");

        query.append("   ?,             ?,                          ");
        query.append("   ?,             ?                           ");
        query.append("  )                                           ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getIssueQty(),
                
                // unit_price
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                
                // total_price
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getIssueQty(),
                
                "",
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getCharg()
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateWoPart(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAWOPARTS x SET            ");
        query.append("  part_id                 = ?,    ");
        query.append("  use_qty                 = ?,    ");
        query.append("  wcode_id                = ?,    ");
        query.append("  charg                   = ?,    ");
        query.append("  part_grade              = ?     ");
        
        query.append(",unit_price = (SELECT NVL(unit_price,0)                              				");
        query.append("	               FROM TAPTSTOCK                                      				");
        query.append("	              WHERE comp_no = x.comp_no                    						");
        query.append("	             	AND part_id = x.part_id											");
        query.append("	            	AND charg = DECODE(?, '',(SELECT b.charg 						");
        query.append("                                            	FROM TAPTISSLIST_SERIAL A 			");
        query.append("	            								INNER JOIN TAPTSERNR b  			");
    	query.append("                                              	ON A.comp_no = b.comp_no  		");
    	query.append("                                                  AND A.part_id = b.part_id  		");
    	query.append("                                               	AND A.serial_no = b.sernr		");
        query.append("                                             WHERE A.comp_no = x.comp_no  		");
        query.append("                                               AND A.ptisslist_id = ?  			");
        query.append("                                               AND A.part_id = x.part_id) 		");
        query.append("                                           ,?)                                	");
        query.append("	            	AND wcode_id = DECODE(?, '', (SELECT b.wcode_id  				");
        query.append("                                                  FROM TAPTISSLIST_SERIAL A 		");
        query.append("                                                  INNER JOIN TAPTSERNR b  		");
    	query.append("                                                  	ON A.comp_no = b.comp_no  	");
    	query.append("                                                      AND A.part_id = b.part_id  	");
    	query.append("                                                      AND A.serial_no = b.sernr	");
        query.append("                                                 WHERE A.comp_no = x.comp_no  	");
        query.append("                                                   AND A.ptisslist_id = ?  		");
        query.append("                                                   AND A.part_id = x.part_id) 	");
        query.append("                                              , ?))								");
        
        query.append(", tot_price = (SELECT NVL(unit_price,0)                              				");
        query.append("	               FROM TAPTSTOCK                                      				");
        query.append("	              WHERE comp_no = x.comp_no                          				");
        query.append("	             	AND part_id = x.part_id											");
        query.append("	            	AND charg = DECODE(?, '',(SELECT b.charg 						");
        query.append("                                            	FROM TAPTISSLIST_SERIAL A 			");
        query.append("	            								INNER JOIN TAPTSERNR b  			");
    	query.append("                                              	ON A.comp_no = b.comp_no  		");
    	query.append("                                                  AND A.part_id = b.part_id  		");
    	query.append("                                               	AND A.serial_no = b.sernr		");
        query.append("                                             WHERE A.comp_no = x.comp_no  		");
        query.append("                                               AND A.ptisslist_id = ?  			");
        query.append("                                               AND A.part_id = x.part_id) 		");
        query.append("                                           ,?)                                	");
        query.append("	            	AND wcode_id = DECODE(?, '', (SELECT b.wcode_id  				");
        query.append("                                                  FROM TAPTISSLIST_SERIAL A 		");
        query.append("                                                  INNER JOIN TAPTSERNR b  		");
    	query.append("                                                  	ON A.comp_no = b.comp_no  	");
    	query.append("                                                      AND A.part_id = b.part_id  	");
    	query.append("                                                      AND A.serial_no = b.sernr	");
        query.append("                                                 WHERE A.comp_no = x.comp_no		");
        query.append("                                                   AND A.ptisslist_id = ?  		");
        query.append("                                                   AND A.part_id = x.part_id) 	");
        query.append("                                              , ?) 	 							");
        query.append("               )*NVL(?,0) 														");
        
        query.append("WHERE wopart_id       = ?         ");
        query.append("  AND comp_no         = ?         ");
        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getPartGrade(),
                
                // unit_price
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getWcodeId(),
                
                // total_price
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPtisslistId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getIssueQty(),
                
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getCompNo()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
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
    	QueryBuffer query = new QueryBuffer();
    	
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
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();
        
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
        
        return this.getJdbcTemplate().update(query.toString(), objects);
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
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*)                                           ");
        query.append("FROM   TAPTSTOCK x                                        ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getPartGrade()+"' ");
        query.append("  AND  charg = '"+maPtIssDetailDTO.getCharg()+"' ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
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
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT stock_qty                                          ");
        query.append("FROM   TAPTSTOCK x                                        ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getPartGrade()+"' ");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getCharg()+"' ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public String getStockInfo(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT charg                                          	");
        query.append("FROM   TAPTSTOCK x                                        ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   	");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  	");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   	");
        query.append("  AND  part_grade = '"+maPtIssDetailDTO.getPartGrade()+"' ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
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
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*)                  ");
        query.append("FROM   TAPTSAFTYSTOCK x          ");
        query.append("WHERE  comp_no    = '"+maPtIssDetailDTO.getCompNo()+"'   ");
        query.append("  AND  wcode_id   = '"+maPtIssDetailDTO.getWcodeId()+"'  ");
        query.append("  AND  part_id    = '"+maPtIssDetailDTO.getPartId()+"'   ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()) );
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
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAPTRECHIST (                                 ");
        query.append("       comp_no,        ptrechist_id,                      ");
        query.append("       ptrec_mode,     ptrec_type,            reclist_id, ");
        query.append("       dept_id,        wcode_id,              rec_date,   ");
        query.append("       part_id,        part_grade,            rec_qty,    ");
        query.append("       unit_price,     tot_price                          ");
        query.append(")                                                         ");
        query.append("SELECT comp_no,        ? ptrechistId,                     ");
        query.append("       'C' ptrecMode,  'STOCK' ptrecType,     null reclistId,                 ");
        query.append("       ? deptId,       ? wcodeId,             TO_CHAR(SYSDATE, 'YYYYMMDD'),   ");
        query.append("       x.part_id,      ? partGrade,           ? recQty,         ");
        query.append("       x.last_price,   NVL(?, 0)*NVL(x.last_price, 0) totPrice  ");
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
        
        return this.getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAPTISSHIST (                                 ");
        query.append("       comp_no,        ptisshist_id,                      ");
        query.append("       ptiss_mode,     ptiss_type,            isslist_id, ");
        query.append("       dept_id,        wcode_id,              iss_date,   ");
        query.append("       part_id,        part_grade,            iss_qty,    ");
        query.append("       unit_price,     tot_price                          ");
        query.append(")                                                         ");
        query.append("SELECT comp_no,        ? ptisshistId,                     ");
        query.append("       'C' ptissMode,  'STOCK' ptissType,     null isslistId,                 ");
        query.append("       ? deptId,       ? wcodeId,             TO_CHAR(SYSDATE, 'YYYYMMDD'),   ");
        query.append("       x.part_id,      ? partGrade,           ? issQty,         ");
        query.append("       x.last_price,   NVL(?, 0)*NVL(x.last_price, 0) totPrice  ");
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
        
        return this.getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PT_INSTOCK('"+compNo+"', '"+ptRecHistId+"' );          ");
        query.append("end;                                                      ");
      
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
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PT_OUTSTOCK('"+compNo+"', '"+ptIssHistId+"' );          ");
        query.append("end;                                                      ");
      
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
        QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TAPTSTOCK a             ");
        query.append("USING(    SELECT                   ");                                                                 
        query.append("                  ? compNo,        ");                                                                            
        query.append("                  (SELECT c.wcode_id FROM TAWAREHOUSE c WHERE c.wcode_no = ? AND c.comp_no = ? ) wcodeId,  ");
        query.append("                  ? binNo,         ");           
        query.append("                  ? stockQty,      "); 
        query.append("                  (SELECT c.part_id FROM TAPARTS c WHERE c.part_no = ? AND c.comp_no = ? ) partId,        ");
        query.append("                  ? partNo,        "); 
        query.append("                  ? partGrade      ");                                                                   
        query.append("          FROM DUAL) b             ");
        query.append("ON(   a.comp_no = b.compNo         ");
        query.append("  AND a.part_id = b.partId         ");
        query.append("  AND a.part_grade = b.partGrade   ");
        query.append("  AND a.bin_no = b.binNo           ");
        query.append("  AND a.wcode_id = b.wcodeId    )  ");
        query.append("WHEN MATCHED THEN                  ");
        query.append("  UPDATE SET                       ");  
        query.append("              a.stock_qty = b.stockQty");
        query.append("WHEN NOT MATCHED THEN                                         ");
        query.append("  INSERT (a.comp_no,          a.wcode_id,        a.part_id    ");
        query.append("          a.part_grade,       a.stock_qty,       a.bin_no     ");
        query.append("         )                                                    ");
        query.append("  VALUES (b.compNo,           b.wcodeId,         b.partId,    ");
        query.append("          b.partGrade,        b.stockQty,        b.binNo      ");
        query.append("         )                                                    ");
        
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
        
        return getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();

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
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    

    public int updatePtIssList(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAPTISSLIST SET                        ");
        query.append("  wopart_id                 = ?,              ");
        query.append("  wkor_id                   = ?,              ");
        query.append("  part_id                   = ?,              ");
        query.append("  wcode_id                  = ?,              ");
        query.append("  part_grade                = ?,              ");
        query.append("  ptiss_status              = ?,              ");
        query.append("  issue_qty                 = ?,              ");
        query.append("  charg                     = ?,              ");
        query.append("  bwart_code                = ?,              ");
        query.append("  eqloc_id                  = ?,              ");
        query.append("  ptiss_type                = DECODE(?,'A','ERP','GMMS')              ");
        query.append("WHERE ptisslist_id          = ?               ");

        
        Object[] objects = new Object[] {
                maPtIssDetailDTO.getWopartId(),
                maPtIssDetailDTO.getWkorId(),
                maPtIssDetailDTO.getPartId(),
                maPtIssDetailDTO.getWcodeId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtissStatus(),
                maPtIssDetailDTO.getIssueQty(),
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getBwartCode(),
                maPtIssDetailDTO.getEqlocId(),
                maPtIssDetailDTO.getPartGrade(),
                maPtIssDetailDTO.getPtisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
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
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAPTISSLIST SET                        ");
        query.append("  issue_date                = to_char(sysdate, 'YYYYMMDD'),  ");
//        query.append("  ptiss_status              = ?,              ");
        query.append("  issue_dept                = ?,              ");
        query.append("  rec_by                    = ?,              ");
        query.append("  erp_iss_no                = ?,              ");
        query.append("  erp_yyyy                  = ?,              ");
        query.append("  budat                     = ?,              ");
        query.append("  issue_by                  = ?               ");
        query.append("WHERE ptisslist_id          = ?               ");

        
        Object[] objects = new Object[] {

//                maPtIssDetailDTO.getPtissStatus(),
                loginUser.getDeptId(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getErpIssNo(),
                maPtIssDetailDTO.getErpYyyy(),
                maPtIssDetailDTO.getBudat(),
                loginUser.getEmpId(),
                maPtIssDetailDTO.getPtisslistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertPtIssHist(MaPtIssDetailDTO maPtIssDetailDTO, String ptisshistId, String ptissMode)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO  TAPTISSHIST                                          ");
        query.append("(comp_no,             ptisshist_id,       ptiss_mode,             ");
        query.append(" ptiss_type,          isslist_id,         dept_id,                ");
        query.append(" wcode_id,            iss_date,           part_id,                ");
        query.append(" iss_qty,             unit_price,         tot_price, 				");
        query.append(" part_grade,          charg,              bwart_code     ) 		");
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
        query.append("      ,NVL(x.wcode_id,0)                                          ");
        query.append("      ,TO_CHAR(sysdate,'yyyymmdd')                                ");
        query.append("      ,x.part_id                                                  ");
        query.append("      ,NVL(x.use_qty,0)                                           ");
        query.append("      ,(SELECT NVL(last_price,0) FROM TAPARTS                     ");
        query.append("        WHERE comp_no = x.comp_no AND part_id = x.part_id)        ");
        query.append("      ,NVL(x.use_qty,0)*(SELECT NVL(last_price,0) FROM TAPARTS    ");
        query.append("        WHERE comp_no = x.comp_no AND part_id = x.part_id)        ");
        query.append("      ,part_grade                                                 ");
        query.append("      ,?                                                      	");
        query.append("      ,?                                                      	");
        query.append("FROM TAWOPARTS x                                                  ");
        query.append("WHERE comp_no         = ?                                         ");
        query.append("  AND wopart_id       = ?                                         ");
        Object[] objects = new Object[] {
                ptisshistId,
                ptissMode,
                maPtIssDetailDTO.getCharg(),
                maPtIssDetailDTO.getBwartCode(),
                maPtIssDetailDTO.getCompNo(),
                maPtIssDetailDTO.getWopartId()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    public int updateIssDate(MaPtIssDetailDTO maPtIssDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPARTS SET last_iss_date = TO_CHAR(sysdate,'yyyymmdd')     ");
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
        QueryBuffer query = new QueryBuffer();
        query.append("BEGIN                                                          ");
        query.append("SP_PT_OUTSTOCK(                                                ");
        query.append("                  '"+maPtIssDetailDTO.getCompNo()+"'           ");
        query.append("                 ,"+ptisshistId+"                              ");
        query.append("                 );                                            ");
        query.append("END;                                                           ");
    
        this.getJdbcTemplate().execute(query.toString());
    }

    public String[] getErpWcode(MaPtIssDetailDTO maPtIssDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       x.wcode outWcode,                              	");
        query.append("       x.plant outPlant,                              	");
        query.append("       x.gsber,                                           "); //사업영역
        query.append("       x.bwat                                             "); //이동유형
        query.append("FROM   TAWAREHOUSE x                                      ");
        query.append("WHERE  1 = 1                                              ");
        query.getAndQuery("wcode_id", maPtIssDetailDTO.getWcodeId());
        
        List resultList =  getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.singleRowToStringArray(resultList);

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
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("       (SELECT a.ctctr_no                             ");
        query.append("         FROM  TACTCTR a                              ");
        query.append("         WHERE a.ctctr_id = z.ctctr_id) ctctrNo       ");
        query.append("FROM   TAWOEQUIP x, TAEQUIPMENT y, TAEQLOC z          ");
        query.append("WHERE x.equip_id = y.equip_id                         ");
        query.append("  AND z.eqloc_id = y.eqloc_id                         ");
        query.getAndQuery("x.wkor_id", maPtIssDetailDTO.getWkorId());
        query.append("  AND z.ctctr_id IS NOT NULL                          ");
        query.append("  AND ROWNUM = 1                                      ");
        
        List resultList =  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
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
       
       QueryBuffer query = new QueryBuffer();
       
       query.append("SELECT COUNT(*) serialCount                               ");
       query.append("FROM   TAPTISSLIST_SERIAL x                             ");
       query.append("WHERE  comp_no      = '"+maPtIssDetailDTO.getCompNo()+"'  ");
       query.append("  AND  ptisslist_id = '"+maPtIssDetailDTO.getPtisslistId()+"'  ");
       
       return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
   }
    
    
//    public int updatePtIssHist(BODY body)
//    {
//        QueryBuffer query = new QueryBuffer();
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
//        return getJdbcTemplate().update(query.toString(), objects);
//    }
   
   

   /*
    * 해당 출고에서 순환자재의 equip_id를 가지고 온다.
    * 
    */
   public List serialUnit(MaPtIssDetailDTO maPtIssDetailDTO,User user)
   {
       QueryBuffer query = new QueryBuffer();
       
       query.append("SELECT                                                                 ");
       query.append("      x.equip_id EQUIPID                                           	");
       query.append("      ,x.serial_no serialNo											");
       query.append("      ,x.ptisslist_serial_id ptisslistSerialId 						");
       query.append("      ,x.erp_iss_no erpIssNo 											");
       query.append("      ,x.erp_yyyy erpYyyy												");
       query.append("      ,x.budat 														");
       query.append("      ,z.wcode_id wcodeId												");
       query.append("      ,z.charg                                                         ");
       query.append("      ,x.iss_status issStatus                                    		");
       query.append("      ,x.part_id partId                                        		");
       query.append("FROM  TAPTISSLIST_SERIAL x  INNER JOIN TAPTISSLIST y ON x.ptisslist_id = y.ptisslist_id		");
       query.append("          INNER JOIN TAPTSERNR z ON z.sernr = x.serial_no AND z.part_id = x.part_id         	");

       query.append("WHERE y.ptisslist_id = '"+maPtIssDetailDTO.getPtisslistId()+"'        ");

       
       return getJdbcTemplate().queryForList(query.toString());
   }
   
   
   
   /*
    * 순환자재의 serial_no 를 P_equip_id로 설정하고 eq_status는 운용설비R로 설정
    * 
    */
   public int eqUpdateIss(MaPtIssDetailDTO maPtIssDetailDTO,String equipId)
   {
       QueryBuffer query= new QueryBuffer();
       Object[] objects=null;
       
       query.append("UPDATE TAEQUIPMENT SET                            ");
       query.append("       p_equip_id=        ?                       ");
       query.append("       ,eq_status=        'R'                     ");
       query.append("WHERE equip_id=           ?                       ");
       
       objects = new Object[] {
    		   maPtIssDetailDTO.getEquipId()
               ,equipId
       };
       
       return getJdbcTemplate().update(query.toString(), objects);
   }
   /*
    * 이건 wkordId가 존재 하지 않을 때.
    */
   public int pequipStatus(String equipId)
   {
       QueryBuffer query= new QueryBuffer();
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
    * 그와 동시에 이 설비에 연결되어있는 창고id를 비워준다.
    * 
    */
   public int eqUpdateIssWc(String equipId)
   {
       QueryBuffer query= new QueryBuffer();
       Object[] objects=null;
       
       query.append("UPDATE TAEQDEVICE SET                              ");
       query.append("        wcode_id=         ''                       ");
       query.append("WHERE  equip_id=           ?                       ");
       
       objects = new Object[] {
               equipId
       };
       
       return getJdbcTemplate().update(query.toString(), objects);
   }
   
  
   
   /*
    * 순환자재의 P_equip_id '' 설정하고 eq_status는 예비S로 설정
    */
   public int eqCancleIss(MaPtIssDetailDTO maPtIssDetailDTO,String equipId)
   {
       QueryBuffer query= new QueryBuffer();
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
       QueryBuffer query= new QueryBuffer();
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
       QueryBuffer query = new QueryBuffer();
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
       
       QueryBuffer query = new QueryBuffer();
       Object[] objects=null;
       
       query.append("INSERT INTO TAEQHISTORY(          ");
       query.append("       comp_no         ,eqhistory_id                     ");
       query.append("       ,item_no        ,serial_no              ,wkor_id          ");
       query.append("       ,pminslist_id   ,ptrepairlist_id        ,description          ");
       query.append("       ,eq_status      ,wo_type                ,wkor_date          ");
       query.append("       ,tot_amt        ,start_date             ,start_time          ");
       query.append("       ,end_date       ,end_time               ,work_time          ");
       query.append("       ,dept_id        ,wkctr_id               ,emp_id          ");
       query.append("       ,perform                                                     ");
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
public void updateResult(String ptisslistSerialId, String issNo, String issYyyy, String budat) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TAPTISSLIST_SERIAL SET                            ");
    query.append("        erp_iss_no	=          ?                       ");
    query.append("        ,erp_yyyy		=          ?                       ");
    query.append("        ,budat		=          ?                       ");
    query.append("WHERE ptisslist_serial_id	=      ?                       ");
    
    objects = new Object[] {
    		issNo
    		,issYyyy
    		,budat
    		,ptisslistSerialId
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}




@Override
public String[] getErpWcode(String wcodeId) 
{
	QueryBuffer query = new QueryBuffer();
    
    query.append("SELECT                                                    ");
    query.append("       x.wcode outWcode,                              	");
    query.append("       x.plant outPlant,                              	");
    query.append("       x.gsber,                                           "); //사업영역
    query.append("       x.bwat                                             "); //이동유형
    query.append("FROM   TAWAREHOUSE x                                      ");
    query.append("WHERE  1 = 1                                              ");
    query.getAndQuery("wcode_id", wcodeId);
    
    List resultList =  getJdbcTemplate().queryForList(query.toString());
    
    return QueryBuffer.singleRowToStringArray(resultList);
}




@Override
public void updateSerialStatus(String ptisslistSerialId, String issStatus) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TAPTISSLIST_SERIAL SET                            ");
    query.append("        iss_status	=          ?                       ");
    query.append("WHERE ptisslist_serial_id	=      ?                       ");
    
    objects = new Object[] {
    		issStatus
    		,ptisslistSerialId
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}

public void updateNormalStatus(String ptisslistId, String issStatus) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TAPTISSLIST SET                            ");
    query.append("        iss_status	=      ?                    ");
    query.append("WHERE ptisslist_id	=      ?                    ");
    
    objects = new Object[] {
    		issStatus
    		,ptisslistId
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}

public void updateTotalStatus(String ptisslistId, String issStatus) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TAPTISSLIST SET                            ");
    query.append("        ptiss_status	=      ?                    ");
    query.append("WHERE ptisslist_id	=      ?                    ");
    
    objects = new Object[] {
    		issStatus
    		,ptisslistId
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}
   
public void updateRecycleStatus(String recptisslistId, String issStatus) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TARECPTISSLIST SET                         ");
    query.append("        iss_status	=      ?                    ");
    query.append("WHERE recptisslist_id	=      ?                    ");
    
    objects = new Object[] {
    		issStatus
    		,recptisslistId
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}




@Override
public void updatePtStock(String sPartId, String wcodeId, String charg, String qty) 
{
	QueryBuffer query= new QueryBuffer();
    Object[] objects=null;
    
    query.append("UPDATE TAPTSTOCK SET                         		");
    query.append("        stock_qty	=  stock_qty   "+qty+"          ");
    query.append("WHERE part_id		=      ?                    	");
    query.append("  AND wcode_id	=      ?                    	");
    query.append("  AND charg    	=      ?                    	");
    
    objects = new Object[] {
    		sPartId
    		,wcodeId
    		,charg
    };
    
    getJdbcTemplate().update(query.toString(), objects);
}


@Override
public int insertTaptprList(MaPtIssDetailDTO maPtIssDetailDTO, String ptprlistId, User user) {
	
	QueryBuffer query= new QueryBuffer();
	Object[] objects = null;
	
	query.append(" INSERT INTO TAPTPRLIST																			");
	query.append(" (comp_no, dept_id, description																	");
	query.append(", plant, ptprlist_id, ptprlist_no																	");
	query.append(", ptprlist_status, remark, req_date																");
	query.append(", user_id, vendor_id)																				");
	query.append(" SELECT 																							");
	query.append(" comp_no, issue_dept, (SELECT a.description FROM TAPARTS a WHERE a.part_id = ? AND a.comp_no = ?)	");															
	query.append(", plant, ?, ?																						");
	query.append(", ptiss_status, remark, issue_date																	");
	query.append(", issue_by, ?																						");
	query.append(" FROM TAPTISSLIST																					");
	query.append(" WHERE 1=1																						");
	query.append(" AND ptisslist_id = ?																				");
	query.append(" AND comp_no 		= ?																				");
	
	objects = new Object[] {
			maPtIssDetailDTO.getPartId()
			,user.getCompNo()
			,ptprlistId
			,ptprlistId
			,maPtIssDetailDTO.getVendorId()
			,maPtIssDetailDTO.getPtisslistId()
			,user.getCompNo()
	};
	
	return getJdbcTemplate().update(query.toString(), objects);
	
}  


@Override
public int insertTaptprItem(MaPtIssDetailDTO maPtIssDetailDTO, String ptpritemId, String ptprlistId, User user) {

	QueryBuffer query= new QueryBuffer();
	Object[] objects = null;
	
	query.append("INSERT INTO TAPTPRITEM (                                                                        						");
	query.append(" comp_no, currency, description                                                                						");
	query.append(", part_id, pt_size, ptpritem_id                                                                						");
	query.append(", ptprlist_id, rec_qty, remark                                                                						");
	query.append(", unit_price                                                                                    						");
	query.append(") 																													");
	query.append("SELECT 																												");
	query.append("comp_no, ?, (SELECT a.description FROM TAPARTS a WHERE a.part_id = ? AND a.comp_no = ?)  								");
	query.append(",part_id,  (SELECT a.pt_size FROM TAPARTS a WHERE a.part_id = ? AND a.comp_no = ?), ?									");
	query.append(", ? , issue_qty, remark					");
	query.append(", unit_price																											");
	query.append("FROM TAPTISSLIST																										");
	query.append("WHERE 1=1																												");
	query.append("AND ptisslist_id = ?																									");
	query.append("AND comp_no 	   = ?																									");

	 objects = new Object[] {
			 ""
			 ,maPtIssDetailDTO.getPartId()
			 ,user.getCompNo()
			 ,maPtIssDetailDTO.getPartId()
			 ,user.getCompNo()
			 ,ptpritemId
			 ,ptprlistId
			 ,maPtIssDetailDTO.getPtisslistId()
			 ,user.getCompNo()
	    };
	
   return getJdbcTemplate().update(query.toString(), objects);   
	}  





}