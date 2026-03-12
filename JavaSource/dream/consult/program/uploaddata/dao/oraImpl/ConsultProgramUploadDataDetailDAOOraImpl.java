package dream.consult.program.uploaddata.dao.oraImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataDetailDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;

/**
 * 업로드데이타 - 상세 dao
 * 
 * @author youngjoo38
 * @version $Id:$
 * @since 1.0
 * @spring.bean id="consultProgramUploadDataDetailDAOTarget"
 * @spring.txbn id="consultProgramUploadDataDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConsultProgramUploadDataDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements ConsultProgramUploadDataDetailDAO
{
    /**
     * detail find
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public ConsultProgramUploadDataDetailDTO findDetail(String id, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("    x.exceltab_id         AS EXCELTABID       ");
        query.append("  , x.exceltab_no         AS EXCELTABNO       ");
        query.append("  , x.description         AS EXCELTABNAME     ");
        query.append("  , x.table_name          AS TABLENAME        ");
        query.append("  , x.upload_pgm_name     AS UPLOADPGMNAME    ");
        query.append("  , x.is_use              AS ISUSEID          ");
        query.append("  , SFACODE_TO_DESC(x.is_use,'IS_USE','SYS','','"+user.getLangId()+"') AS ISUSE     ");
        query.append("  , x.excellist_status    AS EXCELLISTSTATUSID");
        query.append("  , SFACODE_TO_DESC(x.excellist_status,'EXCELLIST_STATUS','SYS','','"+user.getLangId()+"') AS EXCELLISTSTATUS        ");
        query.append("  , x.remark              AS REMARK           ");
        query.append("FROM TAEXCELTAB x                             ");
        query.append("WHERE x.exceltab_id = '"+id+"'				");
    
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = 
        		(ConsultProgramUploadDataDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new ConsultProgramUploadDataDetailDTO()));
        
        return consultProgramUploadDataDetailDTO;
    }
    
    /**
     * detail insert
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     */
    public int insertDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	int resultValue = 0;
    	        
    	// 테이블명이 TY로 시작하지 않으면 TY를 붙여준다.
        if(!consultProgramUploadDataDetailDTO.getTableName().substring(0, 2).equals("TY"))
        {
            consultProgramUploadDataDetailDTO.setTableName("TY"+consultProgramUploadDataDetailDTO.getTableName().toUpperCase());   
        }
        else
        {
            consultProgramUploadDataDetailDTO.setTableName(consultProgramUploadDataDetailDTO.getTableName().toUpperCase());   
        }
        
    	query.append("INSERT INTO TAEXCELTAB (                 ");
    	query.append("      exceltab_id    , exceltab_no       ");
    	query.append("    , description    , table_name        ");
    	query.append("    , upload_pgm_name                    ");
    	query.append("    , excellist_status                   ");
    	query.append("    , is_use         , REMARK            ");
    	query.append("    , upd_date       , upd_by            ");
    	query.append("    )    VALUES    (                     ");
    	query.append("      ?              , ?                 ");
    	query.append("    , ?              , ?                 ");
    	query.append("    , ?                                  ");
    	query.append("    , ?                                  ");
    	query.append("    , ?              , ?                 ");
    	query.append("    ,TO_CHAR(SYSDATE,'yyyymmdd')    ,?   ");
    	query.append("    )                                    ");
    	
    	Object[] objects = new Object[] {
    			  consultProgramUploadDataDetailDTO.getExcelTabId()
    			, consultProgramUploadDataDetailDTO.getExcelTabNo()
    			, consultProgramUploadDataDetailDTO.getExcelTabName()
    			, consultProgramUploadDataDetailDTO.getTableName()
    			, consultProgramUploadDataDetailDTO.getUploadPgmName()
    			, consultProgramUploadDataDetailDTO.getExcelListStatusId()
    			, consultProgramUploadDataDetailDTO.getIsUse()
    			, consultProgramUploadDataDetailDTO.getRemark()
    			, user.getEmpId() 
    	};
    	
    	resultValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return resultValue;
    }
    /**
     * detail update
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     */
    public int updateDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	// 테이블명이 TY로 시작하지 않으면 TY를 붙여준다.
    	if(!consultProgramUploadDataDetailDTO.getTableName().substring(0, 2).equals("TY"))
    	{
    	    consultProgramUploadDataDetailDTO.setTableName("TY"+consultProgramUploadDataDetailDTO.getTableName().toUpperCase());   
    	}
    	else
    	{
    	    consultProgramUploadDataDetailDTO.setTableName(consultProgramUploadDataDetailDTO.getTableName().toUpperCase());   
    	}
    	
    	query.append("UPDATE TAEXCELTAB SET		    ");
    	query.append("	exceltab_no	         = ?,	");
    	query.append("	description		     = ?,	");
    	query.append("	table_name	         = ?,	");
    	query.append("  is_use               = ?,   ");
    	query.append("  upload_pgm_name      = ?,   ");
    	query.append("  remark               = ?,   ");
    	query.append("  upd_date             = TO_CHAR(SYSDATE,'yyyymmdd'),   ");
    	query.append("  upd_by               = ?    ");
    	query.append("WHERE exceltab_id      = ?	");
    	
    	Object[] objects = new Object[] {
    			  consultProgramUploadDataDetailDTO.getExcelTabNo()
    			, consultProgramUploadDataDetailDTO.getExcelTabName()
    			, consultProgramUploadDataDetailDTO.getTableName()
    			, consultProgramUploadDataDetailDTO.getIsUse()
    			, consultProgramUploadDataDetailDTO.getUploadPgmName()
    			, consultProgramUploadDataDetailDTO.getRemark()
    			, user.getEmpId()
    			, consultProgramUploadDataDetailDTO.getExcelTabId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    // 테이블 존재여부 확인
    public String checkTableExist(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT COUNT(1)           ");
        query.append("FROM user_tables x        ");
        query.append("WHERE UPPER(x.table_name) = ?    ");
        
        Object[] objects = new Object[] {
                consultProgramUploadDataDetailDTO.getTableName()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),objects));
    }
    
    // 테이블 생성
    @Override
    public int completeDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        // 컬럼갯수
        int colCnt = 0;
        // insert할 컬럼 query내용
        String columns = ""; 
        // key 컬럼
        String keyCol = "";
        
        String lang = user.getLangId();
        
        List mapList = new ArrayList();
        Map map = new HashMap<String, String>();
        
        map.put("table_col_name", "SKEY_ID");
        map.put("description", "keyId");
        map.put("table_col_type", "NUMBER");
        map.put("table_col_size", "18");
        map.put("ord_no", "9995");
        map.put("is_key", "Y");
        map.put("is_system_display", "N");
        
        mapList.add(map);
        map = new HashMap<String, String>();
        
        map.put("table_col_name", "COMP_NO");
        map.put("description", "compNo");
        map.put("table_col_type", "STRING");
        map.put("table_col_size", "6");
        map.put("ord_no", "9996");
        map.put("is_key", "Y");
        map.put("is_system_display", "N");
        
        mapList.add(map);
        map = new HashMap<String, String>();
        
        map.put("table_col_name", "USER_NO");
        map.put("description", "userNo");
        map.put("table_col_type", "STRING");
        map.put("table_col_size", "30");
        map.put("ord_no", "9997");
        map.put("is_key", "Y");
        map.put("is_system_display", "N");
        
        mapList.add(map);
        map = new HashMap<String, String>();
        
        map.put("table_col_name", "IS_SUCCESS");
        map.put("description", "isSuccess");
        map.put("table_col_type", "STRING");
        map.put("table_col_size", "20");
        map.put("ord_no", "9998");
        map.put("is_key", "N");
        map.put("is_system_display", "Y");
        
        mapList.add(map);
        map = new HashMap<String, String>();
        
        map.put("table_col_name", "MESSAGE");
        map.put("description", "message");
        map.put("table_col_type", "STRING");
        map.put("table_col_size", "1024");
        map.put("ord_no", "9999");
        map.put("is_key", "N");
        map.put("is_system_display", "Y");
        
        mapList.add(map);
        
        for (int i = 0; i<mapList.size(); i++)
        {
            map = (Map) mapList.get(i);
            String ord_no, table_col_name , description, table_col_type, table_col_size, is_key, is_system_display;
            
            ord_no = (String) map.get("ord_no");
            table_col_name = (String) map.get("table_col_name");
            description = (String) map.get("description");
            table_col_type = (String) map.get("table_col_type");
            table_col_size = (String) map.get("table_col_size");
            is_key = (String) map.get("is_key");
            is_system_display = (String) map.get("is_system_display");
            
            query.setClear();
            query.append("INSERT INTO TAEXCELCOL (              ");
            query.append("  exceltab_id    , excelcolumn_id     ");
            query.append(", ord_no         , excel_col_name     ");
            query.append(", is_key         , table_col_name     ");
            query.append(", description    , table_col_type     ");
            query.append(", table_col_size , REMARK             ");
            query.append(", upd_date       , upd_by             ");
            query.append(", is_editable    , is_system          ");
            query.append(", is_system_display                    ");
            query.append(") VALUES (                            ");
            query.append("  ?              , sqaexcelcolumn_id.nextval                  ");
            query.append(", ?              , ''                 ");
            query.append(", ?              , ?                  ");
            query.append(", (SELECT key_name FROM TALANG WHERE key_type='LABEL' AND key_no= ? AND lang='"+lang+"')  , ?    ");
            query.append(", ?              , ''                 ");
            query.append(", TO_CHAR(SYSDATE,'yyyymmdd')   , ?   ");
            query.append(", 'N'            , 'Y'                ");
            query.append(", ?                                   ");
            query.append(")                                     ");
            
            Object[] objects = new Object[] {
                    consultProgramUploadDataDetailDTO.getExcelTabId()
                    , ord_no
                    , is_key
                    , table_col_name
                    , description
                    , table_col_type
                    , table_col_size
                    , user.getEmpId() 
                    , is_system_display
            };
            
            getJdbcTemplate().update(query.toString(), objects);
        }
        
        // 컬럼갯수 알아오기
        query.setClear();
        query.append("SELECT COUNT(1)           ");
        query.append("FROM TAEXCELCOL x         ");
        query.append("WHERE x.exceltab_id = ?   ");

        Object[] cntObjects = new Object[] {
                consultProgramUploadDataDetailDTO.getExcelTabId()
        };
        
        colCnt = Integer.parseInt(QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),cntObjects)));

        // 등록된 컬럼이 0명이 아니면
        if(colCnt>=1)
        {
            // 등록된 컬럼수만큼 INSERT한다.
            for(int i=1; i<=colCnt; i++)
            {
                // i번째 레코드를 읽어와서 DTO에 저장한다.
                query.setClear();
                query.append("SELECT                                ");
                query.append("    excelColId , excelTabId           ");
                query.append("  , ordNo      , excelColName         ");
                query.append("  , isKeyId    , tableColName         ");
                query.append("  , excelColComments , tableColTypeId ");
                query.append("  , tableColType        , tableColSize      ");
                query.append("FROM (                                                ");
                    query.append("SELECT                                            ");
                    query.append("  ROWNUM AS rno                                   ");
                    query.append("  , x.excelcolumn_id      AS excelColId           ");
                    query.append("  , x.exceltab_id         AS excelTabId           ");
                    query.append("  , x.ord_no              AS ordNo                ");
                    query.append("  , x.excel_col_name      AS excelColName         ");
                    query.append("  , x.is_key              AS isKeyId              ");
                    query.append("  , x.table_col_name      AS tableColName         ");
                    query.append("  , x.description         AS excelColComments     ");
                    query.append("  , x.table_col_type      AS tableColTypeId       ");
                    query.append("  , SFACODE_TO_DESC(x.table_col_type,'DATA_TYPE','SYS','','"+user.getLangId()+"') AS tableColType ");
                    query.append("  , x.table_col_size      AS tableColSize         ");
                    query.append("FROM TAEXCELCOL x                                 ");
                    query.append("WHERE 1=1                                         ");
                    query.getAndNumKeyQuery("x.exceltab_id", consultProgramUploadDataDetailDTO.getExcelTabId());
                    query.append("ORDER BY x.ord_no                                   ");
                query.append(")                                                     ");
                query.append("WHERE rno='"+i+"'                                     ");

                // DTO에 저장
                ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO = 
                        (ConsultProgramUploadDataColDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new ConsultProgramUploadDataColDetailDTO()));

                // 한 줄의 레코드 생성
                String comma = (i==1)?" ":", ";
                columns += comma+consultProgramUploadDataColDetailDTO.getTableColName() + " " 
                                +consultProgramUploadDataColDetailDTO.getTableColType() + "(" 
                                +consultProgramUploadDataColDetailDTO.getTableColSize() + ") ";
                                
                if("Y".equals(consultProgramUploadDataColDetailDTO.getIsKeyId()))
                {   // Key컬럼인 경우
                    columns += "NOT NULL ";
                    if("".equals(keyCol))
                        keyCol  += consultProgramUploadDataColDetailDTO.getTableColName();
                    else
                        keyCol  += ", "+consultProgramUploadDataColDetailDTO.getTableColName();
                }
            }
            
            // 테이블 생성 (테이블명은 TY로 시작)
            query.setClear();
            query.append("CREATE TABLE "+consultProgramUploadDataDetailDTO.getTableName()+" (      ");
            query.append("      "+columns+"     ");
            // Key 컬럼이 존재하면
            if(!"".equals(keyCol))
            {
                query.append(" , CONSTRAINT PK_"+consultProgramUploadDataDetailDTO.getTableName()+" PRIMARY KEY(   "+keyCol+"  )  ");
            }
            query.append("                )    ");

            rtnValue = getJdbcTemplate().update(query.toString());
        }
        return rtnValue;
    }
    
    // 테이블 코멘트 추카
    @Override
    public int setComments(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        String tableName = "";
        String tableComment = "";
        String columnName = "";
        String columnComment = "";
        
        tableName = consultProgramUploadDataDetailDTO.getTableName();
        tableComment = consultProgramUploadDataDetailDTO.getExcelTabNo();
        
        // 테이블 코멘트
        query.append("COMMENT ON TABLE "+tableName+" IS '"+tableComment+"'       ");

        rtnValue += getJdbcTemplate().update(query.toString());
        
        // 컬럼갯수
        int colCnt = 0;
        
        // 컬럼갯수 알아오기
        query.setClear();
        query.append("SELECT COUNT(1)           ");
        query.append("FROM TAEXCELCOL x         ");
        query.append("WHERE x.exceltab_id = ?   ");

        Object[] cntObjects = new Object[] {
                consultProgramUploadDataDetailDTO.getExcelTabId()
        };
        
        colCnt = Integer.parseInt(QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),cntObjects)));

        // 등록된 컬럼이 0명이 아니면
        if(colCnt>=1)
        {
            // 등록된 컬럼수만큼 INSERT한다.
            for(int i=1; i<=colCnt; i++)
            {
                // i번째 레코드를 읽어와서 DTO에 저장한다.
                query.setClear();
                query.append("SELECT                                ");
                query.append("    excelColId , excelTabId           ");
                query.append("  , ordNo      , excelColName         ");
                query.append("  , isKeyId    , tableColName         ");
                query.append("  , excelColComments , tableColTypeId ");
                query.append("  , tableColSize                      ");
                query.append("FROM (                                                ");
                    query.append("SELECT                                            ");
                    query.append("  ROWNUM AS rno                                   ");
                    query.append("  , x.excelcolumn_id      AS excelColId           ");
                    query.append("  , x.exceltab_id         AS excelTabId           ");
                    query.append("  , x.ord_no              AS ordNo                ");
                    query.append("  , x.excel_col_name      AS excelColName         ");
                    query.append("  , x.is_key              AS isKeyId              ");
                    query.append("  , x.table_col_name      AS tableColName         ");
                    query.append("  , x.description         AS excelColComments     ");
                    query.append("  , x.table_col_type      AS tableColTypeId       ");
                    query.append("  , x.table_col_size      AS tableColSize         ");
                    query.append("FROM TAEXCELCOL x                                 ");
                    query.append("WHERE 1=1                                         ");
                    query.getAndNumKeyQuery("x.exceltab_id", consultProgramUploadDataDetailDTO.getExcelTabId());
                    query.append("ORDER BY x.ord_no                                   ");
                query.append(")                                                     ");
                query.append("WHERE rno='"+i+"'                                     ");

                // DTO에 저장
                ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO = 
                        (ConsultProgramUploadDataColDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new ConsultProgramUploadDataColDetailDTO()));

                columnName = consultProgramUploadDataColDetailDTO.getTableColName();
                columnComment = consultProgramUploadDataColDetailDTO.getExcelColComments();
                
                // 컬럼 코멘트
                query.setClear();
                query.append("COMMENT ON COLUMN "+tableName+"."+columnName+" IS '"+columnComment+"'        ");
                
                rtnValue += getJdbcTemplate().update(query.toString());
            }
            
        }
        return rtnValue;
    }
    
    
    @Override
    public int updateStatus(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAEXCELTAB SET         ");
        query.append("  excellist_status     = ?,   ");
        query.append("  upd_date             = TO_CHAR(SYSDATE,'yyyymmdd'),   ");
        query.append("  upd_by               = ?    "); // consult 쪽에서는 upd_by 값이 안들어감
        query.append("WHERE exceltab_id      = ?    ");
        
        Object[] objects = new Object[] {
                  "C"
                , user.getEmpId()
                , consultProgramUploadDataDetailDTO.getExcelTabId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    // 테이블 삭제
    @Override
    public int dropTable(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAEXCELCOL        ");
        query.append("WHERE exceltab_id = ?        ");
        query.append("AND is_system = ?        ");
        
        Object[] objects = new Object[] {
                consultProgramUploadDataDetailDTO.getExcelTabId()
                ,"Y"
        };
        
        getJdbcTemplate().update(query.toString(), objects);
        
        query.setClear();
        
        query.append("DROP TABLE "+consultProgramUploadDataDetailDTO.getTableName()+" ");
        
        rtnValue = getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
    
    @Override
    public int updateStatusAsW(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEXCELTAB SET         ");
        query.append("  excellist_status     = ?,   ");
        query.append("  upd_date             = TO_CHAR(SYSDATE,'yyyymmdd'),   ");
        query.append("  upd_by               = ?    "); // consult 쪽에서는 upd_by 값이 안들어감
        query.append("WHERE exceltab_id      = ?    ");
        
        Object[] objects = new Object[] {
                "W"
                , user.getEmpId()
                , consultProgramUploadDataDetailDTO.getExcelTabId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}