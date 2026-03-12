package dream.mgr.exldata.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.exception.SqlIgnoreException;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.mgr.exldata.dao.MgrExldataListDAO;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;

/**
 * Excel Data Upload - List DAO implements
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="mgrExldataListDAOTarget"
 * @spring.txbn id="mgrExldataListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrExldataListDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrExldataListDAO
{
	public List findExldataList(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    { 
        QueryBuffer query = new QueryBuffer();
        
        List excelColList = mgrExldataCommonDTO.getExcelColList();
        
        if(!"".equals(mgrExldataCommonDTO.getFilterTableName())) {
            query.append("SELECT        ");
            query.append("    ''        AS seqNo            ");
            query.append("    ,''       AS isDelCheck       ");
            for(int i=0; i<excelColList.size(); i++) {
                Map excelColMap = (Map) excelColList.get(i);
                query.append("    ,"+excelColMap.get("TABLECOLNAME"));
            }
            query.append("FROM "+mgrExldataCommonDTO.getFilterTableName());
            query.append("WHERE  1=1																		");
            query.append(this.getWhere(mgrExldataCommonDTO, user));
            query.getOrderByQuery("1", mgrExldataCommonDTO.getOrderBy(), mgrExldataCommonDTO.getDirection());
        }
        return getJdbcTemplate().queryForList(query.toString(mgrExldataCommonDTO.getIsLoadMaxCount(), mgrExldataCommonDTO.getFirstRow()));
    } 

	private String getWhere(MgrExldataCommonDTO mgrExldataCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if(!"".equals(mgrExldataCommonDTO.getSkeyId())){
        	query.getAndQuery("SKEY_ID", mgrExldataCommonDTO.getSkeyId());
        	return query.toString();
        }
        query.getAndQuery("comp_no", user.getCompNo());
        query.getAndQuery("user_no", user.getUserNo());
        
        query.append("AND EXISTS(SELECT 1 FROM TAEXCELTABLIST WHERE 1=1        ");
        query.getAndQuery("exceltab_id", mgrExldataCommonDTO.getFilterExcelTabId());
        query.append("                                                                            )     ");
        
        String fromDate = CommonUtil.dateToData(mgrExldataCommonDTO.getFilterStartDate());
        String toDate   = CommonUtil.dateToData(mgrExldataCommonDTO.getFilterEndDate());
        
        if (fromDate != null && !"".equals(fromDate) && !"null".equals(fromDate))
        {
            query.append("AND (SELECT upload_date FROM TAEXCELTABLIST WHERE 1=1         ");
            query.getAndQuery("exceltab_id", mgrExldataCommonDTO.getFilterExcelTabId());
            query.append("                                                                            ) >= '"+fromDate+"'  ");
        }
        
        if (toDate != null && !"".equals(toDate) && !"null".equals(toDate))
        {
            query.append("AND (SELECT upload_date FROM TAEXCELTABLIST WHERE 1=1         ");
            query.getAndQuery("exceltab_id", mgrExldataCommonDTO.getFilterExcelTabId());
            query.append("                                                                            ) <= '"+toDate+"'   ");
        }        
        //성공여부
    	query.getAndQuery("is_success", mgrExldataCommonDTO.getFilterIsSuccess());

    	return query.toString();
    }

    public int deleteExldataList(String table, String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(table)) {
        query.append("DELETE FROM "+table);
        query.append("WHERE  skey_id = ?		");
        
        Object[] objects = new Object[] {   
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
        }
        else return 0;
    }
    public String findTotalCount(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM "+mgrExldataCommonDTO.getFilterTableName());
    	query.append("WHERE  1=1																		");
    	query.append(this.getWhere(mgrExldataCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public List findExcelColList(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT        ");
        query.append("    table_col_name  tableColName      ");
        query.append("    ,excel_col_name excelColName      ");
        query.append("    ,description         label       ");
        query.append("    ,is_key                isKey       ");
        query.append("    ,is_editable         isEditable       ");
        query.append("    ,is_system         isSystem       ");
        query.append("    ,is_system_display         isSystemDisplay       ");
        query.append("FROM TAEXCELCOL          ");
        query.append("WHERE exceltab_id = ?    ");
        query.append("   and is_use = 'Y'      ");
        query.append("ORDER BY ord_no          ");
        
        Object[] objects = new Object[] {   
                mgrExldataCommonDTO.getFilterExcelTabId()
                };
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
    } 
    
    public List getDummyHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                ");
        query.append("    'isDelCheck'                                                                           ID,       ");
        query.append("    '60'                                                                                      width,  ");
        query.append("    'center'                                                                                 align,   ");
        query.append("    'ch'                                                                                      SORT,   ");
        query.append("    'ch'                                                                                      TYPE,   ");
        query.append("    'false'  hidden,                                                                                  ");
        query.append("    (SELECT key_name FROM TALANG WHERE key_no='ISDELCHECK'                ");
        query.append("                                                  AND key_type='LABEL'                          ");
        query.append("                                                  AND lang='"+user.getLangId()+"') VALUE, ");
        query.append("    '10'                                                                                      height   ");
        query.append("FROM dual     ");
        query.append("UNION ALL     ");
        query.append("SELECT                ");
        query.append("    'seqNo'                                                                                 ID,       ");
        query.append("    '60'                                                                                      width,  ");
        query.append("    'center'                                                                                 align,   ");
        query.append("    'int'                                                                                      SORT,  ");
        query.append("    'cntr'                                                                                    TYPE,  ");
        query.append("    'false'  hidden,                                                                                  ");
        query.append("    (SELECT key_name FROM TALANG WHERE key_no='seqNo'                        ");
        query.append("                                                  AND key_type='LABEL'                          ");
        query.append("                                                  AND lang='"+user.getLangId()+"') VALUE, ");
        query.append("    '10'                                                                                      height   ");
        query.append("FROM dual     ");
        query.append("UNION ALL     ");
        query.append("SELECT * FROM     ");
        query.append("(     ");
        query.append("    SELECT                ");
        query.append("        table_col_name   ID,                                                                 ");
        query.append("        CASE WHEN UPPER(table_col_name)='MESSAGE' AND is_system='Y' THEN '200' ELSE '100' END  width,      ");
        query.append("        CASE WHEN UPPER(table_col_name)='IS_SUCCESS' AND is_system='Y' THEN 'center' ELSE 'left' END align, ");
        query.append("        'str'                   SORT,                                                             ");
        query.append("        'ro'                    TYPE,                                                             ");
        query.append("        CASE WHEN is_system='Y' AND is_system_display='N' THEN 'true' ELSE 'false' END hidden,                      ");
        query.append("        description          VALUE,                                                           ");
        query.append("        '10'                     height                                                            ");
        query.append("    FROM TAEXCELCOL               ");
        query.append("    WHERE exceltab_id = ?          ");
        query.append("        and is_use = 'Y'           ");
        query.append("    ORDER BY NVL(ord_no,0)       ");
        query.append(")     ");

        Object[] objects = new Object[] {   
                mgrExldataCommonDTO.getFilterExcelTabId()
                };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }
    
    @Override
    public List findExcelHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("    excel_col_name    ID      ");
        query.append("    ,excel_col_name    VALUE      ");
        query.append("    ,'100'                  WIDTH       ");
        query.append("    ,'false'                  HIDDEN       ");
        query.append("    ,remark                  COLCOMMENT       ");
        query.append("FROM TAEXCELCOL       ");
        query.append("WHERE exceltab_id = ?   ");
        query.append("  AND is_system = ?   ");
        query.append("  and is_use = 'Y'           ");
        query.append("ORDER BY NVL(ord_no,0)       ");
        
        Object[] objects = new Object[] {   
                mgrExldataCommonDTO.getFilterExcelTabId()
                ,"N"
        };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }

	@Override
	public void uploadData(String pgmName, User user) throws SqlIgnoreException {
		try{
			
            if("".equals(pgmName)) throw new SqlIgnoreException("No Procedure : Upload Program");
            QueryBuffer query = new QueryBuffer();
            
            query.append("BEGIN															");
            query.append(pgmName);
            query.append("(	'"+user.getCompNo()+"', '"+user.getUserNo()+"',0);			");
            query.append("END;															");
            
            this.getJdbcTemplate().execute(query.toString());
        }catch(Exception e){
            throw new SqlIgnoreException(e.getMessage());
        }
	}

	@Override
	public String findPgmName(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT x.upload_pgm_name		");
		query.append("FROM TAEXCELTAB x				");
		query.append("WHERE 1=1						");
		query.getAndNumKeyQuery("x.exceltab_id", mgrExldataCommonDTO.getFilterExcelTabId());
		
		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}