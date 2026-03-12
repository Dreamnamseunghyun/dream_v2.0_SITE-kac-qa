package dream.mgr.usrgrp.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.mgr.usrgrp.dao.MaUsrGrpAuthListDAO;
import dream.mgr.usrgrp.dto.MaUsrGrpCommonDTO;

/**
 * 권한그룹 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maUsrGrpAuthListDAOTarget"
 * @spring.txbn id="maUsrGrpAuthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaUsrGrpAuthListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaUsrGrpAuthListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUsrGrpCommonDTO
     * @param admin 
     * @return List
     */
    public List findUsrGrpAuthList(MaUsrGrpCommonDTO maUsrGrpCommonDTO, boolean admin)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT a.*, MIN(a.lvl) OVER() AS MINLVL FROM (        ");
        query.append("SELECT                                                ");
        query.append("       x.menu_id ID,                                    ");
        query.append("      '1' SEQNO,                                      ");
        query.append("      'MENU' TYPEDESC,                                ");
        query.append("      (SELECT a.key_name                              ");
        query.append("       FROM   TALANG a                                ");
        query.append("       WHERE  a.key_no = x.key_no                     ");
        query.append("         AND  a.key_type ='MENU'                      ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') DESCRIPTION,             ");
        query.append("      ISNULL( (SELECT '1' FROM TAUSRGRPMENU y            ");
        query.append("            WHERE  y.menu_id = x.menu_id              ");
        query.append("              AND  y.comp_no ='"+maUsrGrpCommonDTO.getCompNo()+"'                  ");
        query.append("              AND  y.usrgrp_id ='"+maUsrGrpCommonDTO.getUsrGrpId()+"'), '') AUTH , ");
        query.append("      'MENU' TYPE,                                    ");
        query.append("      x.menu_id KEYNO,                                ");
        query.append("      x.menu_id CODE,                                 ");
        query.append("      x.p_menu_id PCODE,                              ");
        query.append("      y.page_id PAGEID                                ");
//        query.append("      MIN(LEVEL) OVER() AS minLvl                     ");
        query.append("      ,z.lvl LVL                                      ");
        query.append("      ,x.page_id EXTCODE                              ");
        query.append("FROM  TAMENU x LEFT OUTER JOIN TAPAGE y                              ");
        query.append("ON    x.page_id = y.page_id , (SELECT * FROM dbo.SFAMENU_ALL('0'))z                                ");
        query.append("  WHERE x.menu_id=z.menu_id                                ");
        query.append("  AND x.is_use = 'Y'                                  ");
        query.append("  AND x.service_type = 'WEB'                          ");
        if(!admin) query.append(" AND x.is_system = 'N'                     ");
/*        if(!"".equals(maUsrGrpCommonDTO.getUsrGrpId()))
            query.append("    AND x.menu_id IN(SELECT z.menu_id FROM TAUSRGRPMENU z where z.comp_no='"+maUsrGrpCommonDTO.getCompNo()+"' and z.usrgrp_id='"+maUsrGrpCommonDTO.getUsrGrpId()+"')");*/
        query.append(") a                           ");

         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public List findUsrGrpAuthPageList(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT                                           ");
        query.append("       ROW_NUMBER()                              ");
        query.append("       OVER(ORDER BY x.page_id    ) ID,          ");
        query.append("      '1' SEQNO,                                 ");
        query.append("      'PAGE' TYPEDESC,                           ");
        query.append("      x.description +' - '+(SELECT a.key_name                         ");
        query.append("       FROM   TALANG a                           ");
        query.append("       WHERE  a.key_no = y.key_no                ");
        query.append("         AND  a.key_type = y.key_type            ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') DESCRIPTION,             ");
//        query.append("       x.description,                            ");
        query.append("       ISNULL((SELECT '1' FROM TAUGPGPGAU b         ");
        query.append("        WHERE b.pgpage_id = y.pgpage_id          ");
        query.append("            AND b.usrgrp_id = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') AUTH, ");
        query.append("       'TAB' TYPE,                               ");
        query.append("       y.pgpage_id KEYNO,                        ");
        query.append("       x.page_id CODE,                           ");
        query.append("       y.page_id PCODE,                          ");
        query.append("       x.page_id PAGEID,                         ");
        query.append("       '1' AS MINLVL,                            ");
        query.append("       '1' AS LVL,                               ");
        query.append("       x.page_id EXTCODE                         ");
        query.append("FROM   TAPAGE x LEFT  JOIN TAPGPAGE y       ");
        query.append("ON  x.page_id = y.c_page_id                ");
        //query.append("  AND  y.is_use = 'Y'                            ");
        //query.append("  AND  x.is_chkauth = 'Y'                        ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public List findUsrGrpAuthButtonList(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT                                            ");
        query.append("       a.page_id AS ID,                           ");
        query.append("       '1' AS SEQNO,                              ");
        query.append("       'BUTTON' TYPEDESC,                         ");
        query.append("      (SELECT a.key_name                              ");
        query.append("       FROM   TALANG a                                ");
        query.append("       WHERE  a.key_no = x.key_no                     ");
        query.append("         AND  a.key_type =x.key_type                  ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') DESCRIPTION,             ");
        
//        query.append("       (SELECT b.description                      ");
//        query.append("        FROM TABUTTON b                           ");
//        query.append("        WHERE b.button_id = x.button_id           ");
//        query.append("        ) AS description,                         ");
        query.append("       ISNULL((SELECT '1' FROM TAUGPGBTNAU b         ");
        query.append("            WHERE   b.pgbtn_id = x.pgbtn_id       ");
        query.append("              AND   b.usrgrp_id = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') AUTH,");
        query.append("       'BUTTON' TYPE,                             ");
        query.append("       x.pgbtn_id KEYNO,                          ");
        query.append("       '' CODE,                                   ");
        query.append("       CONVERT(varchar,x.page_id)  PCODE,         ");
        query.append("       a.page_id PAGEID,                          ");
        query.append("       '1' AS MINLVL,                             ");
        query.append("       '1' AS LVL                                 ");
        query.append("FROM   TAPAGE a ,TAPGBTN x                        ");
        query.append("WHERE  a.page_id = x.page_id                      ");
        query.append("  AND  x.is_use = 'Y'                             ");
        query.append("  AND  x.is_chkauth = 'Y'                         ");
//        query.append("  AND  1=2                         ");

        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUsrGrpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.comp_no", maUsrGrpCommonDTO.getFilterCompNo());
        query.getLikeQuery("x.group_name", maUsrGrpCommonDTO.getFilterGroupName());
        return query.toString();
    }


    public int insertMenuAuth(String menu_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAUSRGRPMENU                 ");
        query.append("(                                        ");
        query.append("    usrgrpmenu_id,   comp_no,            ");
        query.append("    usrgrp_id,       menu_id             ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    NEXT VALUE FOR SQAUSRGRPMENU_ID, ?,         ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getCompNo(),
                maUsrGrpCommonDTO.getUsrGrpId(),
                menu_id
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
        
    }

    public int deleteMenuAuth(String menu_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAUSRGRPMENU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'     ");
        query.append("  AND  menu_id     = '"+menu_id+"'                             ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int insertTabAuth(String pgPageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAUGPGPGAU                   ");
        query.append("(                                        ");
        query.append("    ugpgpgau_id,                         ");
        query.append("    usrgrp_id,       pgpage_id           ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    NEXT VALUE FOR SQAUGPGPGAU_ID,              ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pgPageId
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int deleteTabAuth(String pgPageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAUGPGPGAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'   ");
        query.append("  AND  pgpage_id     = '"+pgPageId+"'                        ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    public int chkTabAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGPGAU									   		");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("pgpage_id", keyNo);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

    public int insertBtnAuth(String pgbtn_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAUGPGBTNAU                  ");
        query.append("(                                        ");
        query.append("    ugpgbtnau_id,                        ");
        query.append("    usrgrp_id,       pgbtn_id            ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    NEXT VALUE FOR SQAUGPGBTN_ID,               ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pgbtn_id
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int deleteBtnAuth(String pgbtn_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAUGPGBTNAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'    ");
        query.append("  AND  pgbtn_id    = '"+pgbtn_id+"'                           ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    public int chkBtnAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGBTNAU									   	");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("pgbtn_id", keyNo);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

    public List findNoMenuUsrGrpAuthPageList(  MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT                                            ");
        query.append("       ROW_NUMBER()                               ");
        query.append("       OVER(ORDER BY x.page_id    ) ID,           ");
        query.append("      '1' SEQNO,                                  ");
        query.append("      'PAGE' TYPEDESC,                            ");
        query.append("       x.description,                             ");
        query.append("       ISNULL((SELECT '1' FROM TAUGPGAU b            ");
        query.append("        WHERE b.page_id = x.page_id               ");
        query.append("            AND b.usrgrp_id ='"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') AUTH,");
        query.append("       'PAGE' TYPE,                               ");
        query.append("       x.page_id KEYNO,                           ");
        query.append("       x.page_id CODE,                            ");
        query.append("       '' PCODE,                                  ");
        query.append("       x.page_id PAGEID,                          ");
        query.append("       '1' AS MINLVL,                             ");
        query.append("       '1' AS LVL,                                ");
        query.append("       x.page_id EXTCODE                          ");
        query.append("FROM   TAPAGE x                                   ");
        query.append("WHERE NOT EXISTS (SELECT 1                        ");
        query.append("                  FROM   TAPGPAGE a               ");
        query.append("                  WHERE  a.c_page_id = x.page_id  ");
        query.append("                  UNION ALL                       ");
        query.append("                  SELECT 1                        ");
        query.append("                  FROM   TAMENU b                 ");
        query.append("                  WHERE  b.page_id = x.page_id    ");
        query.append("                 )                                ");
        query.append("  AND x.is_chkauth = 'Y'                          ");
        query.append("  AND x.is_use = 'Y'                              ");


        return getJdbcTemplate().queryForList(query.toString());
    }

    public int insertPageAuth(String pageId,MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAUGPGAU                     ");
        query.append("(                                        ");
        query.append("    ugpgau_id,                           ");
        query.append("    usrgrp_id,       page_id             ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    NEXT VALUE FOR SQAUGPGAU_ID,                ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pageId
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public int deletePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAUGPGAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"' ");
        query.append("  AND  page_id    = '"+pageId+"'                           ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
	public int chkPageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGAU									    	");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("page_id", pageId);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

	public int chkMenuAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUSRGRPMENU									    ");
        query.append("WHERE  1=1												");
        query.getAndQuery("comp_no",  maUsrGrpCommonDTO.getCompNo());
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("menu_id", keyNo);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

	@Override
	public int deleteAllBtnAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("DELETE z FROM TAUGPGBTNAU z											");
		query.append("WHERE z.pgbtn_id IN (SELECT a.pgbtn_id								");
		query.append("                     FROM   TAPGBTN a									");
		query.append("                     WHERE  a.page_id IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGEINMENU_ALL(?) AS x)	");
		query.append("                    )						                			");
		query.append("AND z.usrgrp_id = ?                        	                		");
		query.append("AND z.comp_no = ?                        	                			");

		Object[] objects = new Object[] {
				menuId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllTabAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("DELETE z FROM TAUGPGPGAU z											");
		query.append("WHERE pgpage_id IN (SELECT a.pgpage_id								");
		query.append("                    FROM   TAPGPAGE a									");
		query.append("                    WHERE  a.c_page_id  IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGEINMENU_ALL(?) AS x)	");
		query.append("                     )						                		");
		query.append("AND z.usrgrp_id = ?                        	                		");
		query.append("AND z.comp_no = ?                        	                			");

		Object[] objects = new Object[] {
				menuId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE z FROM TAUGPGAU z														");
		query.append("WHERE z.page_id  IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)	");
		query.append("AND z.usrgrp_id = ?                   										");
		query.append("AND z.comp_no = ?                   											");


		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int delteAllMenuAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE z FROM TAUSRGRPMENU z    												");
		query.append("WHERE z.menu_id  IN (SELECT menu_id FROM dbo.SFAMENU_CALL(?,''))              ");
		query.append("AND z.usrgrp_id = ?                   										");
		query.append("AND z.comp_no = ?                   											");

		Object[] objects = new Object[] {
				menuId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllBtnAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id, comp_no)	            ");
		query.append("SELECT NEXT VALUE FOR SQAUGPGBTN_ID, ?, a.pgbtn_id, ?					                ");
		query.append("FROM   TAPGBTN a							                    	                ");
		query.append("WHERE  a.page_id IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGEINMENU_ALL(?) AS x)				");


		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllTabAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id, comp_no)	                                    ");
		query.append("SELECT NEXT VALUE FOR SQAUGPGPGAU_ID, a.usrgrp_id, a.pgpage_id, a.comp_no  	                                    ");
		query.append("FROM (                                                    			                                    ");
		query.append("       SELECT ? as usrgrp_id, a.pgpage_id, ? as comp_no             			                            ");
		query.append("       FROM   TAPGPAGE a                            							                            ");
		query.append("       WHERE  a.c_page_id  IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGEINMENU_ALL(?) AS x)						    ");
		query.append("       group by a.pgpage_id                                                                               ");
		query.append("    ) a                                                                                                   ");



		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,menuId
				
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPageAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGAU(ugpgau_id, usrgrp_id, page_id, comp_no)			");
		query.append("SELECT 																");
		query.append("       NEXT VALUE FOR SQAUGPGAU_ID, ?, a.page_id, ?					");
		query.append("FROM (SELECT DISTINCT(x.page_id)										");
		query.append("		FROM   dbo.SFAPGPAGEINMENU_ALL(?) AS x) a						");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllMenuAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUSRGRPMENU(comp_no, usrgrpmenu_id, usrgrp_id, menu_id)	");
		query.append("SELECT ?, NEXT VALUE FOR SQAUSRGRPMENU_ID,  ?, x.menu_id              ");
		query.append("FROM   dbo.SFAMENU_CALL(?,'') AS x                            		");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getCompNo()
				,maUsrGrpCommonDTO.getUsrGrpId()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public List findUsrGrpPageList(MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("WITH PAGEDATA AS(																");
        query.append("    SELECT                                         							");
        query.append("           y.page_id  pPageId                    								");
        query.append("           ,ISNULL(y.c_page_id, x.page_id) pageId    							");
        query.append("           ,x.description                        								");
        query.append("           ,x.file_name                            							");
        query.append("           ,y.ord_no ordNo                        							");
        query.append("           ,pgpage_id                            								");
        query.append("    FROM   TAPAGE x LEFT OUTER JOIN TAPGPAGE y                    			");
        query.append("      ON   x.page_id = y.c_page_id            								");
        query.append("    WHERE  x.is_chkauth = 'Y'                     							");
        query.append("      AND  x.is_use ='Y'                     									");
        query.append(")																				");
        query.append(", PGPAGEDATA AS(																");
        query.append("    SELECT    																");
        query.append("           z.pageId															");
        query.append("           ,z.pPageId															");
        query.append("           ,z.description														");
        query.append("           ,z.file_name														");
        query.append("           ,z.ordNo															");
        query.append("           ,z.pgpage_id														");
        query.append("           , 1 AS LVL															");
        query.append("           , convert(varchar(255), z.pageId) sort  							");
        query.append("    FROM   PAGEDATA AS z														");
        query.append("    WHERE  z.pageId = (SELECT a.page_id FROM TAMENU a WHERE a.menu_id = ?)	");
        query.append("    UNION ALL																	");
        query.append("    SELECT    																");
        query.append("           c.pageId															");
        query.append("           ,c.pPageId															");
        query.append("           ,c.description														");
        query.append("           ,c.file_name														");
        query.append("           ,c.ordNo															");
        query.append("           ,c.pgpage_id														");
        query.append("           ,d.LVL+ 1															");
        query.append("           , CONVERT(VARCHAR(255), CONVERT(NVARCHAR,d.sort) + ',' +  CONVERT(VARCHAR(255), c.pageId)) sort	");
        query.append("    FROM   PAGEDATA AS c INNER JOIN pgpageData AS d ON c.pPageId = d.pageId	");
        query.append("    WHERE  1 = 1																");
        query.append(")																				");
        query.append("SELECT 																		");
        query.append("        ROW_NUMBER() OVER(ORDER BY x.ordNo) id                                ");
        query.append("       ,'' seqNo                                    							");
        query.append("       ,x.pageId                                    							");
        query.append("       ,x.pPageId                                    							");
        query.append("       ,x.description                                							");
        query.append("       ,x.file_name fileName                        							");
        query.append("       ,(SELECT a.key_name                        							");
        query.append("         FROM   TALANG a, TAMENU b                    						");
        query.append("         WHERE  a.key_no = b.key_no                							");
        query.append("           AND  a.key_type = b.key_type            							");
        query.append("           AND  a.lang =  ?                           						");
        query.append("           AND  b.menu_id = 133 ) menuDesc                                    ");
        query.append("       ,CASE ISNULL((SELECT TOP 1 '1' FROM TAUGPGAU b      					");
        query.append("                     WHERE  b.page_id = x.pageId     							");
        query.append("                       AND  b.usrgrp_id = ?          							");
        query.append("                  ),'')                            							");
        query.append("        WHEN '1'  THEN CASE ISNULL(x.pPageId,0)            					");
        query.append("                       WHEN 0 THEN '1'                						");
        query.append("                       ELSE ISNULL((SELECT '1' FROM TAUGPGPGAU b              ");
        query.append("                                    WHERE  b.pgpage_id = x.pgpage_id          ");
        query.append("                                      AND  b.usrgrp_id = ?),'')               ");
        query.append("                       END                            						");
        query.append("        ELSE ''                                    							");
        query.append("        END as auth    														");
        query.append("        ,sort CURPATH															");
        query.append("        ,CASE sort															");
        query.append("        WHEN REPLACE(sort,','+convert(nvarchar,x.pageId),'') THEN ''			");
        query.append("        ELSE REPLACE(sort,','+convert(nvarchar,x.pageId),'')					");
        query.append("        END PPATH,        													");
        query.append("        LVL,																	");
        query.append("        MIN(LVL) over () MINLVL     											");
        query.append("FROM PAGEDATA as x, pgpageData y												");
        query.append("WHERE x.pageId = y.pageId														");

        Object[] objects = new Object[] {
        		maUsrGrpCommonDTO.getMenuId(),
        		maUsrGrpCommonDTO.getUserLang(),
        		maUsrGrpCommonDTO.getUsrGrpId(),
        		maUsrGrpCommonDTO.getUsrGrpId()
		};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public int deleteAllPageBtnAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE z FROM TAUGPGBTNAU AS z												");
		query.append("WHERE z.pgbtn_id IN (SELECT a.pgbtn_id                        				");
		query.append("                     FROM   TAPGBTN a                            				");
		query.append("                     WHERE  a.page_id IN (SELECT DISTINCT(page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)	");
		query.append("                     )                                        				");
		query.append("AND z.usrgrp_id = ?                        	                				");
		query.append("AND z.comp_no = ?                        	                					");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPageTabAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE z FROM TAUGPGPGAU AS z													");
		query.append("WHERE pgpage_id IN (SELECT a.pgpage_id										");
		query.append("                    FROM   TAPGPAGE a											");
		query.append("                    WHERE  a.c_page_id  IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)	");
		query.append("					)                       	                				");
		query.append("AND z.usrgrp_id = ?                        	                				");
		query.append("AND z.comp_no = ?                        	                					");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPagePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE z FROM TAUGPGAU z														");
		query.append("WHERE z.page_id  IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)	");
		query.append("AND z.usrgrp_id = ?                   										");
		query.append("AND z.comp_no = ?                   											");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPageBtnAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id, comp_no)           ");
		query.append("SELECT NEXT VALUE FOR SQAUGPGBTN_ID, ?, a.pgbtn_id, ?					            ");
		query.append("FROM   TAPGBTN a                                                              ");
		query.append("WHERE  a.page_id IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)   ");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPageTabAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id, comp_no)			");
		query.append("SELECT NEXT VALUE FOR SQAUGPGPGAU_ID, ?, a.pgpage_id, ?             					");
		query.append("FROM   TAPGPAGE a                            									");
		query.append("WHERE  a.c_page_id IN (SELECT DISTINCT(x.page_id) FROM dbo.SFAPGPAGE_CALL(?) AS x)	");


		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPagePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("INSERT INTO TAUGPGAU(ugpgau_id, usrgrp_id, page_id, comp_no)					");
		query.append("SELECT 																		");
		query.append("       NEXT VALUE FOR sqaugpgau_id, ?, a.page_id, ?							");
		query.append("FROM (SELECT  distinct(x.page_id) page_id FROM dbo.SFAPGPAGE_CALL(?) AS x) a  ");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public List getMpageList(String menuId) {
		QuerySqlBuffer query = new QuerySqlBuffer(); 
		
		query.append("SELECT                                     									");
		query.append("      x.page_id as \"PAGEID\"           										");
		query.append("FROM  dbo.SFAMENU_CALL(?,'') AS x                            					");
		query.append("WHERE x.page_id IS NOT NULL             										");

		Object[] objects = new Object[] {
				menuId
		};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public List findUsrGrpBtnList(MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer(); 

		query.append("SELECT															");
		query.append("       '' seqNo													");
		query.append("       ,(SELECT x.key_name										");
		query.append("         FROM   TALANG x											");
		query.append("         WHERE  x.key_type = a.key_type							");
		query.append("           AND  x.key_no = a.key_no								");
		query.append("           AND  x.lang = ? ) btnDesc								");
		query.append("       ,b.button_no buttonNo										");
		query.append("       ,(SELECT y.description FROM TAPAGE y WHERE y.page_id = ? ) pageDesc	");
		query.append("       ,ISNULL((SELECT '1'										");
		query.append("             FROM   TAUGPGBTNAU k									");
		query.append("             WHERE  k.pgbtn_id = a.pgbtn_id						");
		query.append("               AND  k.usrgrp_id = ? ),'') auth 					");
		query.append("       ,a.pgbtn_id pgbtnId 										");
		query.append("       ,a.page_id pageId 											");
		query.append("FROM TAPGBTN a, TABUTTON b										");
		query.append("WHERE a.button_id = b.button_id									");
		query.append("  AND a.page_id = ?												");
		query.append("  AND a.is_chkauth = 'Y'                         					");
		
		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUserLang(),
				maUsrGrpCommonDTO.getPageId(),
				maUsrGrpCommonDTO.getUsrGrpId(),
				maUsrGrpCommonDTO.getPageId()
		};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public int deletePageBtnAuth(String pgbtnId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("DELETE FROM TAUGPGBTNAU 				");
		query.append("WHERE pgbtn_id  	=  ?				");
		query.append("  AND usrgrp_id  	=  ?				");
		query.append("  AND comp_no  	=  ?				");

		Object[] objects = new Object[] {
				pgbtnId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int grantPageBtnAuth(String pgbtnId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("INSERT INTO TAUGPGBTNAU                 	");
		query.append("(                                        	");
		query.append("    ugpgbtnau_id,    comp_no,    			");
		query.append("    usrgrp_id,       pgbtn_id             ");
		query.append(")VALUES                                  	");
		query.append("(                                        	");
		query.append("    NEXT VALUE FOR SQAUGPGBTN_ID, ?,      ");
		query.append("    ?,               ?                   	");
		query.append(")                                        	");

        
        Object[] objects = new Object[] {
        		maUsrGrpCommonDTO.getCompNo(),
                maUsrGrpCommonDTO.getUsrGrpId(),
                pgbtnId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
	}
}