package dream.part.stk.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.stk.dao.MaPtStckListDAO;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.form.MaPtStckListForm;

/**
 * 자재재고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtStckListDAOTarget"
 * @spring.txbn id="maPtStckListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtStckListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtStckListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtStckCommonDTO
     * @return List
     */
    public List findPtStckList(MaPtStckCommonDTO maPtStckCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtStckCommonDTO.getCompNo();
        
        query.append("SELECT ''                                     AS seqNo      	");
        query.append("       ,''                                    AS isDelCheck 	");
        query.append("       ,a.comp_no AS compNo									");
        query.append("       ,a.wcode_id AS wcodeId									");
        query.append("       ,a.wname AS wname										");
        query.append("       ,a.part_id AS partId									");
        query.append("       ,a.part_no AS partNo									");
        query.append("       ,a.model AS model										");
        query.append("       ,a.oldNo AS oldNo										");
        query.append("       ,a.partNameSize AS partNameSize						");
        query.append("       ,a.description AS partDesc      						");
        query.append("       ,(SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = a.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = a.part_id)      ");
        query.append("       )              AS parentPart                           ");
        query.append("       ,a.pt_size AS partSpec      						    ");
        query.append("       ,a.pt_abc_class AS ptAbcClass    						");
        query.append("       ,SFACODE_TO_DESC(a.pt_abc_class, 'PT_ABC_CLASS', 'SYS', a.comp_no,'"+user.getLangId()+"')  ptAbcClassDesc");
        query.append("       ,nvl(a.a_stock_qty,0) AS aStockQty						");
        query.append("       ,nvl(a.b_stock_qty,0) AS bStockQty						");
        query.append("       ,nvl(a.c_stock_qty,0) AS cStockQty                     ");
        query.append("       ,nvl(a.recPtQty,0)  AS recPtQty         				");
        query.append("       ,nvl(a.tot_stock_qty,0) + nvl(a.recPtQty,0) AS totStockQty					");
        query.append("       ,(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0)) AS orderedQty");
        query.append("       ,a.abin_no AS abinNo									");
        query.append("       ,a.bbin_no AS bbinNo									");
        query.append("       ,a.cbin_no AS cbinNo									");
        query.append("       ,nvl(a.max_safty_qty,0) AS maxSaftyQty					");
        query.append("       ,nvl(a.min_safty_qty,0) AS minSaftyQty					");//안전재고
        query.append("       ,nvl(a.use_qty, 0) AS useQty             				");//운용수준
        query.append("       ,nvl(a.att_qty, 0) AS attQty                     		");//장착수량
//        query.append("       ,nvl(a.min_safty_qty,0)+nvl(a.use_qty, 0) AS gradeQty	");//재고수준(안전재고+운용재고)
        query.append("       ,nvl(a.grade_qty, 0) AS gradeQty						");//재고수준
        query.append("       ,a.erp_std_code AS erpStdCode							");//표준코드
        query.append("       ,a.erp_fc_name AS erpFcName							");//시설명
        query.append("       ,a.erp_eq_name AS erpEqName							");//장비명
        query.append("       ,nvl(a.erp_avg_price, 0) AS erpAvgPrice				");//평균단가
        query.append("       ,nvl(a.current_using_qty,0) AS currentUsingQty			");
        query.append("       ,CASE WHEN nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0)) < 0 THEN 0	");
        query.append("       	ELSE nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0)) END AS underSaftyQty	");
        
        
//        query.append("FROM ( SELECT													");
//        query.append("       	a.comp_no											");
//        query.append("       	,a.wcode_id											");
//        query.append("       	,b.wname											");
//        query.append("       	,a.part_id											");
//        query.append("       	,c.part_no											");
//        query.append("       	,c.model                                model       ");
//        query.append("       	,c.vendor_code                          oldNo       ");
//        query.append("       	,MAX(c.pt_abc_class)                    pt_abc_class");
//        query.append("       	,c.description										");
//        query.append("       	,c.pt_size											");
//        query.append("       	,c.description||','||c.pt_size as partNameSize		");
//        query.append("       	,MAX(CASE WHEN a.part_grade='A' THEN a.bin_no END) AS abin_no");
//        query.append("       	,MAX(CASE WHEN a.part_grade='B' THEN a.bin_no END) AS bbin_no");
//        query.append("       	,MAX(CASE WHEN a.part_grade='C' THEN a.bin_no END) AS cbin_no");
//        query.append("       	,(SELECT safty_qty									");
//        query.append("       	FROM taptsaftystock aa								");
//        query.append("       	WHERE aa.comp_no = a.comp_no						");
//        query.append("       	AND aa.wcode_id = a.wcode_id						");
//        query.append("       	AND aa.part_id = a.part_id) AS min_safty_qty		");
//        query.append("       	,(SELECT max_safty_qty								");
//        query.append("       	FROM taptsaftystock aa								");
//        query.append("       	WHERE aa.comp_no = a.comp_no						");
//        query.append("       	AND aa.wcode_id = a.wcode_id						");
//        query.append("       	AND aa.part_id = a.part_id) AS max_safty_qty		");
//        query.append("           ,(SELECT use_qty                                	");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS use_qty    			");
//        query.append("           ,(SELECT att_qty                                   ");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS att_qty        		");
//        query.append("           ,(SELECT erp_stock_qty                             ");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS grade_qty      		");
//        query.append("           ,(SELECT erp_std_code                             	");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS erp_std_code   		");
//        query.append("           ,(SELECT erp_fc_name                             	");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS erp_fc_name    		");
//        query.append("           ,(SELECT erp_eq_name                             	");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS erp_eq_name    		");
//        query.append("           ,(SELECT erp_avg_price                            	");
//        query.append("           FROM taptsaftystock aa                             ");
//        query.append("           WHERE aa.comp_no = a.comp_no                       ");
//        query.append("           AND aa.wcode_id = a.wcode_id                       ");
//        query.append("           AND aa.part_id = a.part_id) AS erp_avg_price  		");
//        query.append("       	,SUM(CASE WHEN a.part_grade='A' THEN a.stock_qty END) AS a_stock_qty");
//        query.append("       	,SUM(CASE WHEN a.part_grade='B' THEN a.stock_qty END) AS b_stock_qty");
//        query.append("          ,SUM(CASE WHEN a.part_grade='C' THEN a.stock_qty END) AS c_stock_qty		");
//        query.append("       ,(SELECT COUNT(1)                                     		");
//        query.append("        FROM TARECPTSTOCK t                                 	");
//        query.append("        WHERE t.wcode_id = a.wcode_id    						");
//        query.append("            AND t.part_id = a.part_id    						");
//        query.append("            AND recptstock_status = 'R'                       ");
//        query.append("       ) recPtQty    											");
//        query.append("       	,SUM(a.stock_qty) AS tot_stock_qty					");
//        query.append("			,(SELECT SUM(aa.po_qty)								");
//        query.append("				FROM TAPTPOLIST aa								");
//        query.append("				WHERE aa.comp_no= a.comp_no						");
//        query.getAndQuery("aa.polist_status", "P");
//        query.append("				AND aa.part_id = a.part_id           ) as ordered_qty");
//        query.append("			,(SELECT SUM(aa.rec_qty)							");
//        query.append("				FROM TAPTPOLIST aa								");
//        query.append("				WHERE aa.comp_no= a.comp_no						");
//        query.getAndQuery("aa.polist_status", "P");
//        query.append("				AND aa.part_id = a.part_id           ) as reced_qty");
//        query.append("       	,(SELECT SUM(aa.issue_qty)							");
//        query.append("       	FROM TAPTISSLIST aa									");
//        query.append("       	where aa.comp_no =a.comp_no							");
//        query.append("       	and aa.part_id = a.part_id							");
//        query.append("      	and aa.ptiss_status in ('W','X')) as current_using_qty	");
//        query.append("FROM taptstock a, tawarehouse b, taparts c					");
//        query.append("WHERE 1=1														");
//        query.append("AND a.comp_no = b.comp_no										");
//        query.append("AND a.wcode_id = b.wcode_id									");
//        query.append("AND a.comp_no = c.comp_no										");
//        query.append("AND a.part_id = c.part_id										");
//        query.getAndQuery("a.comp_no", compNo);
//        query.getAndQuery("b.wh_categ", "PART");
//        query.getAndQuery("c.part_categ", "SPPT");
//        query.append(this.getWhere(maPtStckCommonDTO, user));
//        query.append("GROUP BY a.comp_no,a.wcode_id,b.wname,a.part_id,c.part_no,c.description||','||c.pt_size,c.model,c.vendor_code,c.description,c.pt_size");
//        query.append(") a															");
        
        
        query.append("FROM ( SELECT                                                     		");
        query.append("           A.comp_no                                             			");
        query.append("           ,A.wcode_id                                             		");
        query.append("           ,A.wname                                             			");
        query.append("           ,A.part_id                                             		");
        query.append("           ,A.part_no                                             		");
        query.append("           ,A.MODEL                                MODEL        			");
        query.append("           ,A.vendor_code                          oldNo        			");
        query.append("           ,MAX(A.pt_abc_class)                    pt_abc_class 			");
        query.append("           ,A.description                                         		");
        query.append("           ,A.pt_size                                             		");
        query.append("           ,A.description||','||A.pt_size AS partNameSize         		");
        query.append("           ,MAX(CASE WHEN A.part_grade='A' THEN A.bin_no END) AS abin_no 	");
        query.append("           ,MAX(CASE WHEN A.part_grade='B' THEN A.bin_no END) AS bbin_no 	");
        query.append("           ,MAX(CASE WHEN A.part_grade='C' THEN A.bin_no END) AS cbin_no	");
        query.append("           ,(SELECT safty_qty                                     		");
        query.append("           FROM TAPTSAFTYSTOCK aa                                 		");
        query.append("           WHERE aa.comp_no = A.comp_no                         			");
        query.append("           AND aa.wcode_id = A.wcode_id                         			");
        query.append("           AND aa.part_id = A.part_id) AS min_safty_qty         			");
        query.append("           ,(SELECT max_safty_qty                                 		");
        query.append("           FROM TAPTSAFTYSTOCK aa                                 		");
        query.append("           WHERE aa.comp_no = A.comp_no                         			");
        query.append("           AND aa.wcode_id = A.wcode_id                         			");
        query.append("           AND aa.part_id = A.part_id) AS max_safty_qty         			");
        query.append("           ,(SELECT use_qty                                     			");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS use_qty                 		");
        query.append("           ,(SELECT att_qty                                    			");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS att_qty                			");
        query.append("           ,(SELECT erp_stock_qty                              			");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS grade_qty               		");
        query.append("           ,(SELECT erp_std_code                                  		");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS erp_std_code            		");
        query.append("           ,(SELECT erp_fc_name                                  			");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS erp_fc_name             		");
        query.append("           ,(SELECT erp_eq_name                                  			");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS erp_eq_name             		");
        query.append("           ,(SELECT erp_avg_price                                 		");
        query.append("           FROM TAPTSAFTYSTOCK aa                              			");
        query.append("           WHERE aa.comp_no = A.comp_no                        			");
        query.append("           AND aa.wcode_id = A.wcode_id                        			");
        query.append("           AND aa.part_id = A.part_id) AS erp_avg_price           		");
        query.append("           ,SUM(CASE WHEN A.part_grade='A' THEN A.stock_qty END) AS a_stock_qty 	");
        query.append("           ,SUM(CASE WHEN A.part_grade='B' THEN A.stock_qty END) AS b_stock_qty 	");
        query.append("          ,SUM(CASE WHEN A.part_grade='C' THEN A.stock_qty END) AS c_stock_qty	");
        query.append("       ,(SELECT COUNT(1)                                              	");
        query.append("        FROM TARECPTSTOCK T                                      			");
        query.append("        WHERE T.wcode_id = A.wcode_id                             		");
        query.append("            AND T.part_id = A.part_id                             		");
        query.append("            AND recptstock_status = 'R'                        			");
        query.append("       ) recPtQty                                                 		");
        query.append("           ,SUM(A.stock_qty) AS tot_stock_qty                     		");
        query.append("            ,(SELECT SUM(aa.po_qty)                                 		");
        query.append("                FROM TAPTPOLIST aa                                 		");
        query.append("                WHERE aa.comp_no= A.comp_no                         		");
        query.append("  				AND aa.polist_status = 'P' 								");
        query.append("                AND aa.part_id = A.part_id           ) AS ordered_qty 	");
        query.append("            ,(SELECT SUM(aa.rec_qty)                             			");
        query.append("                FROM TAPTPOLIST aa                                 		");
        query.append("                WHERE aa.comp_no= A.comp_no                         		");
        query.append("  				AND aa.polist_status = 'P' 								");
        query.append("                AND aa.part_id = A.part_id           ) AS reced_qty 		");
        query.append("           ,(SELECT SUM(aa.issue_qty)                             		");
        query.append("           FROM TAPTISSLIST aa                                     		");
        query.append("           WHERE aa.comp_no =A.comp_no                             		");
        query.append("           AND aa.part_id = A.part_id                             		");
        query.append("          AND aa.ptiss_status IN ('W','X')) AS current_using_qty     		");
        query.append("FROM ( 																	");
        query.append("SELECT 																	");
        query.append("    x.comp_no AS comp_no 													");
        query.append("    ,x.part_id  AS part_id 												");
        query.append("    ,x.wcode_id AS wcode_id 												");
        query.append("    ,x.part_grade AS part_grade 											");
        query.append("    ,x.stock_qty AS stock_qty 											");
        query.append("    ,x.bin_no AS bin_no 													");
        query.append("    ,x.unit_price AS unit_price 											");
        query.append("    ,x.charg AS charg 													");
        query.append("    ,x.rec_date AS rec_date 												");
        query.append("    ,y.wh_categ AS wh_categ 												");
        query.append("    ,z.part_categ AS part_categ 											");
        query.append("    ,z.description AS description                                        	");
        query.append("    ,z.pt_size AS pt_size 												");
        query.append("    ,z.pt_abc_class AS pt_abc_class 										");
        query.append("    ,z.vendor_code AS vendor_code 										");
        query.append("    ,z.MODEL AS MODEL 													");
        query.append("    ,z.part_no AS part_no 												");
        query.append("    ,y.wname  AS wname 													");
        query.append("FROM TAPTSTOCK x, TAWAREHOUSE y, TAPARTS z 								");
        query.append("WHERE 1=1 																");
        query.append("AND x.comp_no = y.comp_no                                         		");
        query.append("AND x.wcode_id = y.wcode_id                                     			");
        query.append("AND x.comp_no = z.comp_no                                         		");
        query.append("AND x.part_id = z.part_id       											");
        query.append("UNION ALL 																");
        query.append("SELECT 																	");
        query.append("    x.comp_no AS comp_no 													");
        query.append("    ,x.part_id  AS part_id 												");
        query.append("    ,x.wcode_id AS wcode_id 												");
        query.append("    ,'R' AS part_grade 													");
        query.append("    ,0 AS stock_qty 														");
        query.append("    ,'' AS bin_no 														");
        query.append("    ,0 AS unit_price 														");
        query.append("    ,'' AS charg 															");
        query.append("    ,x.spdate AS rec_date 												");
        query.append("    ,y.wh_categ AS wh_categ 												");
        query.append("    ,z.part_categ AS part_categ 											");
        query.append("    ,z.description AS description                                        	");
        query.append("    ,z.pt_size AS pt_size 												");
        query.append("    ,z.pt_abc_class AS pt_abc_class 										");
        query.append("    ,z.vendor_code AS vendor_code 										");
        query.append("    ,z.MODEL AS MODEL	 													");
        query.append("    ,z.part_no AS part_no 												");
        query.append("    ,y.wname  AS wname 													");
        query.append("FROM TARECPTSTOCK x, TAWAREHOUSE y, TAPARTS z 							");
        query.append("WHERE 1=1 																");
        query.append("AND x.comp_no = y.comp_no                                         		");
        query.append("AND x.wcode_id = y.wcode_id                                     			");
        query.append("AND x.comp_no = z.comp_no                                         		");
        query.append("AND x.part_id = z.part_id 												");
        query.append(") A                														");
        query.append("WHERE 1=1                                                                 ");
        query.getAndQuery("a.comp_no", compNo);
        query.getAndQuery("a.wh_categ", "PART");
        query.getAndQuery("a.part_categ", "SPPT");
        query.append(this.getWhere(maPtStckCommonDTO, user));
        query.append("GROUP BY A.comp_no,A.wcode_id,A.wname,A.part_id,A.part_no,A.description||','||A.pt_size,A.MODEL,A.vendor_code,A.description,A.pt_size ");
        query.append(") A      ");

        
        query.append("WHERE 1=1														");
        if("Y".equals(maPtStckCommonDTO.getFilterSaftyYN())){
        	query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) > 0	");
        }else if("N".equals(maPtStckCommonDTO.getFilterSaftyYN())){
        	query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) <= 0	");
        }
        if(!"".equals(maPtStckCommonDTO.getFilterQtyCnt())){
        	query.append("AND nvl(a.tot_stock_qty,0) >= "+maPtStckCommonDTO.getFilterQtyCnt()+"");
        }
       
        query.getOrderByQuery("a.part_no", maPtStckCommonDTO.getOrderBy(), maPtStckCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtStckCommonDTO.getIsLoadMaxCount(),maPtStckCommonDTO.getFirstRow())); 
        
       
    }
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePtStck(String compNo, String wcodeId, String partId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPTSTOCK			              ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  wcode_id      = '"+wcodeId+"'		  ");
    	query.append("  AND  part_id       = '"+partId+"'		  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    /**
     * req hdr create
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param partId
     * @param user
     * @return
     */
    public int reqHdrPtStck(MaPtStckListForm maPtStckListForm, String partId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	MaPtStckCommonDTO maPtStckCommonDTO = maPtStckListForm.getMaPtStckCommonDTO();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();

    	query.append("INSERT INTO TAPTPRLIST							");
    	query.append("	(comp_no,		ptprlist_id,	ptprlist_no,	");
    	query.append("	 description,	ptprlist_status,dept_id,		");
    	query.append("	 req_date,		user_id							");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 (SELECT description FROM TAPARTS WHERE comp_no = '"+user.getCompNo()+"' AND part_id = '"+partId+"'),				?,				?,				");
    	query.append("	 TO_CHAR(sysdate,'yyyymmdd'),?					");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maPtStckCommonDTO.getReqIdx(),
    			maPtStckCommonDTO.getReqIdx(),
    			"C",
    			user.getDeptId(),
    			user.getUserId()
    	};
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }

    /**
     * req dtl create
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param partId
     * @param user
     * @return
     */
    public int reqDtlPtStck(MaPtStckListForm maPtStckListForm, String partId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	MaPtStckCommonDTO maPtStckCommonDTO = maPtStckListForm.getMaPtStckCommonDTO();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPTPRITEM (								");
    	query.append("	currency,comp_no,		ptpritem_id,	ptprlist_id,");
    	query.append("	description,	part_id,		pt_size,			");
    	query.append("	rec_qty,		unit_price							");
    	query.append("	)	VALUES	(										");
    	query.append("	(select cdsysd_no from tacdsysd where list_Type='CURRENCY' and param1='Y'),");
    	query.append("	?,				SQAPTPRITEM_ID.nextval,?,			");
    	query.append("	(SELECT description FROM TAPARTS WHERE comp_no = '"+user.getCompNo()+"' AND part_id = '"+partId+"'),	?,");
    	query.append("	(SELECT pt_size FROM TAPARTS WHERE comp_no = '"+user.getCompNo()+"' AND part_id = '"+partId+"'),");
    	query.append("	NVL((SELECT CASE WHEN									");
    	query.append("			NVL(y.safty_qty,0)							");
    	query.append("			- ABS(NVL(x.stock_qty,0))					");
    	query.append("			- ABS((SELECT NVL(SUM(use_qty),0) FROM TAWOPARTS		");
    	query.append("				WHERE wkor_id IN (SELECT wkor_id FROM TAWORKORDER WHERE comp_no='"+user.getCompNo()+"' AND wo_status='P')");
    	query.append("				AND part_id = x.part_id					");
    	query.append("			AND part_grade= 'A')) <=0 					");
    	query.append("		THEN 1											");
    	query.append("		ELSE  NVL(y.safty_qty,0)						");
    	query.append("			- ABS(NVL(x.stock_qty,0))					");
    	query.append("			- ABS((SELECT NVL(SUM(use_qty),0) FROM TAWOPARTS");
    	query.append("				WHERE wkor_id IN (SELECT wkor_id FROM TAWORKORDER WHERE comp_no='"+user.getCompNo()+"' AND wo_status='P')");
    	query.append("			AND part_id = x.part_id						");
    	query.append("		AND part_grade= 'A')) END						");
    	query.append("	FROM   TAPTSTOCK x,	TAPTSAFTYSTOCK y				");
    	query.append("	WHERE  x.comp_no = y.comp_no						");
    	query.append("	AND  x.wcode_id = y.wcode_id						");
    	query.append("	AND  x.part_id  = y.part_id							");
    	query.getStringEqualQuery("x.part_grade", "A");
    	query.getStringEqualQuery("x.comp_no", user.getCompNo());
    	query.getAndNumKeyQuery("x.part_id", partId);
    	query.append("	),1),												");
    	query.append("	(SELECT NVL(x.unit_price,0) 						");
    	query.append("	FROM   TAPTSTOCK x									");
    	query.append("	WHERE 1=1											");
    	query.append("	AND ROWNUM = 1										");
    	query.getStringEqualQuery("x.part_grade", "A");
    	query.getStringEqualQuery("x.comp_no", user.getCompNo());
    	query.getAndNumKeyQuery("x.part_id", partId);
    	query.append("	)													");
    	query.append(")														");
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maPtStckCommonDTO.getReqIdx(),
    			partId
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtStckCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtStckCommonDTO maPtStckCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        if (!"".equals(maPtStckCommonDTO.getWcodeId())&&
        		!"".equals(maPtStckCommonDTO.getPartId()))
        {
            query.getAndQuery("a.wcode_id", maPtStckCommonDTO.getWcodeId());
            query.getAndQuery("a.part_id", maPtStckCommonDTO.getPartId());
            return query.toString();
        }
        // 창고명
        if(!"".equals(maPtStckCommonDTO.getFilterWcodeId()))
        {
            query.getLikeQuery("a.wcode_id", maPtStckCommonDTO.getFilterWcodeId());
        }
        else if(!"".equals(maPtStckCommonDTO.getFilterWname()))
        {
            query.append(" AND  a.wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE ");
            query.append("                     WHERE  comp_no = a.comp_no       ");
            query.getLikeQuery("wname", maPtStckCommonDTO.getFilterWname());
            query.append("					   )						        ");
        }
        
        if(!"".equals(maPtStckCommonDTO.getFilterPartNo())
                || !"".equals(maPtStckCommonDTO.getFilterPartDesc())
                || !"".equals(maPtStckCommonDTO.getFilterMaker()) 
                || !"".equals(maPtStckCommonDTO.getFilterModel()) 
                || !"".equals(maPtStckCommonDTO.getFilterPartGroupDesc())
                || !"".equals(maPtStckCommonDTO.getFilterPtAbcClassDesc())
                || !"".equals(maPtStckCommonDTO.getFilterVendorPtCode()) )
        {
            query.append(" AND  a.part_id IN (SELECT part_id FROM TAPARTS       ");
            query.append("                    WHERE  comp_no = a.comp_no        ");
            query.getLikeQuery("part_no", maPtStckCommonDTO.getFilterPartNo()); 
            query.getLikeQuery("full_desc", maPtStckCommonDTO.getFilterPartDesc()); 
            query.getSysCdQuery("pt_abc_class", maPtStckCommonDTO.getFilterPtAbcClass(), maPtStckCommonDTO.getFilterPtAbcClassDesc(), "PT_ABC_CLASS", maPtStckCommonDTO.getCompNo(),user.getLangId());
            query.getLikeQuery("maker", maPtStckCommonDTO.getFilterMaker()); 
            query.getLikeQuery("model", maPtStckCommonDTO.getFilterModel()); 
            query.getLikeQuery("vendor_code", maPtStckCommonDTO.getFilterVendorPtCode()); 
            // 자재그룹
            query.getSysCdQuery("part_group", maPtStckCommonDTO.getFilterPartGroup(), maPtStckCommonDTO.getFilterPartGroupDesc(), "PART_GROUP", maPtStckCommonDTO.getCompNo(), user.getLangId());
            
            query.append("					   )						        ");
        }
        query.getAndDateQuery("a.rec_date", maPtStckCommonDTO.getFilterRecStartDate(), maPtStckCommonDTO.getFilterRecEndDate());
        
        return query.toString();
    }

    public int insertQrCode(String id, String wcodeId,String compNo, User loginUser) {
		QueryBuffer query = new QueryBuffer();

		query = new QueryBuffer();
    	
		 query.append("INSERT INTO TAPTBCPRINT (   ");
	        query.append("        comp_no               ");
	        query.append("        ,user_id              ");
	        query.append("        ,part_id             ");
	        query.append("        ,wcode_id             ");
	        query.append(")                             ");
	        query.append("VALUES (                      ");
	        query.append("        :comp_no              ");
	        query.append("        ,:user_id             ");
	        query.append("        ,:equip_id            ");
	        query.append("        ,:wcode_id            ");
	        query.append(")                             ");
    	
	        
	        Object[] objects = new Object[]{
	        		loginUser.getCompNo(),
	        		loginUser.getUserId(),
	        		id,
	        		wcodeId
	        };
	        
	        int result = this.getJdbcTemplate().update(query.toString(),objects);

	        return result;
	}
    public int insertListQrCode(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser) {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = loginUser.getCompNo();
    	query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPTBCPRINT (   ");
    	query.append("        comp_no               ");
    	query.append("        ,user_id              ");
    	query.append("        ,part_id             ");
    	query.append("        ,wcode_id             ");
    	query.append(")                             ");
    	query.append("SELECT comp_no,?,part_id,a.wcode_id							");
    	query.append("FROM ( SELECT													");
        query.append("       	a.comp_no											");
        query.append("       	,a.wcode_id											");
        query.append("       	,b.wname											");
        query.append("       	,a.part_id											");
        query.append("       	,c.part_no											");
        query.append("       	,c.model                                model       ");
        query.append("       	,c.vendor_code                          oldNo       ");
        query.append("       	,MAX(c.pt_abc_class)                    pt_abc_class");
        query.append("       	,c.description||','||c.pt_size as partNameSize		");
        query.append("       	,MAX(CASE WHEN a.part_grade='A' THEN a.bin_no END) AS abin_no");
        query.append("       	,MAX(CASE WHEN a.part_grade='B' THEN a.bin_no END) AS bbin_no");
        query.append("       	,(SELECT safty_qty									");
        query.append("       	FROM taptsaftystock aa								");
        query.append("       	WHERE aa.comp_no = a.comp_no						");
        query.append("       	AND aa.wcode_id = a.wcode_id						");
        query.append("       	AND aa.part_id = a.part_id) AS min_safty_qty		");
        query.append("       	,(SELECT max_safty_qty								");
        query.append("       	FROM taptsaftystock aa								");
        query.append("       	WHERE aa.comp_no = a.comp_no						");
        query.append("       	AND aa.wcode_id = a.wcode_id						");
        query.append("       	AND aa.part_id = a.part_id) AS max_safty_qty		");
        query.append("       	,SUM(CASE WHEN a.part_grade='A' THEN a.stock_qty END) AS a_stock_qty");
        query.append("       	,SUM(CASE WHEN a.part_grade='B' THEN a.stock_qty END) AS b_stock_qty");
        query.append("       	,SUM(a.stock_qty) AS tot_stock_qty					");
        query.append("			,(SELECT SUM(aa.po_qty)								");
        query.append("				FROM TAPTPOLIST aa								");
        query.append("				WHERE aa.comp_no= a.comp_no						");
        query.getAndQuery("aa.polist_status", "P");
        query.append("				AND aa.part_id = a.part_id           ) as ordered_qty");
        query.append("			,(SELECT SUM(aa.rec_qty)							");
        query.append("				FROM TAPTPOLIST aa								");
        query.append("				WHERE aa.comp_no= a.comp_no						");
        query.getAndQuery("aa.polist_status", "P");
        query.append("				AND aa.part_id = a.part_id           ) as reced_qty");
        query.append("       	,(SELECT SUM(aa.issue_qty)							");
        query.append("       	FROM TAPTISSLIST aa									");
        query.append("       	where aa.comp_no =a.comp_no							");
        query.append("       	and aa.part_id = a.part_id							");
        query.append("      	and aa.ptiss_status in ('W','X')) as current_using_qty	");
        query.append("FROM taptstock a, tawarehouse b, taparts c					");
        query.append("WHERE 1=1														");
        query.append("AND a.comp_no = b.comp_no										");
        query.append("AND a.wcode_id = b.wcode_id									");
        query.append("AND a.comp_no = c.comp_no										");
        query.append("AND a.part_id = c.part_id										");
        query.getAndQuery("a.comp_no", compNo);
        query.getAndQuery("b.wh_categ", "PART");
        query.getAndQuery("c.part_categ", "SPPT");
        query.append(this.getWhere(maPtStckCommonDTO, loginUser));
        query.append("GROUP BY a.comp_no,a.wcode_id,b.wname,a.part_id,c.part_no,c.description||','||c.pt_size,c.model,c.vendor_code");
        query.append(") a															");
        query.append("WHERE 1=1														");
        if("Y".equals(maPtStckCommonDTO.getFilterSaftyYN())){
        	query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) > 0	");
        }else if("N".equals(maPtStckCommonDTO.getFilterSaftyYN())){
        	query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) <= 0	");
        }
        if(!"".equals(maPtStckCommonDTO.getFilterQtyCnt())){
        	query.append("AND nvl(a.tot_stock_qty,0) >= "+maPtStckCommonDTO.getFilterQtyCnt()+"");
        }
    	
    	
    	Object[] objects = new Object[]{
    			loginUser.getUserId()
    	};
    	
    	int result = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return result;
    }

	public int deleteQrCode(User loginUser) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAPTBCPRINT      ");
        query.append("WHERE  comp_no = :comp_no ");
        query.append("AND    user_id = :user_id ");

        Object[] objects = new Object[]{
                loginUser.getCompNo()
                ,loginUser.getUserId()
        };

        int result = this.getJdbcTemplate().update(query.toString(),objects);

        return result;
    }
	
	/**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtStckCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtStckCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM ( SELECT                                                 ");
        query.append("          a.comp_no                                           ");
        query.append("          ,a.wcode_id                                         ");
        query.append("          ,b.wname                                            ");
        query.append("          ,a.part_id                                          ");
        query.append("          ,c.part_no                                          ");
        query.append("          ,c.model                                model       ");
        query.append("          ,c.vendor_code                          oldNo       ");
        query.append("          ,MAX(c.pt_abc_class)                    pt_abc_class");
        query.append("          ,c.description                                      ");
        query.append("          ,c.pt_size                                          ");
        query.append("          ,c.description||','||c.pt_size as partNameSize      ");
        query.append("          ,MAX(CASE WHEN a.part_grade='A' THEN a.bin_no END) AS abin_no");
        query.append("          ,MAX(CASE WHEN a.part_grade='B' THEN a.bin_no END) AS bbin_no");
        query.append("          ,(SELECT safty_qty                                  ");
        query.append("          FROM taptsaftystock aa                              ");
        query.append("          WHERE aa.comp_no = a.comp_no                        ");
        query.append("          AND aa.wcode_id = a.wcode_id                        ");
        query.append("          AND aa.part_id = a.part_id) AS min_safty_qty        ");
        query.append("          ,(SELECT max_safty_qty                              ");
        query.append("          FROM taptsaftystock aa                              ");
        query.append("          WHERE aa.comp_no = a.comp_no                        ");
        query.append("          AND aa.wcode_id = a.wcode_id                        ");
        query.append("          AND aa.part_id = a.part_id) AS max_safty_qty        ");
        query.append("          ,SUM(CASE WHEN a.part_grade='A' THEN a.stock_qty END) AS a_stock_qty");
        query.append("          ,SUM(CASE WHEN a.part_grade='B' THEN a.stock_qty END) AS b_stock_qty");
        query.append("          ,SUM(a.stock_qty) AS tot_stock_qty                  ");
        query.append("          ,(SELECT SUM(aa.po_qty)                             ");
        query.append("              FROM TAPTPOLIST aa                              ");
        query.append("              WHERE aa.comp_no= a.comp_no                     ");
        query.getAndQuery("aa.polist_status", "P");
        query.append("              AND aa.part_id = a.part_id           ) as ordered_qty");
        query.append("          ,(SELECT SUM(aa.rec_qty)                            ");
        query.append("              FROM TAPTPOLIST aa                              ");
        query.append("              WHERE aa.comp_no= a.comp_no                     ");
        query.getAndQuery("aa.polist_status", "P");
        query.append("              AND aa.part_id = a.part_id           ) as reced_qty");
        query.append("          ,(SELECT SUM(aa.issue_qty)                          ");
        query.append("          FROM TAPTISSLIST aa                                 ");
        query.append("          where aa.comp_no =a.comp_no                         ");
        query.append("          and aa.part_id = a.part_id                          ");
        query.append("          and aa.ptiss_status in ('W','X')) as current_using_qty  ");
        query.append("FROM taptstock a, tawarehouse b, taparts c                    ");
        query.append("WHERE 1=1                                                     ");
        query.append("AND a.comp_no = b.comp_no                                     ");
        query.append("AND a.wcode_id = b.wcode_id                                   ");
        query.append("AND a.comp_no = c.comp_no                                     ");
        query.append("AND a.part_id = c.part_id                                     ");
        query.getAndQuery("a.comp_no", compNo);
        query.getAndQuery("b.wh_categ", "PART");
        query.getAndQuery("c.part_categ", "SPPT");
        query.append(this.getWhere(maPtStckCommonDTO, loginUser));
        query.append("GROUP BY a.comp_no,a.wcode_id,b.wname,a.part_id,c.part_no,c.description||','||c.pt_size,c.model,c.vendor_code,c.description,c.pt_size");
        query.append(") a                                                           ");
        query.append("WHERE 1=1                                                     ");
        if("Y".equals(maPtStckCommonDTO.getFilterSaftyYN())){
            query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) > 0  ");
        }else if("N".equals(maPtStckCommonDTO.getFilterSaftyYN())){
            query.append("AND (nvl(a.min_safty_qty,0) - ((nvl(a.tot_stock_qty,0)+(nvl(a.ordered_qty,0)-nvl(a.reced_qty,0))) - nvl(a.current_using_qty,0))) <= 0 ");
        }
        if(!"".equals(maPtStckCommonDTO.getFilterQtyCnt())){
            query.append("AND nvl(a.tot_stock_qty,0) >= "+maPtStckCommonDTO.getFilterQtyCnt()+"");
        }
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

}