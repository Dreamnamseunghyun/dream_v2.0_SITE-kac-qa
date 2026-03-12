package intf.enhance.dymos.pda.mastck.dao.oraImpl;

import intf.enhance.dymos.pda.mastck.dao.IfPtStckListDAO;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;

/**
 * 자재재고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="ifPtStckListDAOTarget"
 * @spring.txbn id="ifPtStckListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfPtStckListDAOOraImpl extends BaseJdbcDaoSupportOra implements IfPtStckListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifPtStckCommonDTO
     * @return List
     */
    public List findPtStckList(Map map, User loginUser) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                               ");
        query.append("       x.comp_no                                      as compNo      ");
        query.append("       ,y.part_no                                     as partNo      ");
        query.append("       ,y.description ||','||y.model                  as partName    ");
        query.append("       ,y.pt_size                                     as partSpec    ");
        query.append("       ,y.uom                                         as uom         ");
        query.append("       ,(SELECT a.wcode                                              ");
        query.append("        FROM   TAWAREHOUSE a                                         ");
        query.append("        WHERE  x.comp_no = a.comp_no                                 ");
        query.append("            and a.wcode_id = x.wcode_id)  as wCode                   ");
        query.append("       ,x.stock_qty                                   as stockQty    ");
        query.append("       ,x.part_grade                                  as partGrade   ");
        query.append("       ,x.bin_no                                      as binNo       ");
        query.append("FROM   TAPTSTOCK x, TAPARTS y, TAWAREHOUSE z                         ");
        query.append("WHERE x.comp_no = y.comp_no                                          ");
        query.append("    and x.part_id = y.part_id                                        ");
        query.append("    and  x.comp_no = z.comp_no                                       ");
        query.append("    and  x.wcode_id = z.wcode_id                                     ");
        query.append("    and  x.stock_qty > 0                                             ");
        query.getStringEqualQuery("x.comp_no", String.valueOf(map.get("compNo")));
        if ( String.valueOf(map.get("wCode")).equals("null") || "".equals(String.valueOf(map.get("wCode"))) )
        {
        	query.append("    and  1=2                                         "); //창고가 없으면 재고를 내려주지 않는다.
        }else{
        	query.getStringEqualQuery("z.wcode", String.valueOf(map.get("wCode")));
        }
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    public int savePartStockBinNo(Map map) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("update taptstock a set a.bin_no = ?                            ");
        query.append("where a.comp_no = ?                                            ");
        query.append("    and a.wcode_id = (select aa.wcode_id                       ");
        query.append("                                from tawarehouse aa            ");
        query.append("                                where a.comp_no = aa.comp_no   ");
        query.append("                                    and aa.wcode = ?  )     ");
        query.append("    and a.part_id =  (select aa.part_id                        ");
        query.append("                              from taparts aa                  ");
        query.append("                              where a.comp_no = aa.comp_no     ");
        query.append("                                  and aa.part_no = ?    )      ");
        query.append("    and a.part_grade = ?                                       ");



        Object[] objects = new Object[] {
        		 CommonUtil.convertString(map.get("newBinNo"))
                ,CommonUtil.convertString(map.get("compNo"))
                ,CommonUtil.convertString(map.get("wCode"))         //wcode
                ,CommonUtil.convertString(map.get("partNo"))        //partNo
                ,CommonUtil.convertString(map.get("partGrade"))     //
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    
    
    public int insertTxPartStockAdj(Map map, String ptStockAdjId) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;

        query.append("insert into TXPTSTOCKADJ(                  ");
        query.append("     COMP_NO                               ");
        query.append("    ,PTSTOCKADJ_ID                         ");
        query.append("    ,UPD_DATE                              ");
        query.append("    ,WCODE                                 ");
        query.append("    ,PART_NO                               ");
        query.append("    ,PART_GRADE                            ");
        query.append("    ,BIN_NO                                ");
        query.append("    ,NEW_BIN_NO                            ");
        query.append("    ,STOCK_QTY                             ");
        query.append("    ,NEW_STOCK_QTY                         ");
        query.append("    ,ADJ_BY                                ");
        query.append("    ,USER_NO                               ");
        query.append(") values(                                  ");
        query.append("     ?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,TO_CHAR(SYSDATE,'YYYYMMDD HH24MISS')  ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append(")                                          ");


        objects = new Object[] {
        		CommonUtil.convertString(map.get("compNo"))
                ,ptStockAdjId
                ,CommonUtil.convertString(map.get("wCode"))
                ,CommonUtil.convertString(map.get("partNo"))
                ,CommonUtil.convertString(map.get("partGrade"))
                ,CommonUtil.convertString(map.get("binNo"))
                ,CommonUtil.convertString(map.get("newBinNo"))
                ,CommonUtil.convertString(map.get("stockQty"))
                ,CommonUtil.convertString(map.get("newStockQty"))
                ,CommonUtil.convertString(map.get("adjBy"))
                ,CommonUtil.convertString(map.get("userNo"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    
    public int insertPtIssHistory(String ptIssHistId, int issQty, Map map) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAPTISSHIST (                                  ");
        query.append("       comp_no,        ptisshist_id,                       ");
        query.append("       ptiss_mode,     ptiss_type,            isslist_id,  ");
        query.append("       dept_id,        wcode_id,              iss_date,    ");
        query.append("       part_id,        part_grade,            iss_qty,     ");
        query.append("       unit_price,     tot_price                           ");
        query.append(")                                                          ");
        query.append("SELECT comp_no                                             ");
        query.append("        ,? ptisshistId                                     ");
        query.append("        ,'C' ptissMode                                     ");
        query.append("        ,'STOCK' ptissType                                 ");
        query.append("        ,null isslistId                                    ");
        query.append("        ,(select aa.dept_id                                ");
        query.append("          from taemp aa                                    ");
        query.append("          where x.comp_no = aa.comp_no                     ");
        query.append("              and aa.emp_no = ?)                as  deptId ");
        query.append("        ,(select aa.wcode_id                               ");
        query.append("          from tawarehouse aa                              ");
        query.append("          where x.comp_no = aa.comp_no                     ");
        query.append("              and aa.wcode = ?  )              as  wcodeId ");
        query.append("        ,TO_CHAR(SYSDATE, 'YYYYMMDD')                      ");
        query.append("        ,x.part_id                                         ");
        query.append("        ,? partGrade                                       ");
        query.append("        ,? issQty                                          ");
        query.append("        ,x.last_price                                      ");
        query.append("        ,NVL(?, 0)*NVL(x.last_price, 0) totPrice           ");
        query.append("FROM   TAPARTS x                                           ");
        query.append("WHERE  x.comp_no = ?                                       ");
        query.append("  AND  x.part_id = (select aa.part_id                      ");
        query.append("                            from taparts aa                ");
        query.append("                            where x.comp_no = aa.comp_no   ");
        query.append("                                  and aa.part_no = ?     ) ");



        Object[] objects = new Object[] {
                ptIssHistId
                ,CommonUtil.convertString(map.get("adjBy"))
                ,CommonUtil.convertString(map.get("wCode"))
                ,CommonUtil.convertString(map.get("partGrade"))
                ,issQty
                ,issQty
                ,CommonUtil.convertString(map.get("compNo"))
                ,CommonUtil.convertString(map.get("partNo"))
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int executeSpPtOutStock(String ptIssHistId, Map map) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PT_OUTSTOCK('"+CommonUtil.convertString(map.get("compNo"))+"', '"+ptIssHistId+"' );         ");
        query.append("end;                                                      ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    
    
    
    public int insertPtRecHistory(String ptRecHistId, int recQty, Map map) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAPTRECHIST (                                  ");
        query.append("       comp_no,        ptrechist_id,                       ");
        query.append("       ptrec_mode,     ptrec_type,            reclist_id,  ");
        query.append("       dept_id,        wcode_id,              rec_date,    ");
        query.append("       part_id,        part_grade,            rec_qty,     ");
        query.append("       unit_price,     tot_price                           ");
        query.append(")                                                          ");
        query.append("SELECT comp_no                                             ");
        query.append("        ,?                                  as ptrechistId ");
        query.append("        ,'C'                                  as ptrecMode ");
        query.append("        ,'STOCK'                              as ptrecType ");
        query.append("        ,null                                 as reclistId ");
        query.append("        ,(select aa.dept_id                                ");
        query.append("          from taemp aa                                    ");
        query.append("          where x.comp_no = aa.comp_no                     ");
        query.append("              and aa.emp_no = ?)                as  deptId ");
        query.append("        ,(select aa.wcode_id                               ");
        query.append("          from tawarehouse aa                              ");
        query.append("          where x.comp_no = aa.comp_no                     ");
        query.append("              and aa.wcode = ?  )              as  wcodeId ");
        query.append("        ,TO_CHAR(SYSDATE, 'YYYYMMDD')          as rec_date ");
        query.append("        ,x.part_id                             as part_id  ");
        query.append("        ,?                                     as part_grade ");
        query.append("        ,?                                     as rec_qty    ");
        query.append("        ,x.last_price                          as last_price ");
        query.append("        ,NVL(?, 0)*NVL(x.last_price, 0)        as totPrice   ");
        query.append("FROM   TAPARTS x                                             ");
        query.append("WHERE  x.comp_no = ?                                         ");
        query.append("  AND  x.part_id = (select aa.part_id                        ");
        query.append("                            from taparts aa                  ");
        query.append("                            where x.comp_no = aa.comp_no     ");
        query.append("                                  and aa.part_no = ?  )      ");


        		
        System.out.println("\n dao called..");
        
        
        Object[] objects = new Object[] {
                ptRecHistId
                ,CommonUtil.convertString(map.get("adjBy"))
                ,CommonUtil.convertString(map.get("wCode"))
                ,CommonUtil.convertString(map.get("partGrade"))
                ,recQty
                ,recQty
                ,CommonUtil.convertString(map.get("compNo"))
                ,CommonUtil.convertString(map.get("partNo"))
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    public int executeSpPtInStock(String ptRecHistId, Map map) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                     ");
    	query.append("SP_PT_INSTOCK('"+CommonUtil.convertString(map.get("compNo"))+"', '"+ptRecHistId+"' );         ");
    	query.append("end;                                                      ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    
    
    
    
}