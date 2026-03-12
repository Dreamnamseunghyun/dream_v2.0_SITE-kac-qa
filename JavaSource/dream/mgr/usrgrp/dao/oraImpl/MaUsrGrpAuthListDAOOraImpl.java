package dream.mgr.usrgrp.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaUsrGrpAuthListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaUsrGrpAuthListDAO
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
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT a.*, MIN(a.lvl) OVER() AS MINLVL FROM (        ");
        query.append("SELECT                                                ");
        query.append("       menu_id id,                                    ");
        query.append("      rownum seqNo,                                      ");
        query.append("      'MENU' typeDesc,                                ");
        query.append("      (SELECT a.key_name                              ");
        query.append("       FROM   TALANG a                                ");
        query.append("       WHERE  a.key_no = x.key_no                     ");
        query.append("         AND  a.key_type ='MENU'                      ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') description,             ");
        query.append("      NVL( (SELECT '1' FROM TAUSRGRPMENU y            ");
        query.append("            WHERE  y.menu_id = x.menu_id              ");
        query.append("              AND  y.comp_no ='"+maUsrGrpCommonDTO.getCompNo()+"'                  ");
        query.append("              AND  y.usrgrp_id ='"+maUsrGrpCommonDTO.getUsrGrpId()+"'), '') auth , ");
        query.append("      'MENU' type,                                    ");
        query.append("      x.menu_id keyNo,                                ");
        query.append("      x.menu_id code,                                 ");
        query.append("      x.p_menu_id pCode,                              ");
        query.append("      y.page_id pageId                                ");
//        query.append("      MIN(LEVEL) OVER() AS minLvl                     ");
        query.append("      ,LEVEL lvl                                      ");
        query.append("      ,x.page_id extCode                              ");
        query.append("FROM  TAMENU x, TAPAGE y                              ");
        query.append("WHERE x.page_id = y.page_id(+)                        ");
        query.append("  AND x.is_use = 'Y'                                  ");
        query.getStringEqualQuery("x.service_type", maUsrGrpCommonDTO.getFilterServiceType());
        if(!admin) query.append(" AND x.is_system = 'N'                     ");
        query.append("START WITH p_menu_id = '0'                            ");
        query.append("CONNECT BY PRIOR menu_id = p_menu_id                  ");
        query.append("ORDER SIBLINGS BY ord_no) a                           ");
        query.append("ORDER BY seqNo                          ");

         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public List findUsrGrpAuthPageList(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT                                           		");
        query.append("       ROW_NUMBER()                              	");
        query.append("       OVER(ORDER BY x.page_id    ) ID,          	");
        query.append("      '1' seqNo,                                 	");
        query.append("      'PAGE' typeDesc,                           	");
        query.append("      x.description ||' - '||(SELECT a.key_name                         	");
        query.append("       FROM   TALANG a                           	");
        query.append("       WHERE  a.key_no = y.key_no                	");
        query.append("         AND  a.key_type = y.key_type            	");
        query.append("         AND  a.lang = ?) description,                                 	");
        query.append("       'TAB' type, 	");
        query.append("       y.pgpage_id,	");
        query.append("       CASE NVL((SELECT '1' FROM TAUGPGPGAU b         	");
        query.append("                        WHERE  b.pgpage_id = y.pgpage_id          	");
        query.append("                            AND  b.usrgrp_id = ?),'')	");
        query.append("       WHEN '1' THEN NVL((SELECT '1' FROM TAUGPGAU b         	");
        query.append("                                    WHERE  b.page_id = x.page_id          	");
        query.append("                                    AND  b.usrgrp_id = ?	");
        query.append("                                    AND rownum = 1 ),'')	");
        query.append("       ELSE ''	");
        query.append("       END as auth,                              	");
        query.append("       y.pgpage_id keyNo,                        	");
        query.append("       x.page_id code,                           	");
        query.append("       y.page_id pCode,                          	");
        query.append("       x.page_id pageId,                         	");
        query.append("       '1' AS minLvl,                            	");
        query.append("       '1' AS lvl,                               	");
        query.append("       x.page_id extCode                         	");
        query.append("FROM   TAPAGE x, TAPGPAGE y                      	");
        query.append("WHERE  x.page_id = y.c_page_id(+)             	");

        
        query.append("SELECT                                           ");
        query.append("       ROW_NUMBER()                              ");
        query.append("       OVER(ORDER BY x.page_id    ) ID,          ");
        query.append("      '1' seqNo,                                 ");
        query.append("      'PAGE' typeDesc,                           ");
        query.append("      x.description ||' - '||(SELECT a.key_name                         ");
        query.append("       FROM   TALANG a                           ");
        query.append("       WHERE  a.key_no = y.key_no                ");
        query.append("         AND  a.key_type = y.key_type            ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') description,             ");
//        query.append("       x.description,                            ");
        query.append("       NVL((SELECT '1' FROM TAUGPGPGAU b         ");
        query.append("        WHERE b.pgpage_id = y.pgpage_id          ");
        query.append("            AND b.usrgrp_id = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') auth, ");
        query.append("       'TAB' type,                               ");
        query.append("       y.pgpage_id keyNo,                        ");
        query.append("       x.page_id code,                           ");
        query.append("       y.page_id pCode,                          ");
        query.append("       x.page_id pageId,                         ");
        query.append("       '1' AS minLvl,                            ");
        query.append("       '1' AS lvl,                               ");
        query.append("       x.page_id extCode                         ");
        query.append("FROM   TAPAGE x, TAPGPAGE y                      ");
        query.append("WHERE  x.page_id = y.c_page_id(+)                ");
        //query.append("  AND  y.is_use = 'Y'                            ");
        //query.append("  AND  x.is_chkauth = 'Y'                        ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public List findUsrGrpAuthButtonList(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT                                            ");
        query.append("       a.page_id AS ID,                           ");
        query.append("       '1' AS seqNo,                              ");
        query.append("       'BUTTON' typeDesc,                         ");
        query.append("      (SELECT a.key_name                              ");
        query.append("       FROM   TALANG a                                ");
        query.append("       WHERE  a.key_no = x.key_no                     ");
        query.append("         AND  a.key_type =x.key_type                  ");
        query.append("         AND  a.lang = '"+maUsrGrpCommonDTO.getUserLang()+"') description,             ");
        
//        query.append("       (SELECT b.description                      ");
//        query.append("        FROM TABUTTON b                           ");
//        query.append("        WHERE b.button_id = x.button_id           ");
//        query.append("        ) AS description,                         ");
        query.append("       NVL((SELECT '1' FROM TAUGPGBTNAU b         ");
        query.append("            WHERE   b.pgbtn_id = x.pgbtn_id       ");
        query.append("              AND   b.usrgrp_id = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') auth,");
        query.append("       'BUTTON' type,                             ");
        query.append("       x.pgbtn_id keyNo,                          ");
        query.append("       '' code,                                   ");
        query.append("       to_char(x.page_id)  pCode,                 ");
        query.append("       a.page_id pageId,                          ");
        query.append("       '1' AS minLvl,                             ");
        query.append("       '1' AS lvl                                 ");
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
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", maUsrGrpCommonDTO.getFilterCompNo());
        query.getLikeQuery("x.group_name", maUsrGrpCommonDTO.getFilterGroupName());
        return query.toString();
    }


    public int insertMenuAuth(String menu_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAUSRGRPMENU                 ");
        query.append("(                                        ");
        query.append("    usrgrpmenu_id,   comp_no,            ");
        query.append("    usrgrp_id,       menu_id             ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    SQAUSRGRPMENU_ID.nextVal, ?,         ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getCompNo(),
                maUsrGrpCommonDTO.getUsrGrpId(),
                menu_id
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    public int deleteMenuAuth(String menu_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAUSRGRPMENU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'     ");
        query.append("  AND  menu_id     = '"+menu_id+"'                             ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int insertTabAuth(String pgPageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAUGPGPGAU                   ");
        query.append("(                                        ");
        query.append("    ugpgpgau_id,                         ");
        query.append("    usrgrp_id,       pgpage_id           ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    SQAUGPGPGAU_ID.nextVal,              ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pgPageId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int deleteTabAuth(String pgPageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAUGPGPGAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'   ");
        query.append("  AND  pgpage_id     = '"+pgPageId+"'                        ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    public int chkTabAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGPGAU									   		");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("pgpage_id", keyNo);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

    public int insertBtnAuth(String pgbtn_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAUGPGBTNAU                  ");
        query.append("(                                        ");
        query.append("    ugpgbtnau_id,                        ");
        query.append("    usrgrp_id,       pgbtn_id            ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    SQAUGPGBTN_ID.nextVal,               ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pgbtn_id
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int deleteBtnAuth(String pgbtn_id, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAUGPGBTNAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"'    ");
        query.append("  AND  pgbtn_id    = '"+pgbtn_id+"'                           ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    public int chkBtnAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGBTNAU									   	");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("pgbtn_id", keyNo);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

    public List findNoMenuUsrGrpAuthPageList(  MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT                                            ");
        query.append("       ROW_NUMBER()                               ");
        query.append("       OVER(ORDER BY x.page_id    ) ID,           ");
        query.append("      '1' seqNo,                                  ");
        query.append("      'PAGE' typeDesc,                            ");
        query.append("       x.description,                             ");
        query.append("       NVL((SELECT '1' FROM TAUGPGAU b            ");
        query.append("        WHERE b.page_id = x.page_id               ");
        query.append("            AND b.usrgrp_id ='"+maUsrGrpCommonDTO.getUsrGrpId()+"'),'') auth,");
        query.append("       'PAGE' TYPE,                               ");
        query.append("       x.page_id keyNo,                           ");
        query.append("       x.page_id code,                            ");
        query.append("       '' pCode,                                  ");
        query.append("       x.page_id pageId,                          ");
        query.append("       '1' AS minLvl,                             ");
        query.append("       '1' AS lvl,                                ");
        query.append("       x.page_id extCode                          ");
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAUGPGAU                     ");
        query.append("(                                        ");
        query.append("    ugpgau_id,                           ");
        query.append("    usrgrp_id,       page_id             ");
        query.append(")VALUES                                  ");
        query.append("(                                        ");
        query.append("    SQAUGPGAU_ID.nextVal,                ");
        query.append("    ?,               ?                   ");
        query.append(")                                        ");

        
        Object[] objects = new Object[] {
                maUsrGrpCommonDTO.getUsrGrpId(),
                pageId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int deletePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAUGPGAU                                       ");
        query.append("WHERE  usrgrp_id   = '"+maUsrGrpCommonDTO.getUsrGrpId()+"' ");
        query.append("  AND  page_id    = '"+pageId+"'                           ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
	public int chkPageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM   TAUGPGAU									    	");
        query.append("WHERE  1=1												");
        query.getAndQuery("usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
        query.getAndQuery("page_id", pageId);
        
        return getJdbcTemplate().queryForInt(query.toString());
	}

	public int chkMenuAuth(String keyNo, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();
        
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
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGBTNAU z										");
		query.append("WHERE z.pgbtn_id IN (SELECT a.pgbtn_id						");
		query.append("                     FROM   TAPGBTN a							");
		query.append("                     WHERE  a.page_id IN (SELECT 				");
		query.append("                                                 DISTINCT(x.page_id)	");
		query.append("                                          FROM   TAPAGE x 	");
		query.append("                                                 LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id				");
		query.append("                                                 START WITH x.page_id IN (SELECT 									");
		query.append("                                                                                 x.page_id						");
		query.append("                                                                          FROM   TAMENU x							");
		query.append("                                                                          WHERE  x.page_id IS NOT NULL 			");
		query.append("                                                                          START WITH menu_id = ?                  ");
		query.append("                                                                          CONNECT BY PRIOR menu_id = p_menu_id    ");
		query.append("                                                                         )                            			");
		query.append("                                                 CONNECT BY PRIOR y.c_page_id = x.page_id                         ");
		query.append("                                          )	                ");
		query.append("                     )						                ");
		query.append("AND z.usrgrp_id = ?                        	                ");
		query.append("AND z.comp_no = ?                        	                ");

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
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGPGAU z										");
		query.append("WHERE pgpage_id IN (SELECT a.pgpage_id						");
		query.append("                    FROM   TAPGPAGE a							");
		query.append("                    WHERE  a.c_page_id  IN (SELECT 				");
		query.append("                                                 DISTINCT(x.page_id)	");
		query.append("                                          FROM   TAPAGE x 	");
		query.append("                                                 LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id				");
		query.append("                                                 START WITH x.page_id IN (SELECT 									");
		query.append("                                                                                 x.page_id						");
		query.append("                                                                          FROM   TAMENU x							");
		query.append("                                                                          WHERE  x.page_id IS NOT NULL 			");
		query.append("                                                                          START WITH menu_id = ?                  ");
		query.append("                                                                          CONNECT BY PRIOR menu_id = p_menu_id    ");
		query.append("                                                                         )                            			");
		query.append("                                                 CONNECT BY PRIOR y.c_page_id = x.page_id                         ");
		query.append("                                          )	                ");
		query.append("                     )						                ");
		query.append("AND z.usrgrp_id = ?                        	                ");
		query.append("AND z.comp_no = ?                        	                ");

		Object[] objects = new Object[] {
				menuId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGAU z				");
		query.append("WHERE z.page_id  IN (SELECT 			");
		query.append("                            DISTINCT(x.page_id)											");
		query.append("                     FROM   TAPAGE x 	");
		query.append("                            LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id				");
		query.append("                            START WITH x.page_id = ?									");
		query.append("                            CONNECT BY PRIOR y.c_page_id = x.page_id                         ");
		query.append("                     )	            ");
		query.append("AND z.usrgrp_id = ?                   ");
		query.append("AND z.comp_no = ?                   ");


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
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUSRGRPMENU z    							");
		query.append("WHERE z.menu_id  IN (SELECT                               ");
		query.append("                            x.menu_id                     ");
		query.append("                     FROM   TAMENU x                      ");
		query.append("                     WHERE  1 = 1         				");
		query.append("                     START WITH menu_id = ?               ");
		query.append("                     CONNECT BY PRIOR menu_id = p_menu_id ");
		query.append("                    )                                   	");
		query.append("AND z.usrgrp_id = ?                   					");
		query.append("AND z.comp_no = ?                   						");

		Object[] objects = new Object[] {
				menuId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllBtnAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id, comp_no)	            ");
		query.append("SELECT SQAUGPGBTN_ID.nextval, ?, a.pgbtn_id, ?					                ");
		query.append("FROM   TAPGBTN a							                    	                ");
		query.append("WHERE  a.page_id IN (SELECT 				                    	                ");
		query.append("                            DISTINCT(x.page_id)                  	                ");
		query.append("                     FROM   TAPAGE x 		                    	                ");
		query.append("                            LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id	");
		query.append("                            START WITH x.page_id IN (SELECT 						");
		query.append("                                                            x.page_id				");
		query.append("                                                     FROM TAMENU x				");
		query.append("                                                     WHERE x.page_id IS NOT NULL 	");
		query.append("                                                     START WITH menu_id = ?    	");
		query.append("                                                     CONNECT BY PRIOR menu_id = p_menu_id ");
		query.append("                                                    )                            	");
		query.append("                            CONNECT BY PRIOR y.c_page_id = x.page_id            	");
		query.append("                    )																");
		 query.append("  AND  a.is_chkauth = 'Y'                         								");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllTabAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id, comp_no)	                                    ");
		query.append("SELECT SQAUGPGPGAU_ID.nextval, a.usrgrp_id, a.pgpage_id, a.comp_no  	                                    ");
		query.append("FROM (                                                    			                                    ");
		query.append("       SELECT ? as usrgrp_id, a.pgpage_id, ? as comp_no             			                            ");
		query.append("       FROM   TAPGPAGE a                            							                            ");
		query.append("       WHERE  a.c_page_id  IN (SELECT                 						                            ");
		query.append("                                    DISTINCT(x.page_id)						                            ");
		query.append("                             FROM   TAPAGE x     							                                ");
		query.append("                                    LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id                	");
		query.append("                                    START WITH x.page_id IN (SELECT                                     	");
		query.append("                                                                    x.page_id                        	    ");
		query.append("                                                             FROM   TAMENU x                            	");
		query.append("                                                             WHERE  x.page_id IS NOT NULL             	");
		query.append("                                                             START WITH menu_id = ?                 		");
		query.append("                                                             CONNECT BY PRIOR menu_id = p_menu_id    	    ");
		query.append("                                                            )                                        	    ");
		query.append("                                    CONNECT BY PRIOR y.c_page_id = x.page_id                         	    ");
		query.append("                             )                    							                            ");
		query.append("        group by a.pgpage_id                                                                              ");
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
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGAU(ugpgau_id, usrgrp_id, page_id, comp_no)	");
		query.append("SELECT 														");
		query.append("       sqaugpgau_id.nextval, ?, page_id, ?					");
		query.append("FROM (SELECT  distinct(x.page_id) page_id                   	");
		query.append("FROM TAPAGE x                                             	");
		query.append("     LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id    	");
		query.append("START WITH x.page_id IN (SELECT                             	");
		query.append("                                x.page_id                    	");
		query.append("                         FROM   TAMENU x                    	");
		query.append("                         WHERE  x.page_id IS NOT NULL     	");
		query.append("                         START WITH menu_id = ?            	");
		query.append("                         CONNECT BY PRIOR menu_id = p_menu_id	");
		query.append("                        )                                    	");
		query.append(" CONNECT BY PRIOR y.c_page_id = x.page_id  					");
		query.append(")      														");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllMenuAuth(String menuId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUSRGRPMENU(comp_no, usrgrpmenu_id, usrgrp_id, menu_id)  ");
		query.append("SELECT ?, SQAUSRGRPMENU_ID.nextval,  ?, x.menu_id                     ");
		query.append("FROM   TAMENU x                            							");
		query.append("WHERE  1 = 1             												");
		query.append("START WITH menu_id = ?                 								");
		query.append("CONNECT BY PRIOR menu_id = p_menu_id    								");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getCompNo()
				,maUsrGrpCommonDTO.getUsrGrpId()
				,menuId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public List findUsrGrpPageList(MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT											");
        query.append("       rownum id                      			");
        query.append("       ,'' seqNo									");
        query.append("       ,pageId									");
        query.append("       ,pPageId									");
        query.append("       ,description								");
        query.append("       ,file_name fileName						");
        query.append("       ,(SELECT a.key_name						");
        query.append("         FROM TALANG a, TAMENU b					");
        query.append("         WHERE a.key_no = b.key_no				");
        query.append("           AND a.key_type = b.key_type			");
        query.append("           AND a.lang = ?							");
        query.append("           AND b.menu_id = ? ) menuDesc           ");
        query.append("       ,level lvl									");
        query.append("       ,CASE NVL((SELECT '1' FROM TAUGPGAU b      ");
        query.append("                  WHERE  b.page_id = x.pageId     ");
        query.append("                    AND  b.usrgrp_id = ?    		");
        query.append("                  ),'')    						");
        query.append("       WHEN '1'  THEN CASE NVL(pPageId,0)			");
        query.append("                      WHEN 0 THEN '1'				");
        query.append("                      ELSE NVL((SELECT '1' FROM TAUGPGPGAU b             	");
        query.append("                                WHERE  b.pgpage_id = x.pgpage_id          ");
        query.append("                                  AND  b.usrgrp_id = ?),'')   			");
        query.append("                      END							");
        query.append("       ELSE ''									");
        query.append("       END as auth								");
        query.append("       ,SUBSTR(SYS_CONNECT_BY_PATH(pageid, ','), 2) curpath		");
        query.append("       , CASE  SUBSTR(SYS_CONNECT_BY_PATH(pageid, ','), 2)		");
        query.append("         WHEN  REPLACE(SUBSTR(SYS_CONNECT_BY_PATH(pageid, ','), 2), ','||pageid)   THEN ''	");
        query.append("         ELSE  REPLACE(SUBSTR(SYS_CONNECT_BY_PATH(pageid, ','), 2), ','||pageid) 	");
        query.append("         END ppath	");
        query.append("FROM (											");
        query.append("		SELECT 										");
        query.append("            y.page_id  pPageId					");
        query.append("            ,NVL(y.c_page_id, x.page_id) pageId	");
        query.append("            ,x.description						");
        query.append("            ,x.file_name							");
        query.append("            ,y.ord_no ordNo						");
        query.append("            ,pgpage_id                        	");
        query.append("      FROM TAPAGE x LEFT OUTER JOIN  TAPGPAGE y ON x.page_id = y.c_page_id AND y.is_use = 'Y'                    		");
        query.append("      WHERE 1 = 1  								");
        query.append("        AND x.is_chkauth = 'Y'                    ");
        query.append("        AND x.is_use ='Y'      					");
        query.append("     )x											");
        query.append("START WITH pageId = (SELECT a.page_id FROM TAMENU a WHERE a.menu_id = ?)	");
        query.append("CONNECT BY PRIOR pageId = pPageId					");
        query.append("ORDER SIBLINGS BY ordNo							");

        Object[] objects = new Object[] {
        		maUsrGrpCommonDTO.getUserLang(),
        		maUsrGrpCommonDTO.getMenuId(),
        		maUsrGrpCommonDTO.getUsrGrpId(),
        		maUsrGrpCommonDTO.getUsrGrpId(),
        		maUsrGrpCommonDTO.getMenuId()
		};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public int deleteAllPageBtnAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGBTNAU z												");
		query.append("WHERE z.pgbtn_id IN (SELECT a.pgbtn_id                        		");
		query.append("                     FROM   TAPGBTN a                            		");
		query.append("                     WHERE  a.page_id IN (SELECT                 		");
		query.append("                                                 DISTINCT(x.page_id)  ");
		query.append("                                          FROM   TAPAGE x     		");
		query.append("                                                 LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id                	");
		query.append("                                                 START WITH x.page_id = ?    											");
		query.append("                                                 CONNECT BY PRIOR y.c_page_id = x.page_id                         	");
		query.append("                                          )                    		");
		query.append("                     )                                        		");
		query.append("AND z.usrgrp_id = ?                        	                		");
		query.append("AND z.comp_no = ?                        	                			");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPageTabAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGPGAU z										");
		query.append("WHERE pgpage_id IN (SELECT a.pgpage_id						");
		query.append("                    FROM   TAPGPAGE a							");
		query.append("                    WHERE  a.c_page_id  IN (SELECT 				");
		query.append("                                                 DISTINCT(x.page_id)	");
		query.append("                                          FROM   TAPAGE x 	");
		query.append("                                                 LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id				");
		query.append("                                                 START WITH x.page_id = ?											");
		query.append("                                                 CONNECT BY PRIOR y.c_page_id = x.page_id                         ");
		query.append("                                          )	                ");
		query.append("                     )						                ");
		query.append("AND z.usrgrp_id = ?                        	                ");
		query.append("AND z.comp_no = ?                        	                	");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int deleteAllPagePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGAU z				");
		query.append("WHERE z.page_id  IN (SELECT 			");
		query.append("                            DISTINCT(x.page_id)												");
		query.append("                     FROM   TAPAGE x 	");
		query.append("                            LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id				");
		query.append("                            START WITH x.page_id = ?		 									");
		query.append("                            CONNECT BY PRIOR y.c_page_id = x.page_id                         	");
		query.append("                     )	            ");
		query.append("AND z.usrgrp_id = ?                   ");
		query.append("AND z.comp_no = ?                   	");

		Object[] objects = new Object[] {
				pageId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPageBtnAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id, comp_no)           ");
		query.append("SELECT SQAUGPGBTN_ID.nextval, ?, a.pgbtn_id, ?					            ");
		query.append("FROM   TAPGBTN a                                                              ");
		query.append("WHERE  a.page_id IN (SELECT                                                   ");
		query.append("                            DISTINCT(x.page_id)                              	");
		query.append("                     FROM   TAPAGE x                                          ");
		query.append("                     LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id    	");
		query.append("                     START WITH x.page_id = ?									");
		query.append("                     CONNECT BY PRIOR y.c_page_id = x.page_id                	");
		query.append("                    )                         								");



		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPageTabAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id, comp_no)	");
		query.append("SELECT SQAUGPGPGAU_ID.nextval, ?, a.pgpage_id, ?             			");
		query.append("FROM   TAPGPAGE a                            							");
		query.append("WHERE  a.c_page_id  IN (SELECT                 							");
		query.append("                             DISTINCT(x.page_id)						");
		query.append("                      FROM   TAPAGE x     							");
		query.append("                             LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id                	");
		query.append("                             START WITH x.page_id = ?		                                     	");
		query.append("                             CONNECT BY PRIOR y.c_page_id = x.page_id                         	");
		query.append("                      )                    							");


		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public void grantAllPagePageAuth(String pageId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAUGPGAU(ugpgau_id, usrgrp_id, page_id, comp_no)	");
		query.append("SELECT 														");
		query.append("       sqaugpgau_id.nextval, ?, page_id, ?					");
		query.append("FROM (SELECT  distinct(x.page_id) page_id                   	");
		query.append("FROM TAPAGE x                                             	");
		query.append("     LEFT OUTER JOIN TAPGPAGE y ON x.page_id = y.page_id    	");
		query.append("START WITH x.page_id = ?                             			");
		query.append(" CONNECT BY PRIOR y.c_page_id = x.page_id  					");
		query.append(")      														");

		Object[] objects = new Object[] {
				maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
				,pageId
		};
		
        this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public List getMpageList(String menuId) {
		QueryBuffer query = new QueryBuffer(); 

		query.append("SELECT                                     		");
		query.append("      x.page_id as \"PAGEID\"           			");
		query.append("FROM   TAMENU x                            		");
		query.append("WHERE  x.page_id IS NOT NULL             			");
		query.append("START WITH menu_id = ?                  			");
		query.append("CONNECT BY prior menu_id = p_menu_id    			");

		Object[] objects = new Object[] {
				menuId
		};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public List findUsrGrpBtnList(MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer(); 

		query.append("SELECT															");
		query.append("       '' seqNo													");
		query.append("       ,(SELECT x.key_name										");
		query.append("         FROM   TALANG x											");
		query.append("         WHERE  x.key_type = a.key_type							");
		query.append("           AND  x.key_no = a.key_no								");
		query.append("           AND  x.lang = ? ) btnDesc								");
		query.append("       ,b.button_no buttonNo										");
		query.append("       ,(SELECT y.description FROM TAPAGE y WHERE y.page_id = ? ) pageDesc	");
		query.append("       ,NVL((SELECT '1'											");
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
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE FROM TAUGPGBTNAU z					");
		query.append("WHERE z.pgbtn_id  	=  ?				");
		query.append("  AND z.usrgrp_id  	=  ?				");
		query.append("  AND z.comp_no  		=  ?				");

		Object[] objects = new Object[] {
				pgbtnId
				,maUsrGrpCommonDTO.getUsrGrpId()
				,maUsrGrpCommonDTO.getCompNo()
		};
		
        return this.getJdbcTemplate().update(query.toString(),objects);
	}

	@Override
	public int grantPageBtnAuth(String pgbtnId, MaUsrGrpCommonDTO maUsrGrpCommonDTO) {
		QueryBuffer query = new QueryBuffer();
        
		query.append("INSERT INTO TAUGPGBTNAU                 	");
		query.append("(                                        	");
		query.append("    ugpgbtnau_id,    comp_no,    			");
		query.append("    usrgrp_id,       pgbtn_id             ");
		query.append(")VALUES                                  	");
		query.append("(                                        	");
		query.append("    SQAUGPGBTN_ID.nextVal, ?,        		");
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