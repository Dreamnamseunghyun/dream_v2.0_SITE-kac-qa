package common.spring;

import java.util.List;

import org.springframework.jdbc.core.support.JdbcDaoSupport;

import common.bean.User;
import common.util.QuerySqlBuffer;

/**
 * JDBC DAO 공통 구현 
 * @author  javaworker
 * @version $Id: BaseJdbcDaoSupport.java,v 1.1 2013/08/30 09:13:56 javaworker Exp $
 * @since   1.0
 *
 */
public class BaseJdbcDaoSupportSql
        extends JdbcDaoSupport implements BaseJdbcDaoSupportIntf
{    
    /**
     * 입력 혹은 수정된 Row가 없다면 
     * Exception 을 발생시킨다.
     * @author  javaworker
     * @version $Id: BaseJdbcDaoSupport.java,v 1.1 2013/08/30 09:13:56 javaworker Exp $
     * @since   1.0
     * 
     * @param result
     * @return
     * @throws Exception
     */
    protected int checkUpdateResult(int result) throws Exception
    {
        if (result == 0)
        {
            throw new Exception("No Row Update!");
        }
        
        return result;
    }
    
    public String getNextSequence(String sequenceName)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT NEXT VALUE FOR " + sequenceName + "");
        
        return getJdbcTemplate().queryForInt(query.toString())+""; 
    }
    
    public List getHeader(User user, String page_id, String list_id)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                    ");
        query.append("        z.column_id ID,                                   ");
        query.append("        z.width,                                          ");
        query.append("        z.align,                                          ");
        query.append("        z.SORT,                                           ");
        query.append("        z.TYPE,                                           ");
        query.append("        z.hidden,                                         ");
        query.append("        (SELECT a.key_name                                ");
        query.append("         FROM   TALANG a                                  ");
        query.append("         WHERE  a.key_no = z.key_no                       ");
        query.append("           AND  a.lang  = '"+user.getLangId()+"'          ");
        query.append("           AND  a.key_type = z.key_type                   ");
        query.append("        ) value,                                          ");
        query.append("        x.height                                          ");
        query.append("FROM TAPGGRID x ,TAPGGRIDCOL z                            ");
        query.append("WHERE x.pggrid_id = z.pggrid_id                           ");
        query.getAndQuery("(SELECT b.file_name FROM TAPAGE b WHERE x.page_id = b.page_id)", page_id);
        query.getAndQuery("x.grid_obj_id", list_id);
        query.append("ORDER BY ISNULL(ord_no, '99999999')                       ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
	public List getUserHeader(User user, String list_id, String currentPageId) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                                                      ");
		query.append("        x.column_id ID,                                     ");
		query.append("        ISNULL(y.width , x.width) width,                    ");
		query.append("        ISNULL(y.align, x.align) align,                     ");
		query.append("        x.SORT,                                             ");
		query.append("        x.TYPE,                                             ");
		query.append("        ISNULL(y.hidden, x.hidden) hidden,                  ");
		query.append("        (SELECT a.key_name                                  ");
		query.append("         FROM   TALANG a                                    ");
		query.append("         WHERE  a.key_no = ISNULL(y.key_no,x.key_no)        ");
        query.append("           AND  a.lang  = '"+user.getLangId()+"'            ");
		query.append("           AND  a.key_type = ISNULL(y.key_type, x.key_type) ");
		query.append("        ) VALUE,                                            ");
		query.append("        ISNULL((SELECT b.height FROM TAUSRPGGRID b WHERE b.pggrid_id = a.pggrid_id AND b.user_id  ='"+user.getUserId()+"'), a.height) height                                               ");
		query.append("FROM    TAPGGRID a, TAPGGRIDCOL x							  ");
		query.append("		LEFT OUTER JOIN (SELECT * FROM  TAUSRPGGRIDCOL b  WHERE b.usrpggrid_id IN (SELECT z.usrpggrid_id FROM TAUSRPGGRID z WHERE z.user_id  ='"+user.getUserId()+"')  )y    ");
		query.append("    	  ON x.pggridcol_id = y.pggridcol_id                  ");
		query.append("WHERE  a.pggrid_id = x.pggrid_id                            ");
        query.getAndQuery("a.grid_obj_id", list_id);
		     
        query.getAndQuery("(SELECT b.file_name FROM TAPAGE b WHERE a.page_id = b.page_id)", currentPageId);
		query.append("    ORDER BY ISNULL(y.ord_no, x.ord_no)                     ");

        return getJdbcTemplate().queryForList(query.toString());
	}
	
	public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result.indexOf("||") > -1) result = result.replaceAll("\\|\\|", "+");
        if(result == "null") result = "";
        
        return result;
    }
	
    public List getGaiaUserHeader(User user, String listId, String currentPageId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                        ");
        query.append("        z.grid_col_name ID,                                   ");
        query.append("        z.width,                                              ");
        query.append("        z.align,                                              ");
        query.append("        z.SORT,                                               ");
        query.append("        z.TYPE,                                               ");
        query.append("        z.ishidden hidden,                                    ");
        query.append("        (SELECT a.key_name                                    ");
        query.append("         FROM   TSLANG a                                      ");
        query.append("         WHERE  a.key_no = z.key_no                           ");
        query.append("           AND  a.lang  = '"+user.getLangId()+"'              ");
        query.append("           AND  a.key_type = z.key_type                       ");
        query.append("        ) VALUE,                                              ");
        query.append("        x.height                                              ");
        query.append("FROM TSFILEGRID x ,TSFILEGRIDCOL z                            ");
        query.append("WHERE x.sfilegrid_id = z.sfilegrid_id                         ");
        query.getAndQuery("(SELECT b.sfile_name FROM TSFILE b WHERE x.sfile_id = b.sfile_id)", currentPageId);
        query.getAndQuery("x.object_name", listId);
        query.append("ORDER BY col_seq                  ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public Object[] getObject(Object[] objects)
    {
    	for(int i=0; i<objects.length; i++)
    	{
    		//System.out.println("실행"+objects[i].toString());
    		if(objects[i].toString().equals(""))
    		{
    			objects[i] = null;
    		}

    		//System.out.println("결과"+objects[i].toString());
    		
    	}
		return objects;
    	
    }
}
