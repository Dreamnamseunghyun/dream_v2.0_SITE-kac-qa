package common.config.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.config.dao.ConfigDAO;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;

/**
 * 기본적인 환경설정을 DB에서 조회할때 
 * 공통으로 사용된다.
 * @author  javaworker
 * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
 * @since   1.0
 * @spring.bean id="configDAOTarget"
 * @spring.txbn id="configDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConfigDAOSqlImpl extends BaseJdbcDaoSupportSql implements ConfigDAO
{
    /**
     * T4CONFIG 의 설정을 조회한다. 
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @param name
     * @return
     * @throws Exception
     */
    public String[][] getConfigInfo(String name)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT name AS name, value$ AS VALUE          ");
        query.append("FROM   TACONFIG                               ");
        query.append("WHERE  1=1                                    ");
        
        if (name != null && !"".equals(name))
        {
            query.append("  AND  name = '" + name + "'                  ");
        }
        query.append("UNION ALL												");
        query.append("SELECT 'INIT_CT_PATH' AS name, ct_path AS value		");
        query.append("FROM TACOMP											");
        query.append("WHERE init_ct_path_yn = 'Y'							");
        query.append("    and is_use  = 'Y'							        ");
        query.append("UNION ALL												");
        query.append("SELECT 'COMP_NO' AS name, comp_no AS value			");
        query.append("FROM TACOMP											");
        query.append("WHERE init_ct_path_yn = 'Y'							");
        query.append("    and is_use  = 'Y'							        ");
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
    }
    
    
    /**
     * Security Table 을 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findSecurityList()
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
     
        query.append("SELECT                            ");
        query.append("       x.usrgrp_id userGroup,     ");
        query.append("       x.pgpage_id objectId,      ");
        query.append("       'TAB' objectType           ");
        query.append("FROM   TAUGPGPGAU x               ");
        query.append("UNION ALL                         ");
        query.append("SELECT                            ");
        query.append("       y.usrgrp_id userGroup,     ");
        query.append("       y.pgbtn_id objectId,       ");
        query.append("       'BUTTON' objectType        ");
        query.append("FROM   TAUGPGBTNAU y              ");
        query.append("UNION ALL                         ");
        query.append("SELECT                            ");
        query.append("       z.usrgrp_id userGroup,     ");
        query.append("       z.page_id objectId,        ");
        query.append("       'PAGE' objectType          ");
        query.append("FROM   TAUGPGAU z                 ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 모든 page 와 button을 로딩한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findPageButton(String pageId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                ");
        query.append("       a.file_name as fileName,                       ");
        query.append("       (SELECT c.button_no                            ");
        query.append("        FROM   TABUTTON c                             ");
        query.append("        WHERE  c.button_id =x.button_id) buttonId,    ");
        query.append("       x.button_loc buttonLoc,                        ");
        query.append("       x.ord_no,                                      ");
        query.append("       'BUTTON.'+x.key_no remark, ");
//        query.append("       (SELECT key_name");
//        query.append("        FROM TALANG ");
//        query.append("        WHERE key_no  = x.key_no");
//        query.append("          AND key_type = 'BUTTON'");
//        query.append("          AND lang='ko') remark,       ");
        query.append("       x.pgbtn_id pgBtnId,                            ");
        query.append("       (SELECT c.btn_img                              ");
        query.append("        FROM   TABUTTON c                             ");
        query.append("        WHERE  c.button_id = x.button_id) buttonImg,  ");
        query.append("       a.is_chkauth isChkauth,                        ");
        query.append("       x.is_chkauth isChkauthBtn,                     ");
        query.append("       x.is_basic isBasic,                            ");
        query.append("       x.is_set_group isSetGroup                      ");
        query.append("FROM   TAPAGE a ,TAPGBTN x                            ");
        query.append("WHERE  a.page_id = x.page_id                          ");
        query.append("  AND  x.is_use = 'Y'	                                ");
        query.getAndQuery("a.file_name", pageId);
        query.append("ORDER BY 1,3, x.ord_no DESC                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
        //return QuerySqlBuffer.toStringArray(resultList);
    }
    
    /**
     * Security Table 을 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findAllTabPages()
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                         ");
        query.append("       y.file_name pPageName,                  ");
//        query.append("       'TAB.'+y.file_name tabPageName,        ");
        query.append("       'TAB.'+(SELECT b.file_name FROM TAPAGE b WHERE b.page_id = x.c_page_id) tabPageName,      ");
        query.append("       x.key_type+'.'+x.key_no langKey,      ");
        query.append("       pgpage_id pgPageId,                     ");
        query.append("       y.page_id pageId,                       ");
        query.append("       x.is_use isUse,                         ");
        query.append("       (SELECT b.is_chkauth FROM TAPAGE b WHERE b.page_id = x.c_page_id) isChkauth                ");
        query.append("FROM   TAPGPAGE  x, TAPAGE y                   ");
        query.append("WHERE x.page_id = y.page_id                    ");
        query.append("  AND x.is_use = 'Y'                   ");
        /* query.append("  AND y.is_use = 'Y'                   ");*/
        query.append("ORDER BY x.page_id, CONVERT(NUMERIC,x.ord_no)        ");


        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * DB에 등록된 전체 page_id 의 menu_path를 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findAllMenuPath()
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        

        query.append("SELECT (SELECT file_name FROM TAPAGE WHERE page_id=a.page_id) pageId,			");
        query.append("		convert(varchar, p_menu_id)										pMenuId,		");
        query.append("       convert(varchar, menu_id)									menuId,			");
        query.append("       (SELECT file_name FROM TAPAGE WHERE page_id=a.page_id) menuPageId,		");
        query.append("       a.description description,												");
        query.append("       a.key_no keyNo 													    ");
        query.append("FROM TAMENU a																	");
        query.append("WHERE page_id IS NOT NULL														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 접속 Log 기록
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @param user
     * @param path
     * @param sessionId 
     */
    public void saveAccessLog(User user, String path, String sessionId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAACCESSCCLOG (					");
        query.append("	accesscclog_id,				access_time,	");
        query.append("	comp_no,					user_id,		");
        query.append("	page_id										");
        query.append("	)											");
        query.append("VALUES (										");
        query.append("	NEXT VALUE FOR SQAACCESSCCLOG_ID,	GETDATE(),		");
        query.append("	?,							?,				");
        query.append("	(SELECT page_id 							");
        query.append("	   FROM TAPAGE								");
        query.append("	  WHERE file_name = ?)						");
        query.append(")												");
        
        Object [] object = new Object[]{
        		user.getCompNo(),
                user.getUserId(),
                CommonUtil.getPageIdFromPath(path)
        };
        
        getJdbcTemplate().update(query.toString(), object);
    }


    /**
     * Grid Height
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param user
     * @param currentPageId
     * @param listId
     * @return
     */
    public String getGrdHeight(User user, String currentPageId, String listId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                ");
        query.append("        height                                        ");
        query.append("FROM TAPGGRID x                                       ");
        query.append("WHERE 1 = 1                                           ");
        query.getAndQuery("(SELECT b.file_name FROM TAPAGE b WHERE x.page_id = b.page_id)", currentPageId);
        query.getAndQuery("x.grid_obj_id", listId);
        
        List resultList = getJdbcTemplate().queryForList(query.toString());

        return QuerySqlBuffer.listToString(resultList);

    }


    public List findAllPages()
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                ");
        query.append("       page_id pageId,                ");
        query.append("       file_name fileName,            ");
        query.append("       description,                   ");
        query.append("       REMARK,                        ");
        query.append("       x.is_chkauth isChkauth         ");
        query.append("FROM   TAPAGE x                       ");
        query.append("WHERE x.is_use = 'Y'                  ");

        return getJdbcTemplate().queryForList(query.toString());
    }


    /**
     * Find Page Field Info
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @return
     */
    public List findPageFields()
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                        ");
        query.append("       page_id pageId,                        ");
        query.append("       (SELECT b.file_name FROM TAPAGE b WHERE b.page_id = x.page_id) fileName,      ");
        query.append("       field_id fieldId,                      ");
        query.append("       hidden_yn hiddenYn,                    ");
        query.append("       ord_no ordNo,                          ");
        query.append("       display_yn displayYn,                  ");
        query.append("       x.key_type+'.'+x.key_no langKey      ");
        query.append("FROM   TAPGFIELD x                            ");
        query.append("ORDER BY ISNULL(ord_no, '99999999') DESC                          ");

        return getJdbcTemplate().queryForList(query.toString());
    }


	public String findLanguage() 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT code FROM (                                        ");
		query.append("SELECT                                                	");
		query.append("       TOP 1			                                    ");
		query.append("       CDSYSD_NO code                                     ");
		query.append("FROM   TACDSYSD                                           ");
		query.append("WHERE  1=1                                                ");
		query.append("  AND  cdsysm_id IN (SELECT cdsysm_id                     ");
		query.append("                        FROM TACDSYSM                     ");
		query.append("                        WHERE list_type='LANG'            ");
		query.append("                    )                                     ");
		query.append("  AND  UPPER(is_use) = UPPER('Y')                         ");
		query.append("ORDER BY ISNULL(ord_no, '99999999')                                           ");
		query.append(") langCode                                        		");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());

        return QuerySqlBuffer.listToString(resultList);
	}


	public List findLanguages() 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                                                	");
		query.append("       CDSYSD_NO code                                     ");
		query.append("FROM   TACDSYSD                                           ");
		query.append("WHERE  1=1                                                ");
		query.append("  AND  cdsysm_id IN (SELECT cdsysm_id                     ");
		query.append("                        FROM TACDSYSM                     ");
		query.append("                        WHERE list_type='LANG'            ");
		query.append("                    )                                     ");
		query.append("  AND  is_use = 'Y'                         				");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());

        return resultList;
	}
	
	public List findCompanies() 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                                                	");
		query.append("       COMP_NO code                                       ");
		query.append("FROM   TACOMP                                             ");
		query.append("WHERE 1=1     						                    ");
        query.append("    and is_use  = 'Y'							            ");

        List resultList = getJdbcTemplate().queryForList(query.toString());

        return resultList;
	}


	@Override
	public List<Map> findDecoMap()
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                                                    		");
		query.append("       x.comp_no                                               	");
		query.append("       ,x.bean_no													");
		query.append("       ,y.package_no                                         		");
		query.append("FROM   TACOMPFUNC x INNER JOIN TACOMP y ON x.comp_no = y.comp_no 	");
		query.append("WHERE  1=1                                                 		");
		query.append("  AND  x.is_use  = 'Y'        									");


        List resultList = getJdbcTemplate().queryForList(query.toString());

        return resultList;
	}


	@Override
	public void saveAccessLog(User user, String path) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public Map<String, String> executeBatch(int stActInt, String auditKey,
			String fileName, Map<String, String> auditMap, User user) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List findSysCodes()
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT									");
		query.append("       cdsysd_no cdsysdNo,				");
		query.append("       list_type listType,				");
		query.append("       description,						");
		query.append("       param1,							");
		query.append("       param2,							");
		query.append("       param3,                            ");
		query.append("       x.key_type+'.'+x.key_no codeLabel  ");
        query.append("       ,y.lang                            ");
        query.append("       ,REPlACE(REPLACE(REPLACE(y.key_name,CHAR(10),''),CHAR(13),''),CHAR(0),'') AS keyName                   ");
        query.append("FROM   TACDSYSD x INNER JOIN TALANG y ON x.key_type = y.key_type AND x.key_no = y.key_no                      ");
        query.append("INNER JOIN (SELECT cdsysd_no lang, is_use FROM TACDSYSD WHERE list_type ='LANG' AND is_use ='Y') z ON z.lang = y.lang AND z.is_use ='Y'           ");
        query.append("WHERE  x.is_use = 'Y'                     ");
        query.append("ORDER BY list_type, ord_no                ");

        List resultList = getJdbcTemplate().queryForList(query.toString());

        return resultList;
	}
}