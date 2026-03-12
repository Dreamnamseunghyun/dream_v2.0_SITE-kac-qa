package intf.kac.sap.dao.oralmpl;

import java.util.List;
import java.util.Map;

import com.sap.conn.jco.JCoTable;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import intf.kac.sap.dao.KacSapIntfDAO;

/**
 * dao
 * 
 * @author ssong
 * @version $Id: MaErpIfDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 * @spring.bean id="kacSapIntfDAOTarget"
 * @spring.txbn id="kacSapIntfDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacSapIntfDAOOraImpl extends BaseJdbcDaoSupportOra implements KacSapIntfDAO
{

	public void insertPartsIntfRst(JCoTable table) 
	{
		// TODO Auto-generated method stub
		QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXERPPARTS a                  ");
        query.append("USING(    SELECT                         ");                                                                 
        query.append("                  ? MATNR,               ");     //자재번호                                                                       
        query.append("                  ? WERKS,               ");     //플랜트      
        query.append("                  ? MAKTX,               ");     //기존자재번호
        query.append("                  ? BISMT,               ");     //기본단위
        query.append("                  ? MEINS,               ");     //자재그룹
        query.append("                  ? MATKL,               ");     //자재그룹내역
        query.append("                  ? WGBEZ,               ");     //자재그룹내역
        query.append("                  ? GROES                ");     //크기/치수
        query.append("          FROM DUAL) b                   ");
        query.append("ON(   a.MATNR = b.MATNR                  ");
        query.append("   )       					  	       ");
        query.append("WHEN MATCHED THEN                        ");
        query.append("  UPDATE SET                             ");  
        query.append("         a.MAKTX = b.MAKTX               ");
        query.append("WHEN NOT MATCHED THEN                    ");
        query.append("  INSERT (                               ");
        query.append("          a.ERPPARTS_ID             	   ");
        query.append("         ,a.MATNR  ,a.WERKS  ,a.MAKTX    ");
        query.append("         ,a.BISMT  ,a.MEINS  ,a.MATKL    ");
        query.append("         ,a.WGBEZ  ,a.GROES  ,IS_UPDATE  ");
        query.append("         ,a.CRE_DATE  ,a.CRE_TIME        ");
        query.append("         )                               ");
        query.append("  VALUES (SQAERPPARTS_ID.nextval	       ");
        query.append("         ,b.MATNR  ,b.WERKS  ,b.MAKTX    ");
        query.append("         ,b.BISMT  ,b.MEINS  ,b.MATKL    ");
        query.append("         ,b.WGBEZ  ,b.GROES  ,'N'        ");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         )                               ");
        
        Object[] objects = new Object[] {
                
        		table.getString("MATNR"), //자재번호
                table.getString("WERKS"), //플랜트
                table.getString("MAKTX"), //자재내역
                table.getString("BISMT"), //기존자재번호
                table.getString("MEINS"), //기본단위
                table.getString("MATKL"), //자재그룹
                table.getString("WGBEZ"), //자재그룹내역
                table.getString("GROES") //크기/치수
                
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateParts(String compNo) 
	{
		// TODO Auto-generated method stub
			QueryBuffer query = new QueryBuffer();

			query.append("MERGE INTO TAPARTS a                  	            ");
			query.append("USING(    SELECT                         	            ");
			query.append("                   MATNR,               	            ");
			query.append("                   WERKS,               	            ");
			query.append("                   MAKTX,               	            ");
			query.append("                   BISMT,               	            ");
			query.append("                   MEINS,               	            ");
			query.append("                   MATKL,               	            ");
			query.append("                   WGBEZ,               	            ");
			query.append("                   GROES                	            ");
			query.append("          FROM TXERPPARTS) b                          ");
			query.append("ON(   a.part_no = b.MATNR                             ");
			query.append("   )                                                  ");
			query.append("WHEN MATCHED THEN                        	            ");
			query.append("  UPDATE SET                             	            ");
			query.append("         a.description = b.MAKTX                      ");
			query.append("         ,a.is_inpart = 'N'               			");
			query.append("         ,a.full_desc = b.matnr||','||b.maktx 		");
			query.append("WHEN NOT MATCHED THEN                    				");
			query.append("  INSERT (                               				");
			query.append("          a.comp_no   ,a.part_id          			");
			query.append("         ,a.part_no   ,a.description  ,a.uom    		");
			query.append("         ,a.pt_size   ,a.is_use       ,a.part_categ	");
			query.append("         ,a.is_serial_part ,a.is_inpart,a.full_desc   ");
			query.append("         )                               				");
			query.append("  VALUES (?           ,SQAPART_ID.nextval           	");
			query.append("          ,b.MATNR    ,b.MAKTX        ,b.BISMT        ");
			query.append("          ,b.GROES    ,'Y'            ,'SPPT'         "); //sppt : 보전자재
			query.append("          ,'N'        ,'N'      		,b.matnr||','||b.maktx");
			query.append("         )                               				");

	        Object[] objects = new Object[] {                
	        		compNo     
	        };
	        
	        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertPtIssLog(String i_MATNR, String i_WERKS, String i_LGORT, String i_CHARG, String empName,
			String i_BUDAT, String i_MENGE, String i_BWART, String title, String i_GRUND, String MBLNR, String MJAHR) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPTISSLOG                                                	");
        query.append("  (cre_date,       ERPTISSLOG_ID,                                       	");
        query.append("   cre_time,       MATNR,                                               	");
        query.append("   WERKS,          LGORT,                                               	");
        query.append("   I_BUDAT,        I_MENGE,                                               ");
        query.append("   I_BWART,        I_BKTXT,                                               ");
        query.append("   I_GRUND,        I_WEMPF,                              					");
        query.append("   MBLNR,          MJAHR                               					");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPTISSLOG_ID.NEXTVAL,              	");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
        		i_MATNR   //자재번호
        		,i_WERKS  //플랜트
        		,i_LGORT  //저장위치
        		,i_BUDAT//배치번호
        		,i_MENGE//수량
        		,i_BWART //이동유형
        		,title  //전표헤더텍스트
        		,i_GRUND //이동사유
        		,empName  //자재수령인/납품처
        		,MBLNR //자재문서번호
        		,MJAHR  //자재전표년도
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertCancelPtIssLog(String i_MBLNR, String i_MJAHR, String i_BUDAT, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPTISSCNLLOG                                               ");
        query.append("  (cre_date,       ERPTISSCNLLOG_ID,                                      ");
        query.append("   cre_time,       I_MBLNR,                                               ");
        query.append("   I_MJAHR,        I_BUDAT,                                               ");
        query.append("   E_RTNTYP,       E_RTNMSG                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPTISSCNLLOG_ID.NEXTVAL,             ");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
        		i_MBLNR
        		,i_MJAHR
        		,i_BUDAT
        		,rtnType
        		,rtnMsg
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertPtStockIntf(JCoTable table, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();

//        query.append("MERGE INTO TXERPPTSTOCK a                 ");
//        query.append("USING(    SELECT                          ");                                                                 
//        query.append("                  ? MATNR,                ");     //                                                                     
//        query.append("                  ? MAKTX,                ");     //      
//        query.append("                  ? WERKS,                ");     //
//        query.append("                  ? PSTAT,                ");     //
//        query.append("                  ? LGORT,                ");     //
//        query.append("                  ? LGOBE,                ");     //
//        query.append("                  ? LABST,                ");     //
//        query.append("                  ? VERPR,                ");     //
//        query.append("                  ? LGPBE,                ");     //
//        query.append("                  ? CHARG,                ");     //
//        query.append("                  ? CLABS,                ");     //
//        query.append("                  ? Z_UUSE,               ");     //
//        query.append("                  ? Z_USAFE,              ");     //
//        query.append("                  ? Z_GRD,                ");     //
//        query.append("                  ? Z_SEL,                ");     //
//        query.append("                  ? MEINS,                ");     //
//        query.append("                  ? WAERS,                ");     //
//        query.append("                  ? FVDT1,                ");     //
//        query.append("                  ? FVDT2,                ");     //
//        query.append("                  ? Z_STD_C,             	");     //
//        query.append("                  ? Z_FCNM_S,             ");     //
//        query.append("                  ? Z_EQNM,               ");     //
//        query.append("                  ? STOCK,                ");     //
//        query.append("                  ? Z_FIXQ,               ");     //
//        query.append("                  ? VERPR_AVG,            ");     //
//        query.append("                  ? E_RTNTYP,             ");     //
//        query.append("                  ? E_RTNMSG              ");     //
//        query.append("          FROM DUAL) b                    ");
//        query.append("ON(   a.MATNR = b.MATNR                   ");
//        query.append("  AND a.LGORT = b.LGORT					");
//		query.append("  AND a.CHARG = b.CHARG              		");
//        query.append("   )       					  	        ");
//        query.append("WHEN MATCHED THEN                         ");
//        query.append("  UPDATE SET                              ");  
//        query.append("         a.MAKTX = b.MAKTX                ");  //자재내역
//        query.append("         ,a.LABST = b.LABST               ");
//        query.append("         ,a.Z_UUSE = b.Z_UUSE             ");
//        query.append("         ,a.Z_USAFE = b.Z_USAFE           ");
//        query.append("         ,a.CLABS = b.CLABS               ");
//        query.append("         ,a.FVDT1 = b.FVDT1               ");
//        query.append("         ,a.FVDT2 = b.FVDT2               ");
//        query.append("         ,a.Z_STD_C = b.Z_STD_C           ");
//        query.append("         ,a.Z_FCNM_S = b.Z_FCNM_S         ");
//        query.append("         ,a.Z_EQNM = b.Z_EQNM             ");
//        query.append("         ,a.STOCK = b.STOCK               ");
//        query.append("         ,a.Z_FIXQ = b.Z_FIXQ             ");
//        query.append("         ,a.VERPR_AVG = b.VERPR_AVG       ");
//        query.append("         ,a.VERPR_AVG = b.VERPR_AVG       ");
//        query.append("WHEN NOT MATCHED THEN                     ");
//        query.append("  INSERT (                                ");
//        query.append("          a.ERPPTSTOCK_ID                 ");
//        query.append("         ,a.MATNR  ,a.MAKTX  ,a.WERKS     ");
//        query.append("         ,a.PSTAT  ,a.LGORT  ,a.LGOBE     ");
//        query.append("         ,a.LABST  ,a.VERPR  ,a.LGPBE  	");
//        query.append("         ,a.CHARG  ,a.CLABS  ,a.Z_UUSE  	");
//        query.append("         ,a.Z_USAFE  ,a.Z_GRD  ,a.Z_SEL  	");
//        query.append("         ,a.MEINS  ,a.WAERS  ,a.E_RTNTYP  ");
//        query.append("         ,a.E_RTNMSG,a.FVDT1 ,a.FVDT2		");
//        query.append("         ,a.CRE_DATE  ,a.CRE_TIME        	");
//        query.append("         ,a.Z_STD_C,a.Z_FCNM_S ,a.Z_EQNM	");
//        query.append("         ,a.STOCK  ,a.Z_FIXQ  ,a.VERPR_AVG");
//        query.append("         )                               	");
//        query.append("  VALUES (SQAERPPTSTOCK_ID.nextval	   	");
//        query.append("         ,b.MATNR  ,b.MAKTX  ,b.WERKS    	");
//        query.append("         ,b.PSTAT  ,b.LGORT  ,b.LGOBE    	");
//        query.append("         ,b.LABST  ,b.VERPR  ,b.LGPBE  	");
//        query.append("         ,b.CHARG  ,b.CLABS  ,b.Z_UUSE  	");
//        query.append("         ,b.Z_USAFE  ,b.Z_GRD  ,b.Z_SEL  	");
//        query.append("         ,b.MEINS  ,b.WAERS  ,b.E_RTNTYP  ");
//        query.append("         ,b.E_RTNMSG,b.FVDT1 ,b.FVDT2	    ");
//        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
//        query.append("         ,b.Z_STD_C,b.Z_FCNM_S ,b.Z_EQNM	");
//        query.append("         ,b.STOCK  ,b.Z_FIXQ  ,b.VERPR_AVG");
//        query.append("         )                               	");
        
        query.append("  INSERT INTO TXERPPTSTOCK(               ");
        query.append("          ERPPTSTOCK_ID                 ");
        query.append("         ,MATNR  ,MAKTX  ,WERKS     ");
        query.append("         ,PSTAT  ,LGORT  ,LGOBE     ");
        query.append("         ,LABST  ,VERPR  ,LGPBE  	");
        query.append("         ,CHARG  ,CLABS  ,Z_UUSE  	");
        query.append("         ,Z_USAFE  ,Z_GRD  ,Z_SEL  	");
        query.append("         ,MEINS  ,WAERS  ,E_RTNTYP  ");
        query.append("         ,E_RTNMSG,FVDT1 ,FVDT2		");
        query.append("         ,CRE_DATE  ,CRE_TIME        	");
        query.append("         ,Z_STD_C,Z_FCNM_S ,Z_EQNM	");
        query.append("         ,STOCK  ,Z_FIXQ  ,VERPR_AVG");
        query.append("         )                               	");
        query.append("  VALUES (SQAERPPTSTOCK_ID.nextval	   	");
        query.append("         ,?  ,?  ,?    					");
        query.append("         ,?  ,?  ,?    					");
        query.append("         ,?  ,?  ,?  						");
        query.append("         ,?  ,?  ,?  						");
        query.append("         ,?  ,?  ,?  						");
        query.append("         ,?  ,?  ,?  						");
        query.append("         ,?  ,?  ,?	    				");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         ,?  ,?  ,?						");
        query.append("         ,?  ,?  ,?						");
        query.append("         )                               	");
        
        Object[] objects = new Object[] {
    		table.getString("MATNR"), //자재번호
            table.getString("MAKTX"), //자재내역
            table.getString("WERKS"), //플랜트
            table.getString("PSTAT"), //유지보수상태
            table.getString("LGORT"), //저장위치
            table.getString("LGOBE"), //저장위치내역
            table.getString("LABST"), //평가된 사용가능재고 (저장위치별 자재량)
            table.getString("VERPR"), //이동평균가/주기단위가격
            table.getString("LGPBE"), //저장빈
            table.getString("CHARG"), //배치번호
            table.getString("CLABS"), //평가된 사용가능재고(배치번호별 자재량) 
            table.getString("Z_UUSE"), //운용수준
            table.getString("Z_USAFE"), //안전수준
            table.getString("Z_GRD"), //등급
            table.getString("Z_SEL"), //선정유무
            table.getString("MEINS"), //기본단위
            table.getString("WAERS"), //통화키
            rtnType,
            rtnMsg,
            table.getString("FVDT1"), //취득일
            table.getString("FVDT2"), //입고일
            table.getString("Z_STD_C"), //표준코드
            table.getString("Z_FCNM_S"), //시설명
            table.getString("Z_EQNM"), //장비명
            table.getString("STOCK"), //재고수준
            table.getString("Z_FIXQ"), //장착수량
            table.getString("VERPR_AVG") //평균단가
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateStock(String compNo, String I_MATNR, String I_WERKS) {
		QueryBuffer query = new QueryBuffer();
		
//		query.append("MERGE INTO TAPTSTOCK a                   			");
//		query.append("USING(    SELECT                          		");
//		query.append("                   MATNR,                			");
//		query.append("                   (SELECT y.part_id FROM TAPARTS y WHERE y.part_no = MATNR AND ROWNUM = 1) partId,	");
//		query.append("                   MAKTX,                			");
//		query.append("                   WERKS,                			");
//		query.append("                   PSTAT,                			");
//		query.append("                   LGORT,  						");
//		query.append("                   (SELECT x.wcode_id FROM TAWAREHOUSE x WHERE x.wcode = LGORT AND x.plant= WERKS AND rownum = 1) wcodeId,             	");
//		query.append("                   LGOBE,                			");
//		query.append("                   LABST,                			");
//		query.append("                   VERPR,                			");
//		query.append("                   LGPBE,                			");
//		query.append("                   CHARG, 						"); //배치코드
//		query.append("                   CASE UPPER(substr(CHARG,0,1)) 	");
//		query.append("                    WHEN 'A' THEN 'A' 			");
//		query.append("                    WHEN 'B' THEN 'B'				");
//		query.append("                    WHEN 'C' THEN 'C'				");
//		query.append("                    ELSE '' 						");
//		query.append("                   END partGrade,              	");
//		query.append("                   CLABS,                			");
//		query.append("                   Z_UUSE,               			");
//		query.append("                   Z_USAFE,              			");
//		query.append("                   Z_GRD,                			");
//		query.append("                   Z_SEL,                			");
//		query.append("                   MEINS,                			");
//		query.append("                   WAERS,                			");
//		query.append("                   FVDT1,                			");
//		query.append("                   FVDT2,                			");
//		query.append("                   E_RTNTYP,             			");
//		query.append("                   E_RTNMSG              			");
//		query.append("          FROM TXERPPTSTOCK                       ");
//		query.append("          WHERE 1 = 1                             ");
//		query.getAndQuery("MATNR", I_MATNR.trim());
//		query.getAndQuery("WERKS", I_WERKS.trim());
//		query.append("     ) b                    						");
//		query.append("ON(   a.part_id = b.partId     					");
//		query.append("    AND a.wcode_id = b.wcodeId					");
//		query.append("    AND a.part_grade = b.partGrade              	");
//		query.append("    AND a.charg = b.CHARG              			");
//		query.append("   )                                         		");
//		query.append("WHEN MATCHED THEN                         		");
//		query.append("  UPDATE SET                              		");
//		query.append("         a.stock_qty = b.CLABS					");
//		query.append("         ,a.bin_no = b.LGOBE						");
//		query.append("         ,a.unit_price = b.VERPR                	");
//		query.append("WHEN NOT MATCHED THEN                     		");
//		query.append("  INSERT (                                		");
//		query.append("          a.comp_no, a.wcode_ID                 	");
//		query.append("         ,a.part_id  ,a.part_grade  ,a.stock_qty  ");
//		query.append("         ,a.bin_no  ,a.unit_price   ,a.charg     	");
//		query.append("         ,a.rec_date                          	");
//		query.append("         )                                   		");
//		query.append("  VALUES (?         ,b.wcodeId         			");
//		query.append("         ,b.partId  ,b.partGrade  ,b.CLABS        ");
//		query.append("         ,b.LGOBE   ,b.VERPR      ,b.charg        ");
//		query.append("         ,b.FVDT2        							");
//		query.append("         )             							");
		
		query.append("INSERT INTO TAPTSTOCK(                     		");
		query.append("          comp_no, wcode_ID                 		");
		query.append("         ,part_id  ,part_grade  ,stock_qty  		");
		query.append("         ,bin_no  ,unit_price   ,charg     		");
		query.append("         ,rec_date                          		");
		query.append("         )                                   		");
		query.append("SELECT                          					");
		query.append("       ?                							");
		query.append("       ,(SELECT x.wcode_id FROM TAWAREHOUSE x WHERE x.wcode = LGORT AND x.plant= WERKS AND rownum = 1) wcodeId	");
		query.append("       ,(SELECT y.part_id FROM TAPARTS y WHERE y.part_no = MATNR AND ROWNUM = 1) partId	");
		query.append("       ,CASE UPPER(substr(CHARG,0,1)) 			");
		query.append("        	WHEN 'A' THEN 'A' 						");
		query.append("        	WHEN 'B' THEN 'B'						");
		query.append("        	WHEN 'C' THEN 'C'						");
		query.append("        	ELSE '' 								");
		query.append("        END partGrade              				");
		query.append("       ,CLABS                						");
		query.append("       ,LGOBE  			              			");
		query.append("       ,VERPR             			   			");
		query.append("       ,CHARG 									"); //배치코드
		query.append("       ,FVDT2                						");
		query.append("FROM TXERPPTSTOCK                     			");
		query.append("WHERE 1 = 1                           			");
		query.getAndQuery("MATNR", I_MATNR.trim());
		query.getAndQuery("WERKS", I_WERKS.trim());

		Object[] objects = new Object[] {
        		compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertPtRecLog(String i_MATNR, String i_WERKS, String i_LGORT, String z_FIXQ, String z_UUSE,
			String z_USAFE, String z_GRADE, String z_STD_C, String z_UQTY1, String z_UQTY2, String z_UQTY3,
			String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPPTRECLOG                                                 ");
        query.append("  (cre_date,       ERPPTRECLOG_ID,                                        ");
        query.append("   cre_time,       MATNR,                                                 ");
        query.append("   WERKS,          LGORT,                                                 ");
        query.append("   Z_FIXQ,         Z_UUSE,                                                ");
        query.append("   Z_USAFE,        Z_GRADE,                                               ");
        query.append("   Z_STD_C,        Z_UQTY1,                                               ");
        query.append("   Z_UQTY2,        Z_UQTY3,                                               ");
        query.append("   E_RTNTYP,       E_RTNMSG                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPPTRECLOG_ID.NEXTVAL,             	");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
        		i_MATNR,
        		i_WERKS,
        		i_LGORT,
        		z_FIXQ,
        		z_UUSE,
        		z_USAFE,
        		z_GRADE,
        		z_STD_C,
        		z_UQTY1,
        		z_UQTY2,
        		z_UQTY3,
        		rtnType,
        		rtnMsg
        };
            
         getJdbcTemplate().update(query.toString(), objects);
		
	}

	@Override
	public void insertRecPtRecLog(String i_MATNR, String i_WERKS, String i_LGORT, String z_SPDAT, String z_FRDAT,
			String vERPR, String mENGE, String z_REMK, String z_STAT, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXERPRECPTRECLOG                                              ");
        query.append("  (cre_date,       ERPRECPTRECLOG_ID,                                     ");
        query.append("   cre_time,       MATNR,                                                 ");
        query.append("   WERKS,          LGORT,                                                 ");
        query.append("   Z_SPDAT,        Z_FRDAT,                                               ");
        query.append("   VERPR,        	 MENGE,                                               	");
        query.append("   Z_REMK,         Z_STAT,                                       			");
        query.append("   E_RTNTYP,       E_RTNMSG                                               ");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPPTRECLOG_ID.NEXTVAL,             	");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
        		i_MATNR,
        		i_WERKS,
        		i_LGORT,
        		z_SPDAT,
        		z_FRDAT,
        		vERPR,
        		mENGE,
        		z_REMK,
        		z_STAT,
        		rtnType,
        		rtnMsg
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertPlant(JCoTable table, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();
		
        query.append("MERGE INTO TXERPPLANT a                  ");
        query.append("USING(    SELECT                         ");                                                                 
        query.append("                  ? WERKS,               ");     //자재번호                                                                       
        query.append("                  ? NAME1                ");     //플랜트      
        query.append("          FROM DUAL) b                   ");
        query.append("ON(   a.WERKS = b.WERKS                  ");
        query.append("   )       					  	       ");
        query.append("WHEN MATCHED THEN                        ");
        query.append("  UPDATE SET                             ");  
        query.append("         a.NAME1 = b.NAME1               ");
        query.append("WHEN NOT MATCHED THEN                    ");
        query.append("  INSERT (                               ");
        query.append("         cre_date,       ERPPLANT_ID,    ");
        query.append("         cre_time,       WERKS,          ");
        query.append("         NAME1,                          ");
        query.append("         E_RTNTYP,       E_RTNMSG        ");
        query.append("         )                               ");
        query.append("  VALUES (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPPLANT_ID.NEXTVAL,	       ");
        query.append("          TO_CHAR(SYSDATE, 'HH24MISS'),   b.WERKS,                       ");
        query.append("          b.NAME1,                                                       ");
        query.append("          ?,              ?                                        	   ");
        query.append("         )                              								   ");
        
        Object[] objects = new Object[] {
        		table.getString("WERKS"), //플랜트
                table.getString("NAME1"),
                rtnType,
                rtnMsg
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updatePlant(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("MERGE INTO TAPLANT a                                  ");
		query.append("USING(    SELECT                                  	");
		query.append("                   WERKS,								");
		query.append("                   NAME1                            	");
		query.append("          FROM TXERPPLANT) b                    		");
		query.append("ON(   a.plant = b.WERKS                               ");
		query.append("   )                                                 	");
		query.append("WHEN MATCHED THEN                                 	");
		query.append("  UPDATE SET                                      	");
		query.append("         a.description = b.NAME1                      ");
		query.append("WHEN NOT MATCHED THEN                             	");
		query.append("  INSERT (                                        	");
		query.append("          a.comp_no, a.plant                     		");
		query.append("         ,a.description  ,a.is_use                	");
		query.append("         )                                           	");
		query.append("  VALUES (?         ,b.WERKS   						");
		query.append("         ,b.NAME1  ,'Y'           					");
		query.append("         )                                         	");


		Object[] objects = new Object[] {
        		compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertWarehouse(JCoTable table, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXERPWAREHOUSE a               ");
        query.append("USING(    SELECT                          ");                                                                 
        query.append("                  ? WERKS,                ");     //                                                                     
        query.append("                  ? LGORT,                ");     //      
        query.append("                  ? LGOBE,                ");     //
        query.append("                  ? E_RTNTYP,             ");     //
        query.append("                  ? E_RTNMSG              ");     //
        query.append("          FROM DUAL) b                    ");
        query.append("ON(   a.WERKS = b.WERKS                   ");
        query.append("  AND a.LGORT = b.LGORT                   ");
        query.append("   )       					  	        ");
        query.append("WHEN MATCHED THEN                         ");
        query.append("  UPDATE SET                              ");  
        query.append("         a.LGOBE = b.LGOBE                ");
        query.append("WHEN NOT MATCHED THEN                     ");
        query.append("  INSERT (                                ");
        query.append("          a.ERPWAREHOUSE_ID               ");
        query.append("         ,a.WERKS      ,a.LGORT   ,a.LGOBE");
        query.append("         ,a.E_RTNTYP   ,a.E_RTNMSG    	");
        query.append("         ,a.CRE_DATE   ,a.CRE_TIME        ");
        query.append("         )                               	");
        query.append("  VALUES (SQAERPWAREHOUSE_ID.nextval	   	");
        query.append("         ,b.WERKS      ,b.LGORT   ,b.LGOBE");
        query.append("         ,b.E_RTNTYP   ,b.E_RTNMSG     	");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         )                               ");
        
        Object[] objects = new Object[] {
                
                table.getString("WERKS"), //플랜트
                table.getString("LGORT"), //저장위치
                table.getString("LGOBE"), //저장위치내역
                rtnType,
                rtnMsg
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateWarehouse(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAWAREHOUSE a               		");
		query.append("USING(    SELECT                          	");
		query.append("                  WERKS,                		");
		query.append("                  LGORT,                		");
		query.append("                  LGOBE                       ");
		query.append("          FROM TXERPWAREHOUSE x ) b           ");
		query.append("ON(   a.plant = b.WERKS                   	");
		query.append("  AND a.wcode = b.LGORT                   	");
		query.append("   )                                         	");
		query.append("WHEN MATCHED THEN                         	");
		query.append("  UPDATE SET                              	");
		query.append("         a.wname = b.LGOBE                	");
		query.append("WHEN NOT MATCHED THEN                     	");
		query.append("  INSERT (                                	");
		query.append("          a.comp_no    ,a.wcode_id            ");
		query.append("         ,a.wcode      ,a.wname   ,a.wh_type	");
		query.append("         ,a.is_use     ,a.plant   ,a.wh_categ ");
		query.append("         )                                   	");
		query.append("  VALUES (?            ,SQAWCODE_ID.nextval   ");
		query.append("         ,b.LGORT      ,b.LGOBE   ,'ERP'		");
		query.append("         ,'Y'          ,b.WERKS   ,'PART'     ");
		query.append("         )                               	    ");

        
        Object[] objects = new Object[] {
        		compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertEmp(JCoTable table, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXERPEMP a                   			");
        query.append("USING(    SELECT                          		");                                                                 
        query.append("                  SUBSTR(TRIM(?),4) PERNR,       		");     //                                                                     
        query.append("                  TRIM(?) ENAME,                		");     //      
        query.append("                  TRIM(?) ORGEH,                		");     //
        query.append("                  TRIM(?) ORGEH_NM,                		");     //
        query.append("                  TRIM(?) ZRANK,                		");     //
        query.append("                  TRIM(?) ZRANKID,                		");     //
        query.append("                  TRIM(?) ZPOS,                			");     //
        query.append("                  TRIM(?) ZPOSID,                		");     //
        query.append("                  TRIM(?) ZJIKUN,                		");     //
        query.append("                  TRIM(?) ZJIKUN_NM,                	");     //
        query.append("                  TRIM(?) ZJIKMU,                		");     //
        query.append("                  TRIM(?) ZJIKMUID,               		");     //
        query.append("                  TRIM(?) ZMGK,              			");     //
        query.append("                  TRIM(?) ZMGKID,                		");     //
        query.append("                  TRIM(?) ZMGKSUB,                		");     //
        query.append("                  TRIM(?) DAT01,                		");     //
        query.append("                  TRIM(?) DAT05,                		");     //
        query.append("                  TRIM(?) DAT02,                		");     //
        query.append("                  TRIM(?) DAT03,                		");     //
        query.append("                  TRIM(?) DAT06,                		");     //
        query.append("                  TRIM(?) SCHKZ,                		");     //
        query.append("                  TRIM(?) AWART,                		");     //
        query.append("                  TRIM(?) ATEXT,                		");     //
        query.append("                  TRIM(?) NUM01,                		");     //
        query.append("                  TRIM(?) STAT2,                		");     //
        query.append("                  TRIM(?) STAT2_NM,               		");     //
        query.append("                  TRIM(?) JIK_DAT,              		");     //
        query.append("                  TRIM(?) HU_DAT,                		");     //
        query.append("                  TRIM(?) BOK_DAT,                		");     //
        query.append("                  TRIM(?) E_RTNTYP,             		");     //
        query.append("                  TRIM(?) E_RTNMSG              		");     //
        query.append("          FROM DUAL) b                    		");
        query.append("ON(   a.PERNR = b.PERNR                   		");
        query.append("   )       					  	        		");
        query.append("WHEN MATCHED THEN                         		");
        query.append("  UPDATE SET                              		");  
        query.append("         a.ENAME = b.ENAME                		");
        query.append("         ,a.ORGEH = b.ORGEH                		");
        query.append("         ,a.ORGEH_NM = b.ORGEH_NM                	");
        query.append("         ,a.ZRANK = b.ZRANK                		");
        query.append("         ,a.ZRANKID = b.ZRANKID                	");
        query.append("         ,a.ZPOS = b.ZPOS                			");
        query.append("         ,a.ZPOSID = b.ZPOSID                		");
        query.append("         ,a.ZJIKUN = b.ZJIKUN                		");
        query.append("         ,a.ZJIKUN_NM = b.ZJIKUN_NM               ");
        query.append("         ,a.ZJIKMU = b.ZJIKMU                		");
        query.append("         ,a.ZJIKMUID = b.ZJIKMUID                	");
        query.append("         ,a.ZMGK = b.ZMGK                			");
        query.append("         ,a.ZMGKID = b.ZMGKID               		");
        query.append("         ,a.ZMGKSUB = b.ZMGKSUB                	");
        query.append("         ,a.DAT01 = b.DAT01                		");
        query.append("         ,a.DAT05 = b.DAT05                		");
        query.append("         ,a.DAT02 = b.DAT02                		");
        query.append("         ,a.DAT03 = b.DAT03                		");
        query.append("         ,a.DAT06 = b.DAT06                		");
        query.append("         ,a.SCHKZ = b.SCHKZ                		");
        query.append("         ,a.AWART = b.AWART                		");
        query.append("         ,a.ATEXT = b.ATEXT                		");
        query.append("         ,a.NUM01 = b.NUM01                		");
        query.append("         ,a.STAT2 = b.STAT2                		");
        query.append("         ,a.STAT2_NM = b.STAT2_NM                	");
        query.append("         ,a.JIK_DAT = b.JIK_DAT                	");
        query.append("         ,a.HU_DAT = b.HU_DAT                		");
        query.append("         ,a.BOK_DAT = b.BOK_DAT                	");
        query.append("WHEN NOT MATCHED THEN                     		");
        query.append("  INSERT (                                		");
        query.append("          a.ERPEMP_ID                 			");
        query.append("         ,a.PERNR     ,a.ENAME    ,a.ORGEH     	");
        query.append("         ,a.ORGEH_NM  ,a.ZRANK    ,a.ZRANKID     	");
        query.append("         ,a.ZPOS      ,a.ZPOSID   ,a.ZJIKUN  		");
        query.append("         ,a.ZJIKUN_NM ,a.ZJIKMU   ,a.ZJIKMUID  	");
        query.append("         ,a.ZMGK      ,a.ZMGKID   ,a.ZMGKSUB  	");
        query.append("         ,a.DAT01     ,a.DAT05    ,a.DAT02  		");
        query.append("         ,a.DAT03     ,a.DAT06    ,a.SCHKZ  		");
        query.append("         ,a.AWART     ,a.ATEXT    ,a.NUM01  		");
        query.append("         ,a.STAT2     ,a.STAT2_NM ,a.JIK_DAT  	");
        query.append("         ,a.HU_DAT    ,a.BOK_DAT    				");
        query.append("         ,a.E_RTNTYP  ,a.E_RTNMSG    				");
        query.append("         ,a.CRE_DATE  ,a.CRE_TIME        			");
        query.append("         )                               			");
        query.append("  VALUES (SQAERPEMP_ID.nextval	   				");
        query.append("         ,b.PERNR     ,b.ENAME    ,b.ORGEH     	");
        query.append("         ,b.ORGEH_NM  ,b.ZRANK    ,b.ZRANKID     	");
        query.append("         ,b.ZPOS      ,b.ZPOSID   ,b.ZJIKUN  		");
        query.append("         ,b.ZJIKUN_NM ,b.ZJIKMU   ,b.ZJIKMUID  	");
        query.append("         ,b.ZMGK      ,b.ZMGKID   ,b.ZMGKSUB  	");
        query.append("         ,b.DAT01     ,b.DAT05    ,b.DAT02  		");
        query.append("         ,b.DAT03     ,b.DAT06    ,b.SCHKZ  		");
        query.append("         ,b.AWART     ,b.ATEXT    ,b.NUM01  		");
        query.append("         ,b.STAT2     ,b.STAT2_NM ,b.JIK_DAT  	");
        query.append("         ,b.HU_DAT    ,b.BOK_DAT    				");
        query.append("         ,b.E_RTNTYP  ,b.E_RTNMSG    				");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         )                               			");
        
        Object[] objects = new Object[] {
                
        		table.getString("PERNR"), //사원번호
                table.getString("ENAME"), //사원또는 지원자의 포맷된 이름
                table.getString("ORGEH"), //조직단위
                table.getString("ORGEH_NM"), //조직명
                table.getString("ZRANK"), //직급
                table.getString("ZRANKID"), //직급명
                table.getString("ZPOS"), //직위
                table.getString("ZPOSID"), //직위명
                table.getString("ZJIKUN"), //직군
                table.getString("ZJIKUN_NM"), //직군명
                table.getString("ZJIKMU"), //직무
                table.getString("ZJIKMUID"), //직무명
                table.getString("ZMGK"), //직렬
                table.getString("ZMGKID"), //직렬명
                table.getString("ZMGKSUB"), //세부직렬
                table.getString("DAT01").replaceAll("[^0-9]", ""), //최초입사일
                table.getString("DAT05").replaceAll("[^0-9]", ""), //임용일
                table.getString("DAT02").replaceAll("[^0-9]", ""), //승진일(현직급)
                table.getString("DAT03").replaceAll("[^0-9]", ""), //보직일(현직급)
                table.getString("DAT06").replaceAll("[^0-9]", ""), //근무지정일
                table.getString("SCHKZ"), //근무일정규칙
                table.getString("AWART"), //근무/휴무유형
                table.getString("ATEXT"), //근무/휴무 유형 텍스트
                table.getString("NUM01"), //통신번호
                table.getString("STAT2"), //고용상태
                table.getString("STAT2_NM"), //고용상태명
                table.getString("JIK_DAT"), //직위해제일
                table.getString("HU_DAT"), //휴무일
                table.getString("BOK_DAT"), //복직일
                rtnType,
                rtnMsg
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateEmp(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("MERGE INTO TAEMP a                               		");
		query.append("USING(    SELECT                                  	");
		query.append("                  PERNR,   --emp_no            		");
		query.append("                  ENAME,  --emp_name                  ");
		query.append("                  ORGEH,								");
		query.append("                  (SELECT x.dept_id FROM TADEPT x WHERE x.dept_no = ORGEH) deptId,  --dept_id                     	");
		query.append("                  ORGEH_NM,                        	");
		query.append("                  ZRANK,                        		");
		query.append("                  ZRANKID,-- position                 ");
		query.append("                  ZPOS,                       		");
		query.append("                  ZPOSID,           --grade           ");
		query.append("                  ZJIKUN,                        		");
		query.append("                  ZJIKUN_NM,        --occ_grooup      ");
		query.append("                  ZJIKMU,                        		");
		query.append("                  ZJIKMUID,     --duty_job            ");
		query.append("                  ZMGK,                          		");
		query.append("                  ZMGKID,            --occ_affil      ");
		query.append("                  ZMGKSUB,                        	");
		
		query.append("                  REGEXP_REPLACE(DAT01,'[^0-9]') DAT01, ");
		query.append("                  REGEXP_REPLACE(DAT05,'[^0-9]') DAT05, ");
		query.append("                  REGEXP_REPLACE(DAT02,'[^0-9]') DAT02, ");
		query.append("                  REGEXP_REPLACE(DAT03,'[^0-9]') DAT03, ");
		query.append("                  REGEXP_REPLACE(DAT06,'[^0-9]') DAT06, ");
//		query.append("                  replace(DAT01,'-','') DAT01,        ");
//		query.append("                  replace(DAT05,'-','') DAT05,        ");
//		query.append("                  DAT02,                        		");
//		query.append("                  DAT03,                        		");
//		query.append("                  DAT06,                        		");
		
		query.append("                  SCHKZ,                        		");
		query.append("                  AWART,                        		");
		query.append("                  ATEXT,          --work_type         ");
		query.append("                  NUM01,                        		");
		query.append("                  DECODE(STAT2,'3','Y','N') STAT2, -- is_join	");
		query.append("                  STAT2_NM,                       	");
		query.append("                  JIK_DAT,                     --  	");
		query.append("                  HU_DAT,                        		");
		query.append("                  BOK_DAT                            	");
		query.append("          FROM TXERPEMP                               ");
//		query.append("          WHERE STAT2 = '3'                           ");  //재직자만 업로드 
		query.append("          ) b                            				");
		query.append("ON(   a.emp_no = b.PERNR                           	");
		query.append("   )                                                 	");
		query.append("WHEN MATCHED THEN                                 	");
		query.append("  UPDATE SET                                      	");
		query.append("         a.emp_name = b.ENAME                        	");
		query.append("         ,a.dept_id = b.deptId                        ");
		query.append("         ,a.position = b.ZRANKID                    	");
		query.append("         ,a.grade = b.ZPOSID                        	");
		query.append("         ,a.occ_group = b.ZJIKUN_NM                   ");
		query.append("         ,a.duty_job = b.ZJIKMUID                     ");
		query.append("         ,a.occ_affil = b.ZMGKID                      ");
		query.append("         ,a.join_date = b.DAT01                       ");
		query.append("         ,a.hire_date = b.DAT05               	    ");
		query.append("         ,a.work_type = b.ATEXT                       ");
		query.append("         ,a.is_join = b.STAT2							");
		query.append("         ,a.m_phone = b.NUM01                       	");
		query.append("WHEN NOT MATCHED THEN                             	");
		query.append("  INSERT (                                        	");
		query.append("          a.comp_no    ,a.emp_id       ,a.dept_id     ");
		query.append("         ,a.emp_no     ,a.emp_name     ,a.position    ");
		query.append("         ,a.grade  	 ,a.occ_group    ,a.duty_job    ");
		query.append("         ,a.occ_affil  ,a.join_date    ,a.hire_date	");
		query.append("         ,a.work_type  ,a.is_join      ,a.m_phone   	");
		query.append("         )                                           	");
		query.append("  VALUES (?            ,SQAEMP_ID.nextval     ,deptId ");
		query.append("         ,b.PERNR      ,b.ENAME        ,b.ZRANKID     ");
		query.append("         ,b.ZPOSID     ,b.ZJIKUN_NM    ,b.ZJIKMUID    ");
		query.append("         ,b.ZMGKID     ,b.DAT01        ,b.DAT05       ");
		query.append("         ,b.ATEXT      ,b.STAT2        ,b.NUM01     	");
		query.append("         )                                           	");

        
        Object[] objects = new Object[] {
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertEmpCert(JCoTable table, String rtnType, String rtnMsg) 
	{
		QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXERPEMPCERT a                   		");
        query.append("USING(    SELECT                          		");                                                                 
        query.append("                  TRIM(?) PERNR,                		");     //사원번호                                                                 
        query.append("                  TRIM(?) BEGDA,                		");     //      
        query.append("                  TRIM(?) ZQSH,                			");     //취득분야
        query.append("                  TRIM(?) ZQSHID,                		");     //
        query.append("                  TRIM(?) ZQITEM,                		");     //자격종목
        query.append("                  TRIM(?) ZQITEMID,                		");     //
        query.append("                  TRIM(?) ZQGRADE,                		");     //자격등급
        query.append("                  TRIM(?) ZQGRADEID,                	");     //
        query.append("                  TRIM(?) ZQDATE,                		");     //
        query.append("                  TRIM(?) ZQVDATE,                		");     //
        query.append("                  TRIM(?) ZQIDNO,                		");     //
        query.append("                  TRIM(?) ZQCHECK,               		");     //
        query.append("                  TRIM(?) ZQOFFORD,              		");     //
        query.append("                  TRIM(?) ZDOCID,                		");     //
        query.append("                  TRIM(?) E_RTNTYP,             		");     //
        query.append("                  TRIM(?) E_RTNMSG              		");     //
        query.append("          FROM DUAL) b                    		");
        query.append("ON(   a.PERNR = b.PERNR                   		");
        query.append("  AND a.ZQSH = b.ZQSH                   			");
        query.append("  AND a.ZQITEM = b.ZQITEM                   		");
        query.append("  AND a.ZQGRADE = b.ZQGRADE                   	");
        query.append("   )       					  	        		");
        query.append("WHEN MATCHED THEN                         		");
        query.append("  UPDATE SET                              		");  
        query.append("         a.ZQSHID = b.ZQSHID                		");
        query.append("WHEN NOT MATCHED THEN                     		");
        query.append("  INSERT (                                		");
        query.append("          a.ERPEMPCERT_ID                 		");
        query.append("         ,a.PERNR     ,a.BEGDA     ,a.ZQSH     	");
        query.append("         ,a.ZQSHID  	,a.ZQITEM    ,a.ZQITEMID    ");
        query.append("         ,a.ZQGRADE   ,a.ZQGRADEID ,a.ZQDATE      ");
        query.append("         ,a.ZQVDATE   ,a.ZQIDNO    ,a.ZQCHECK  	");
        query.append("         ,a.ZQOFFORD  ,a.ZDOCID   				");
        query.append("         ,a.E_RTNTYP  ,a.E_RTNMSG    				");
        query.append("         ,a.CRE_DATE  ,a.CRE_TIME        			");
        query.append("         )                               			");
        query.append("  VALUES (SQAERPEMPCERT_ID.nextval	   			");
        query.append("         ,b.PERNR     ,b.BEGDA     ,b.ZQSH     	");
        query.append("         ,b.ZQSHID  	,b.ZQITEM    ,b.ZQITEMID    ");
        query.append("         ,b.ZQGRADE   ,b.ZQGRADEID ,b.ZQDATE      ");
        query.append("         ,b.ZQVDATE   ,b.ZQIDNO    ,b.ZQCHECK  	");
        query.append("         ,b.ZQOFFORD  ,b.ZDOCID   				");
        query.append("         ,b.E_RTNTYP  ,b.E_RTNMSG    				");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         )                               			");
        
        Object[] objects = new Object[] {
                
        		table.getString("PERNR"), //사원번호
                table.getString("BEGDA"), //시작일
                table.getString("ZQSH"), //취득분야
                table.getString("ZQSHID"), //취득분야명
                table.getString("ZQITEM"), //자격종목
                table.getString("ZQITEMID"), //자격종목명
                table.getString("ZQGRADE"), //자격등급
                table.getString("ZQGRADEID"), //자격등급명
                table.getString("ZQDATE"), //신고일
                table.getString("ZQVDATE"), //자격유효일
                table.getString("ZQIDNO"), //자격번호
                table.getString("ZQCHECK"), //자격가점여부
                table.getString("ZQOFFORD"), //자격발령처
                table.getString("ZDOCID"), //문서번호
                rtnType,
                rtnMsg
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertRecPt(JCoTable table, String rtnType, String rtnMsg, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXRECPTSTOCK a                   		");
        query.append("USING(    SELECT                          		");                                                                 
        query.append("                  TRIM(?) WERKS,                	");     //                                                                     
        query.append("                  TRIM(?) LGORT,                  ");     //      
        query.append("                  TRIM(?) MATNR,                	");     //
        query.append("                  (SELECT x.part_id FROM TAPARTS x WHERE x.part_no = TRIM(?) AND x.comp_no = ?) partId,");
        query.append("                  TRIM(?) MAKTX,                	");     //
        query.append("                  TRIM(?) Z_SPDAT,                ");     //
        query.append("                  TRIM(?) Z_SEQNO,                ");     //
        query.append("                  TRIM(?) SAKTO,                	");     //
        query.append("                  TRIM(?) Z_FRDAT,                ");     //
        query.append("                  TRIM(?) Z_USDAT,                ");     //
        query.append("                  TRIM(?) Z_LGORT,                ");     //
        query.append("                  TRIM(?) Z_WERKS,                ");     //
        query.append("                  TRIM(?) Z_STAT,               	");     //
        query.append("                  TRIM(?) VERPR,              	");     //
        query.append("                  TRIM(?) PEINH,                	");     //
        query.append("                  TRIM(?) Z_REMK,                	");     //
        query.append("                  TRIM(?) E_RTNTYP,             	");     //
        query.append("                  TRIM(?) E_RTNMSG              	");     //
        query.append("          FROM DUAL) b                    		");
        query.append("ON(   a.WERKS = b.WERKS                   		");
        query.append("  AND a.LGORT = b.LGORT                   		");
        query.append("  AND a.MATNR = b.MATNR                   		");
        query.append("  AND a.Z_SPDAT = b.Z_SPDAT                   	");
        query.append("  AND a.Z_SEQNO = b.Z_SEQNO                   	");
        query.append("   )       					  	        		");
        query.append("WHEN MATCHED THEN                         		");
        query.append("  UPDATE SET                              		");  
        query.append("         a.MAKTX = b.MAKTX                		");
        query.append("         ,a.part_id = b.partId               		");
        query.append("WHEN NOT MATCHED THEN                     		");
        query.append("  INSERT (                                		");
        query.append("          a.comp_no                          		");
        query.append("         ,a.WERKS     ,a.LGORT    ,a.MATNR     	");
        query.append("         ,a.MAKTX     ,a.Z_SPDAT  ,a.Z_SEQNO     	");
        query.append("         ,a.SAKTO     ,a.Z_FRDAT  ,a.Z_USDAT  	");
        query.append("         ,a.Z_LGORT   ,a.Z_WERKS  ,a.Z_STAT  		");
        query.append("         ,a.VERPR     ,a.PEINH    ,a.Z_REMK  		");
        query.append("         ,a.E_RTNTYP  ,a.E_RTNMSG ,a.part_id  	");
        query.append("         ,a.CRE_DATE  ,a.CRE_TIME        			");
        query.append("         )                               			");
        query.append("  VALUES (?                                    	");
        query.append("         ,b.WERKS     ,b.LGORT    ,b.MATNR     	");
        query.append("         ,b.MAKTX     ,b.Z_SPDAT  ,b.Z_SEQNO     	");
        query.append("         ,b.SAKTO     ,b.Z_FRDAT  ,b.Z_USDAT  	");
        query.append("         ,b.Z_LGORT   ,b.Z_WERKS  ,b.Z_STAT  		");
        query.append("         ,b.VERPR     ,b.PEINH    ,b.Z_REMK  		");
        query.append("         ,b.E_RTNTYP  ,b.E_RTNMSG ,b.partId		");
        query.append("         ,TO_CHAR(SYSDATE, 'yyyymmdd'),TO_CHAR(SYSDATE, 'HH24MISS')");
        query.append("         )                               			");
        
        Object[] objects = new Object[] {
                
        		table.getString("WERKS"), //플랜트
                table.getString("LGORT"), //저장위치
                table.getString("MATNR"), //자재번호
                table.getString("MATNR"), //자재번호
                compNo, //회사번호
                table.getString("MAKTX"), //자재내역
                table.getString("Z_SPDAT"), //등재일
                table.getString("Z_SEQNO"), //순번
                table.getString("SAKTO"), //G/L계정번호
                table.getString("Z_FRDAT"), //취득일
                table.getString("Z_USDAT"), //재활용일자
                table.getString("Z_LGORT"), //저장위치
                table.getString("Z_WERKS"), //플랜트
                table.getString("Z_STAT"), //상태 ('' 재활용가능)
                table.getString("VERPR"), //단가
                table.getString("PEINH"), //가격단위
                table.getString("Z_REMK"), //비고
                rtnType,
                rtnMsg,
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertRecPtIssLog(String wERKS, String lGORT, String mATNR, String z_SPDAT, String z_SEQNO,
			String rtnType, String rtnMsg, String compNo, String z_USDAT) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXRECPTISSLOG                                                 ");
        query.append("  (cre_date,      RECPTISSLOG_ID,                                         ");
        query.append("   cre_time,      WERKS,                                                 	");
        query.append("   LGORT,       	MATNR,													");
        query.append("   Z_SPDAT,       S_STAT,													");
        query.append("   Z_USDAT,      	Z_WERKS,												");
        query.append("   Z_LGORT,     	Z_SEQNO,                                                ");
        query.append("   E_RTNTYP,      E_RTNMSG                                               	");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'), SQAERPPLANT_ID.NEXTVAL,                  ");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,             ?,                                                      ");
        query.append("   ?,             ?,                                                      ");
        query.append("   ?,             ?,                                                      ");
        query.append("   ?,             ?,                                                      ");
        query.append("   ?,             ?                                                       ");
        query.append("  )                                              							");


        objects = new Object[] {
        		wERKS,
        		lGORT,
        		mATNR,
        		z_SPDAT,
        		"",
        		z_USDAT,
        		wERKS,
        		lGORT,
        		z_SEQNO,
                rtnType,
                rtnMsg
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void getEduCrs(String compNo) {
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAEDUCRSLST a                  			");
		query.append("USING(    SELECT                         				");
		query.append("                  x.crs_code,         					");
		query.append("                  x.sq_year,               				");
		query.append("                  x.sq_no,               				");
		query.append("                  x.sq_curm_nm               			");
		query.append("          FROM EHRD_VW_CRS x INNER JOIN (	");
		query.append("                                         SELECT DISTINCT k.crs_code,											");
		query.append("                                         		  MAX(k.sq_year) over (partition by k.crs_code) sq_year,		");
		query.append("                                                MAX(k.sq_no) over (partition by k.crs_code, k.sq_year) sq_no	");
		query.append("                                         FROM   EHRD_VW_CRS k	");
		query.append("                                        ) y ON x.crs_code = y.crs_code AND x.sq_year = y.sq_year AND x.sq_no = y.sq_no	");
		query.append("      ) b                   				            ");
		query.append("ON(   a.educrslst_no = b.crs_code                     ");
		query.append("   )                                                  ");
		query.append("WHEN MATCHED THEN                        	            ");
		query.append("  UPDATE SET                             	            ");
		query.append("         a.description = b.sq_curm_nm                 ");
		query.append("WHEN NOT MATCHED THEN                    	            ");
		query.append("  INSERT (                               	            ");
		query.append("          a.comp_no       ,a.educrslst_id             ");
		query.append("         ,a.educrslst_no  ,a.description  ,a.is_use   ");
		query.append("         ,a.is_last_version  ,a.revision_status       ");
		query.append("         )                               				");
		query.append("  VALUES (?,    SQAeducrslst_id.nextval,           	");
		query.append("          b.crs_code,      b.sq_curm_nm,      'Y',    ");
		query.append("          'Y',      'C'								");
		query.append("         )                               				");

        
        Object[] objects = new Object[] {
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void getEduOpenCrs(String compNo) {
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAEDUUSRPLAN a                  		");
		query.append("USING(    SELECT                         	");
		query.append("                  crs_code,    	");
		query.append("                  (SELECT x.educrslst_id FROM TAEDUCRSLST x WHERE x.educrslst_no = crs_code) educrslstId,            	");
		query.append("                  sq_year,               	");
		query.append("                  sq_no,               	");
		query.append("                  sq_curm_nm,   --과정명            	");
		query.append("                  sq_manage_dept_nm,               	");
		query.append("                  cp_code_name,       --훈련기관명        	");
		query.append("                  study_start_date,	");
		query.append("                  study_end_date,	");
		query.append("                  edu_etc,	");
		query.append("                  total_result,	");
		query.append("                  user_no,  --사번 	");
		query.append("                  (SELECT y.emp_id FROM TAEMP y WHERE y.emp_no = user_no) empId,	");
		query.append("                  admition_type_code,	");
		query.append("                  graduate_state_code,	");
		query.append("                  DECODE(graduate_state_code, '00','CT','02','CT','01','ED','03','FL','PL') eduplan_status,	");
		query.append("                  graduate_state_code_name,	");
		query.append("                  edctype,	");
		query.append("                  edctype_name,	");
		query.append("                  lec_no,	");
		query.append("                  lec_name                      	");
		query.append("          FROM EHRD_VW_AI_EDU_USER				");
		query.append("          order by crs_code, sq_year, sq_no		");
		query.append("          ) b                   					");
		query.append("ON(   a.educrslst_id = b.educrslstId            	");
		query.append("    AND a.emp_id = b.empId      	");
		query.append("   )                                        	");
		query.append("WHEN MATCHED THEN                        	");
		query.append("  UPDATE SET                             	");
		query.append("         a.eduplan_status = b.eduplan_status               	");
		query.append("WHEN NOT MATCHED THEN                    	");
		query.append("  INSERT (                               	");
		query.append("          a.comp_no, a.EDUUSRPLAN_ID                    	");
		query.append("         ,a.educrslst_id  ,a.description  ,a.educrslst_type    	");
		query.append("         ,a.edu_inst  ,a.emp_id  ,a.eduplan_status     	");
		query.append("         )                               	");
		query.append("  VALUES (?,       SQAEDUUSRPLAN_ID.nextval,           	");
		query.append("          b.educrslstId,      b.sq_curm_nm,      '',             	");
		query.append("          b.cp_code_name,      b.empId,      b.eduplan_status             	");
		query.append("         )                               	");


        
        Object[] objects = new Object[] {
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void getEduUserHist(String compNo) {
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAEDUUSRPLAN a                  		");
		query.append("USING(    SELECT                         	");
		query.append("                  crs_code,    	");
		query.append("                  (SELECT x.educrslst_id FROM TAEDUCRSLST x WHERE x.educrslst_no = crs_code and rownum = 1) educrslstId,            	");
		query.append("                  sq_year,               	");
		query.append("                  sq_no,               	");
		query.append("                  sq_curm_nm,   --과정명            	");
		query.append("                  sq_manage_dept_nm,               	");
		query.append("                  cp_code_name,       --훈련기관명        	");
		query.append("                  study_start_date,	");
		query.append("                  study_end_date,	");
		query.append("                  edu_etc,	");
		query.append("                  total_result,	");
		query.append("                  user_no,  --사번 	");
		query.append("                  (SELECT y.emp_id FROM TAEMP y WHERE y.emp_no = TO_CHAR(user_no) AND rownum = 1) empId,	");
		query.append("                  admition_type_code,	");
		query.append("                  graduate_state_code,	");
		query.append("                  DECODE(graduate_state_code, '00','CT','02','CT','01','ED','03','FL','PL') eduplan_status,	");
		query.append("                  graduate_state_code_name,	");
		query.append("                  edcttype,	");
		query.append("                  edcttype_name,	");
		query.append("                  lec_no,	");
		query.append("                  lec_name                      	");
		query.append("          FROM EHRD_VW_AI_EDU_USER				");
		query.append("          order by crs_code, sq_year, sq_no		");
		query.append("          ) b                   					");
		query.append("ON(   a.educrslst_id = b.educrslstId            	");
		query.append("    AND a.emp_id = b.empId      	");
		query.append("   )                                        	");
		query.append("WHEN MATCHED THEN                        	");
		query.append("  UPDATE SET                             	");
		query.append("         a.eduplan_status = b.eduplan_status               	");
		query.append("WHEN NOT MATCHED THEN                    	");
		query.append("  INSERT (                               	");
		query.append("          a.comp_no, a.EDUUSRPLAN_ID                    	");
		query.append("         ,a.educrslst_id  ,a.description  ,a.educrslst_type    	");
		query.append("         ,a.edu_inst  ,a.emp_id  ,a.eduplan_status     	");
		query.append("         )                               	");
		query.append("  VALUES (?,       SQAEDUUSRPLAN_ID.nextval,           	");
		query.append("          b.educrslstId,      b.sq_curm_nm,      '',             	");
		query.append("          b.cp_code_name,      b.empId,      b.eduplan_status             	");
		query.append("         )                               	");


        
        Object[] objects = new Object[] {
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	public String[] getWcode(String wcodeId) 
	{
		QueryBuffer query = new QueryBuffer();

        query.append("SELECT				");
        query.append("      plant,			");
        query.append("      wcode			");
        query.append("FROM  TAWAREHOUSE		");
        query.append("WHERE 1 = 1			");
        query.append("  AND wcode_id = ?	");
        
        Object[] objects = new Object[] {
        		wcodeId
        };

        List resultList =  getJdbcTemplate().queryForList(query.toString(),objects);
        
        return QueryBuffer.singleRowToStringArray(resultList);
	}

	@Override
	public void updateSafetyStock(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
				
//		query.append("MERGE INTO TAPTSAFTYSTOCK a                       	");
//		query.append("USING(                                      			");
//		query.append("      SELECT                                     		");
//		query.append("             (SELECT y.part_id FROM TAPARTS y WHERE y.part_no = MATNR AND ROWNUM = 1) partId,            ");
//		query.append("             (SELECT x.wcode_id FROM TAWAREHOUSE x WHERE x.wcode = LGORT  AND rownum = 1) wcodeId,       ");
//		query.append("             MAX(Z_UUSE)  z_uuse,                     ");
//		query.append("             MAX(Z_USAFE) z_usafe,                    ");
//		query.append("             MAX(Z_FIXQ)  z_fixq,                     ");
//		query.append("             MAX(STOCK) 	stock,                	    ");
//		query.append("             MAX(Z_STD_C)  z_std_c,                   ");
//		query.append("             MAX(Z_FCNM_S) z_fcnm_s,                 	");
//		query.append("             MAX(Z_EQNM)  z_eqnm,       	            ");
//		query.append("             MAX(VERPR_AVG)  verpr_avg   	            ");
//		query.append("      FROM   TXERPPTSTOCK								");
//		query.append("      GROUP BY MATNR, LGORT             				");
//		query.append("      ) b                    							");
//		query.append("ON(   a.part_id = b.partId                         	");
//		query.append("    AND a.wcode_id = b.wcodeId                      	");
//		query.append("   )                                                 	");
//		query.append("WHEN MATCHED THEN                                 	");
//		query.append("  UPDATE SET                                      	");
//		query.append("         a.use_qty = b.Z_UUSE                    		");
//		query.append("         ,a.safty_qty = b.Z_USAFE                     ");
//		query.append("         ,a.att_qty = b.z_fixq	                    ");
//		query.append("         ,a.erp_stock_qty = b.stock                   ");
//		query.append("         ,a.erp_std_code = b.z_std_c                  ");
//		query.append("         ,a.erp_fc_name = b.z_fcnm_s                  ");
//		query.append("         ,a.erp_eq_name = b.z_eqnm                    ");
//		query.append("         ,a.erp_avg_price = b.verpr_avg               ");
//		query.append("WHEN NOT MATCHED THEN                             	");
//		query.append("  INSERT (                                        	");
//		query.append("          a.comp_no, a.wcode_id                     	");
//		query.append("         ,a.part_id  ,a.safty_qty  ,a.use_qty  		");
//		query.append("         ,a.att_qty  ,a.erp_stock_qty  ,a.erp_std_code");
//		query.append("         ,a.erp_fc_name  ,a.erp_eq_name ,a.erp_avg_price	");
//		query.append("         )                                           	");
//		query.append("  VALUES (?         ,b.wcodeId						");
//		query.append("         ,b.partId  ,b.Z_USAFE     ,b.Z_UUSE         	");
//		query.append("         ,b.z_fixq  ,b.stock  	,b.z_std_c			");
//		query.append("         ,b.z_fcnm_s  ,b.z_eqnm ,b.verpr_avg			");
//		query.append("         )                           					");

		query.append("INSERT INTO TAPTSAFTYSTOCK(                           	");
		query.append("          comp_no, wcode_id                     		");
		query.append("         ,part_id  ,safty_qty  ,use_qty  			");
		query.append("         ,att_qty  ,erp_stock_qty  ,erp_std_code	");
		query.append("         ,erp_fc_name  ,erp_eq_name ,erp_avg_price	");
		query.append("         )                                           		");
		query.append("SELECT                                     				");
		query.append("		 ?                                     				");
		query.append("       ,(SELECT x.wcode_id FROM TAWAREHOUSE x WHERE x.wcode = LGORT  AND rownum = 1) wcodeId       ");
		query.append("       ,(SELECT y.part_id FROM TAPARTS y WHERE y.part_no = MATNR AND ROWNUM = 1) partId            ");
		query.append("       ,MAX(Z_USAFE) z_usafe                    			");
		query.append("       ,MAX(Z_UUSE)  z_uuse                     			");
		query.append("       ,MAX(Z_FIXQ)  z_fixq                     			");
		query.append("       ,MAX(STOCK) 	stock                	    		");
		query.append("       ,MAX(Z_STD_C)  z_std_c                   			");
		query.append("       ,MAX(Z_FCNM_S) z_fcnm_s                 			");
		query.append("       ,MAX(Z_EQNM)  z_eqnm       	            		");
		query.append("       ,MAX(VERPR_AVG)  verpr_avg   	            		");
		query.append("FROM   TXERPPTSTOCK										");
		query.append("GROUP BY MATNR, LGORT             						");

		Object[] objects = new Object[] {
        		compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertSerPtIssLog(String i_MATNR, String i_WERKS, String i_LGORT, String i_CHARG, String empName,
			String i_BUDAT, String i_MENGE, String i_BWART, String title, String i_GRUND, String i_sernr,
			String i_serge, String serptisslogId) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXSERPTISSLOG                                                	");
        query.append("  (cre_date,       SERPTISSLOG_ID,                                       	");
        query.append("   cre_time,       MATNR,                                               	");
        query.append("   WERKS,          LGORT,                                               	");
        query.append("   CHARG,          SERNR,                                                 ");
        query.append("   WEMPE,          BUDAT,                                                 ");
        query.append("   MENGE,          BWART,                              					");
        query.append("   BKTXT,          GRUND                               					");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'),   ?,              						");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
        		serptisslogId
        		,i_MATNR   //자재번호
        		,i_WERKS  //플랜트
        		,i_LGORT  //저장위치
        		,i_CHARG
        		,i_sernr
        		,empName
        		,i_BUDAT
        		,i_MENGE
        		,i_BWART
        		,title
        		,i_GRUND
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateSerPtIssLog(String serptisslogId, String rtnType, String rtnMsg, String erpissNo,String erpYyyy) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TXSERPTISSLOG SET	            ");
        query.append("       RTNTYP         = ?,            ");
        query.append("       RTNMSG      	= ?,            ");
        query.append("       MBLNR          = ?,            ");
        query.append("       MJAHR          = ?             ");
    	query.append("WHERE  SERPTISSLOG_ID = ?	            ");
    	
    	Object[] objects = new Object[] {
    			rtnType,
    			rtnMsg,
    			erpissNo,
    			erpYyyy,
    			serptisslogId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void insertSerialParts(JCoTable table) 
	{
		QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
        
        query.append("INSERT INTO TXERPPTSERNR                                                	");
        query.append("  (cre_date,       WERKS,                                       			");
        query.append("   cre_time,       LGORT,                                               	");
        query.append("   CHARG,          MATNR,                                               	");
        query.append("   SERNR,          SERGE                                               	");
        query.append("  )   VALUES                                                              ");
        query.append("  (TO_CHAR(SYSDATE, 'yyyymmdd'),   ?,              						");
        query.append("   TO_CHAR(SYSDATE, 'HH24MISS'),   ?,                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?                                        				");
        query.append("  )                                                                       ");

        objects = new Object[] {
	            table.getString("WERKS") //플랜트
	            ,table.getString("LGORT") //저장위치
	            ,table.getString("CHARG") //배치번호
	            ,table.getString("MATNR") //자재번호
	            ,table.getString("SERNR") //일련번호
	            ,table.getString("SERGE") //제조사일련번호
        };
            
         getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateSerialParts(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAPTSERNR a                  	            ");
		query.append("USING(    SELECT                         	            ");
		query.append("                   MATNR,               	            ");
		query.append("                   WERKS,               	            ");
		query.append("                   LGORT,               	            ");
		query.append("                   CHARG,               	            ");
		query.append("                   SERNR,               	            ");
		query.append("                   SERGE,    							");
		query.append("                   (SELECT x.part_id FROM TAPARTS x WHERE x.part_no = MATNR AND x.is_use= 'Y' AND ROWNUM = 1)  partId,		");
		query.append("                   (SELECT y.wcode_id FROM TAWAREHOUSE y WHERE y.wcode = LGORT AND y.wh_type ='ERP')  wcodeId  ");
		query.append("          FROM TXERPPTSERNR) b                        ");
		query.append("ON(   A.part_id = b.partId							");
		query.append("      AND A.wcode_id = b.wcodeId						");
		query.append("      AND A.charg = b.charg							");
		query.append("      AND A.sernr = b.sernr                   		");
		query.append("   )                                                  ");
		query.append("WHEN MATCHED THEN                        	            ");
		query.append("  UPDATE SET                             	            ");
		query.append("         a.serge = b.SERGE                      		");
		query.append("WHEN NOT MATCHED THEN                    				");
		query.append("  INSERT (                               				");
		query.append("          a.comp_no   ,a.PTSERNR_ID          			");
		query.append("         ,a.PART_ID   ,a.wcode_id    ,a.sernr    		");
		query.append("         ,a.serge     ,a.charg       ,a.PTSERNR_STATUS");
		query.append("         )                               				");
		query.append("  VALUES ( ?          ,SQAPTSERNR_ID.nextval          ");
		query.append("          ,b.partId   ,b.wcodeId     ,b.sernr        	");
		query.append("          ,b.serge    ,b.charg       ,'W'         	"); //W: 대기, U 사용, R 수리, D 파기
		query.append("         )                               				");

        Object[] objects = new Object[] {                
        		compNo     
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void deleteSerialParts() {
		QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TXERPPTSERNR			              ");
    	
    	this.getJdbcTemplate().update(query.toString());
	}

	@Override
	public void deleteRecPt() {
		QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TXRECPTSTOCK			              ");
    	
    	this.getJdbcTemplate().update(query.toString());
	}

	@Override
	public void updateRecPt(String compNo) 
	{
		// TODO Auto-generated method stub
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TARECPTSTOCK A                  		");
		query.append("USING(    SELECT                         			");
		query.append("                  (SELECT x.wcode_id FROM TAWAREHOUSE x WHERE x.wcode= lgort) wcodeId		");
		query.append("                  ,y.part_id partId		");
		query.append("                  ,z_spdat spdate		");
		query.append("                  ,z_seqno  seqno        		");
		query.append("          FROM TXRECPTSTOCK x INNER JOIN TAPARTS y ON x.matnr = y.part_no AND y.is_use= 'Y'		");
		query.append("         ) b                   		");
		query.append("ON(   A.part_id = b.partId		");
		query.append("        AND A.wcode_id = b.wcodeId		");
		query.append("        AND A.spdate = b.spdate		");
		query.append("        AND A.seqno = b.seqno         		");
		query.append("   )                                        		");
		query.append("WHEN MATCHED THEN                        		");
		query.append("  UPDATE SET                             		");
		query.append("         A.recptstock_status = A.recptstock_status               		");
		query.append("WHEN NOT MATCHED THEN                    		");
		query.append("  INSERT (                               		");
		query.append("          A.RECPTSTOCK_ID                    		");
		query.append("         ,A.recptstock_status  ,A.part_id  ,A.wcode_id    		");
		query.append("         ,A.spdate  			 ,A.seqno    ,A.comp_no     		");
		query.append("         )                               		");
		query.append("  VALUES (SQARECPTSTOCK_ID.NEXTVAL           		");
		query.append("         ,'R'  				,b.partId  ,b.wcodeId    		");
		query.append("         ,b.spdate  			,b.seqno   ,?		");
		query.append("         )                               		");

        
        Object[] objects = new Object[] {
                
        		compNo
                
        };
        
        getJdbcTemplate().update(query.toString(), objects);

	}

	@Override
	public List<Map<String, String>> findRecPt(String compNo) 
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 									");
        query.append("       x.part_id||'' partId				");
        query.append("       ,x.wcode_id||'' wcodeId			");
        query.append("       ,y.recptstock_id||'' recptstockId	");
        query.append("FROM   TAPTSERNR x INNER JOIN TARECPTSTOCK y ON x.part_id = y.part_id AND x.wcode_id = y.wcode_id		");
        query.append(" AND   y.equip_id IS NULL			");

        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public void updatePtMstr(String partNo, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPARTS SET	            ");
        query.append("       is_serial_part = 'Y'       ");
    	query.append("WHERE  part_no = ?	            ");
    	query.append("  AND  is_use  = 'Y'	            ");
    	query.append("  AND  comp_no = ? 	            ");
    	
    	Object[] objects = new Object[] {
    			partNo
    			,compNo
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public List<Map<String, String>> findSerialParts(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT 									");
		query.append("       x.part_id||'' partId				");
		query.append("       ,x.wcode_id||'' wcodeId		    ");
		query.append("       ,sernr								");
		query.append("FROM   TAPTSERNR x 						");
		query.append("WHERE  NOT EXISTS 						");
		query.append("            (SELECT 1 					");
		query.append("             FROM   TAEQDEVICE y  		");
		query.append("             INNER JOIN TAEQUIPMENT z ON y.equip_id = z.equip_id		");
		query.append("             WHERE z.serial_no = x.sernr)	");
		query.append("  AND part_id IS NOT NULL					");
		query.append("  AND ptsernr_status = 'W'				");


        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public void insertErpDept(JCoTable table, String rtnType, String rtnMsg) 
	{
		// TODO Auto-generated method stub
				QueryBuffer query = new QueryBuffer();

				query.append("MERGE INTO txerpdept A               		    ");
				query.append("USING(    SELECT                     		    ");
				query.append("                  ? objid					    ");
				query.append("                  ,? endda				    ");
				query.append("                  ,? begda				    ");
				query.append("                  ,? stext        		    ");
				query.append("          FROM dual               		    ");
				query.append("         ) b                   			    ");
				query.append("ON(   A.objid = b.objid					    ");
				query.append("   )                                          ");
				query.append("WHEN MATCHED THEN                        		");
				query.append("  UPDATE SET                             		");
				query.append("         A.stext = b.stext               		");
				query.append("         ,A.begda = b.begda               	");
				query.append("         ,A.endda = b.endda               	");
				query.append("WHEN NOT MATCHED THEN                    		");
				query.append("  INSERT (                               		");
				query.append("          A.objid                    			");
				query.append("         ,A.endda  ,A.begda  ,A.stext    		");
				query.append("         )                               		");
				query.append("  VALUES (b.objid           					");
				query.append("         ,b.endda  ,b.begda  ,b.stext    		");
				query.append("         )                               		");
				
				Object[] objects = new Object[] {                
						table.getString("OBJID"), //부서코드
			            table.getString("ENDDA"), //
			            table.getString("BEGDA"), //
			            table.getString("STEXT") //부서명
		        };
		        
		        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void updateIssedSerialParts(String compNo) {
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAPTSERNR x										");
		query.append("       SET x.ptsernr_status = 'C'							");
		query.append("WHERE  NOT EXISTS ( SELECT 1 								");
		query.append("                    FROM   TXERPPTSERNR y INNER JOIN TAPARTS z ON y.matnr = z.part_no INNER JOIN TAWAREHOUSE c ON y.lgort = c.wcode AND c.wh_type = 'ERP'		");
		query.append("                    WHERE  x.part_id = z.part_id			");
		query.append("                      AND  x.charg = y.charg				");
		query.append("                      AND  x.wcode_id = c.wcode_id)		");
		query.append("  AND  x.ptsernr_status = 'W'								");
		query.append("  AND NOT EXISTS (										"); //재활용으로 등록된 Serial 자재는 제외
		query.append("                  SELECT 1 								");
		query.append("                  FROM   TARECPTSTOCK c					");
		query.append("                  WHERE c.recptstock_status = 'R'			");
		query.append("                    AND c.part_id = x.part_id				");
		query.append("                    AND c.wcode_id =  x.wcode_id			");
		query.append("                    AND c.serial_no = x.sernr				");
		query.append("                  )										");

        
        getJdbcTemplate().update(query.toString());
	}


	public void updateDept(String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("MERGE INTO TADEPT A                                     		");
		query.append("USING(    SELECT                                      		");
		query.append("                  OBJID,   --dept_no                    		");
		query.append("                  ENDDA,                   					");
		query.append("                  BEGDA,                                		");
		query.append("                  (SELECT x.dept_id FROM TADEPT x WHERE x.dept_no = OBJID) deptId,  --dept_id                         		");
		query.append("                  STEXT --dept Name                           ");
		query.append("          FROM TXERPDEPT                               		");
		query.append("          WHERE SUBSTR(ENDDA,0,4) = '9999'                    ");
		query.append("          ) b                                            		");
		query.append("ON(   A.dept_id = b.deptId                               		");
		query.append("   )                                                     		");
		query.append("WHEN MATCHED THEN                                     		");
		query.append("  UPDATE SET                                          		");
		query.append("         A.description = b.stext                            	");
		query.append("WHEN NOT MATCHED THEN                                 		");
		query.append("  INSERT (                                            		");
		query.append("          A.comp_no    ,A.dept_id                      		");
		query.append("         ,A.dept_no     ,A.description     ,A.p_dept_id    	");
		query.append("         ,A.dept_categ       ,A.is_use    ,A.ord_no    		");
		query.append("         ,A.wcode_id  ,A.is_lowest_lvl    ,A.plant    		");
		query.append("         ,A.twcode_id  ,A.erp_id       						");
		query.append("         )                                               		");
		query.append("  VALUES (?            ,SQADEPT_ID.NEXTVAL          			");
		query.append("         ,b.OBJID      ,b.STEXT        ,0     				");
		query.append("         ,''           ,'Y'            ,''    				");
		query.append("         ,''           ,'Y'            ,''       				");
		query.append("         ,''           ,''   									");
		query.append("         )                                               		");


        
        Object[] objects = new Object[] {
                compNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}
	
	public void deletePtStockIntf() 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("DELETE FROM TXERPPTSTOCK		");
		
		getJdbcTemplate().update(query.toString());
	}
	
	
	public void deleteStock(String compNo, String I_MATNR, String I_WERKS, String I_LGORT)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("DELETE FROM TAPTSTOCK		");
		query.append("WHERE 1=1					");
		
		if(!"".equals(I_MATNR.trim()) && null != I_MATNR.trim())
		{
			query.append("AND part_id = (SELECT part_id							");
			query.append("				 FROM TAPARTS							");
			query.append("				 WHERE comp_no = '"+compNo+"'			");
			query.append("				 AND part_no = '"+I_MATNR.trim()+"'		");
			query.append("				)										");
		}
		
		if(!"".equals(I_WERKS.trim()) && !"".equals(I_LGORT.trim()))
		{
			query.append("AND wcode_id = (SELECT wcode_id 						");
			query.append("				  FROM TAWAREHOUSE 						");
			query.append("				  WHERE comp_no = '"+compNo+"'			");
			query.append("				  AND plant = '"+I_WERKS.trim()+"'		");
			query.append("				  AND wcode = '"+I_LGORT.trim()+"'		");
			query.append("				)										");
		}
		
		getJdbcTemplate().update(query.toString());
	}
	
	public void deleteSaftyStock(String compNo, String I_MATNR, String I_WERKS, String I_LGORT)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("DELETE FROM TAPTSAFTYSTOCK		");
		query.append("WHERE 1=1					");
		
		if(!"".equals(I_MATNR.trim()) && null != I_MATNR.trim())
		{
			query.append("AND part_id = (SELECT part_id							");
			query.append("				 FROM TAPARTS							");
			query.append("				 WHERE comp_no = '"+compNo+"'			");
			query.append("				 AND part_no = '"+I_MATNR.trim()+"'		");
			query.append("				)										");
		}
		
		if(!"".equals(I_WERKS.trim()) && !"".equals(I_LGORT.trim()))
		{
			query.append("AND wcode_id = (SELECT wcode_id 						");
			query.append("				  FROM TAWAREHOUSE 						");
			query.append("				  WHERE comp_no = '"+compNo+"'			");
			query.append("				  AND plant = '"+I_WERKS.trim()+"'		");
			query.append("				  AND wcode = '"+I_LGORT.trim()+"'		");
			query.append("				)										");
		}
		
		getJdbcTemplate().update(query.toString());
	}

    @Override
    public void updateUser(String compNo)
    {
        QueryBuffer query = new QueryBuffer();
            
        query.append("MERGE INTO TAUSER a                                                       ");
        query.append("USING(                                                                    ");
        query.append("      SELECT                                                              ");
        query.append("              emp_id                                                      ");
        query.append("            , emp_no                                                      ");
        query.append("            , emp_name                                                    ");
        query.append("            , join_date                                                   ");
        query.append("            , is_join                                                     ");
        query.append("            , m_phone                                                     ");
        query.append("        FROM TAEMP                                                        ");
        query.append("       WHERE comp_no    = ?                                               ");
        query.append("         AND occ_affil  = ?                                               ");
        query.append("     ) b                                                                  ");
        query.append("   ON( a.emp_id = b.emp_id                                                ");
        query.append("     )                                                                    ");
        query.append(" WHEN MATCHED THEN                                                        ");
        query.append(" UPDATE SET                                                               ");
        query.append("              a.user_name = b.emp_name                                    ");
        query.append("            , a.reg_date  = b.join_date                                   ");
        query.append("            , a.is_use    = b.is_join                                     ");
        query.append("            , a.m_phone   = b.m_phone                                     ");
        query.append("            , a.user_no   = b.emp_no                                      ");
        query.append("            , a.vpn_user_no   = b.emp_no||'_CMMS'                         ");
        query.append(" WHEN NOT MATCHED THEN                                                    ");
        query.append(" INSERT (                                                                 ");
        query.append("           a.comp_no        , a.user_id               , a.user_no         ");
        query.append("         , a.user_name      , a.reg_date              , a.is_use          ");
        query.append("         , a.m_phone        , a.usrgrp_id             , a.init_menu_id    ");
        query.append("         , a.secur_grade    , a.is_monitor            , a.alarm_view_yn   ");
        query.append("         , a.menu_display   , a.is_func               , a.is_worpt        ");
        query.append("         , a.is_fninsrpt    , a.emp_id                , a.vpn_user_no     ");
        query.append("         )                                                                ");
        query.append("  VALUES (                                                                ");
        query.append("              ?             , SQAUSER_ID.NEXTVAL      , b.emp_no          ");
        query.append("          , b.emp_name      , b.join_date             , b.is_join         ");
        query.append("          , b.m_phone       , ?                       , ?                 ");
        query.append("          , ?               , ?                       , ?                 ");
        query.append("          , ?               , ?                       , ?                 ");
        query.append("          , ?               , b.emp_id                , b.emp_no||'_CMMS' ");
        query.append("         )                                                                ");

        Object[] objects = new Object[] {
                 compNo
               , "통전"
               , compNo
               , "100"
               , "97"
               , "3"
               , "Y"
               , "Y"
               , "EXPAND"
               , "N"
               , "N"
               , "N"
        };
        
        getJdbcTemplate().update(query.toString(), objects);
    }

    public String[] checkUserNo(String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT user_no        ");
        query.append("  FROM tauser     ");
        query.append("WHERE comp_no = '"+ compNo +"'    ");
        query.append("  AND password IS NULL    ");

        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }

    @Override
    public void updateUserPw(String compNo, String userNo)
    {
       QueryBuffer query = new QueryBuffer();
        
       query.append("UPDATE TAUSER         ");
       query.append("   SET password = ?   ");
       query.append(" WHERE comp_no  = ?   ");
       query.append("   AND user_no  = ?   ");

       Object[] objects = new Object[] {
                 CommonUtil.aesEncodeString(userNo)
               , compNo
               , userNo
       };
        
        getJdbcTemplate().update(query.toString(), objects);
    }
    
    
}