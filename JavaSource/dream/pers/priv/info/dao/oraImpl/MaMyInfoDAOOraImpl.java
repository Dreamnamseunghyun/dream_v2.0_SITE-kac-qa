package dream.pers.priv.info.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.priv.info.dao.MaMyInfoDAO;
import dream.pers.priv.info.dto.MaMyInfoCommonDTO;

/**
 * 내정보 DAO
 * @author  kim21017
 * @version $Id: MaMyInfoDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMyInfoDAOTarget"
 * @spring.txbn id="maMyInfoDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMyInfoDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMyInfoDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMyInfoDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMyInfoCommonDTO
     * @return MaMyInfoCommonDTO
     */
	public MaMyInfoCommonDTO findDetail(MaMyInfoCommonDTO maMyInfoCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String loginId = maMyInfoCommonDTO.getUserId();
        String compNo  = maMyInfoCommonDTO.getCompNo();
        String lang	   = maMyInfoCommonDTO.getUserLang();
        
        query.append("SELECT									");
        query.append("		'"+loginId+"'			userId,		");
        query.append("		x.user_no				userNo,		");
        query.append("		x.user_no				loginNo,	");
        query.append("		x.user_name				userName,	");
        query.append("		(SELECT group_name					");
        query.append("		   FROM TAUSRGRP					");
        query.append("		  WHERE usrgrp_id = x.usrgrp_id		");
        query.append("		    AND comp_no = '"+compNo+"'		");
        query.append("		)						userGroup,	");
        query.append("		x.reg_date				regDate,	");
        query.append("		x.login_date			loginDate,	");
        query.append("		x.m_phone				phone,		");
        query.append("		x.e_mail				email,		");
        query.append("      x.alarm_view_yn         alarmViewYn,");
        query.append("		x.init_menu_id			menuId,		");
        query.append("		(SELECT (SELECT key_name			");
        query.append("					FROM TALANG				");
        query.append("					WHERE key_type='MENU'	");
        query.append("					  AND key_no =  tm.key_no");
        query.append("					  AND lang='"+lang+"')  ");
        query.append("		   FROM TAMENU tm					");
        query.append("		  WHERE menu_id = x.init_menu_id	");
        query.append("		)						menuDesc,	");
        query.append("		x.secur_grade			securGradeId,	     ");
        query.append("     (select 										        ");
        query.append("       nvl((select bb.key_name							");
        query.append("            from talang bb								");
        query.append("            where  bb.lang = '"+lang+"'					");
        query.append("            and aa.key_type = bb.key_type					");
        query.append("            and aa.key_no = bb.key_no), aa.description)	");
        query.append("       description										");
        query.append("      FROM TACDSYSD aa							");
        query.append("        where aa.list_type = 'SECUR_GRADE'         ");
        query.append("                  and aa.cdsysd_no = x.secur_grade ");
        query.append("      ) as securGradeDesc,                         ");
        query.append("		x.scrn_font_size			scrnFontSizeId,	 ");
        query.append("     (select 										        ");
        query.append("       nvl((select bb.key_name							");
        query.append("            from talang bb								");
        query.append("            where  bb.lang = '"+lang+"'					");
        query.append("            and aa.key_type = bb.key_type					");
        query.append("            and aa.key_no = bb.key_no), aa.description)	");
        query.append("       description										");
        query.append("      FROM TACDSYSD aa							");
        query.append("        where aa.list_type = 'SCRN_FONT_SIZE'      ");
        query.append("                  and aa.cdsysd_no = x.scrn_font_size ");
        query.append("      ) as scrnFontSizeDesc,                        ");
        query.append("		x.shift_type			shiftTypeId,	 ");
        query.append("     (select 										        ");
        query.append("       nvl((select bb.key_name							");
        query.append("            from talang bb								");
        query.append("            where  bb.lang = '"+lang+"'					");
        query.append("            and aa.key_type = bb.key_type					");
        query.append("            and aa.key_no = bb.key_no), aa.description)	");
        query.append("       description										");
        query.append("      FROM TACDSYSD aa							");
        query.append("        where aa.list_type = 'SHIFT_TYPE'      ");
        query.append("                  and aa.cdsysd_no = x.shift_type ");
        query.append("      ) as shiftTypeDesc,                         ");
        
        query.append("       y.wkctr_id	                             					wkCtrId,		");
        query.append("		 (SELECT description														");
        query.append("		  FROM TAWKCTR																");
        query.append("		  WHERE comp_no = y.comp_no													");
        query.append("		  AND wkctr_id = y.wkctr_id) 			 					wkCtrDesc,		");
        
        query.append("		y.plant			plant,	 					");
        
        query.append("       SFAPLANTTODESC(y.comp_no,y.plant) plantDesc,		    							");
        
        query.append("       x.eqctg_type  	                        eqCtgTypeId,                          ");
        query.append("       SFACODE_TO_DESC(x.eqctg_type, 'EQCTG_TYPE', 'SYS', x.comp_no,'"+lang+"') eqCtgTypeDesc,   ");
        
        query.append("       x.filter_dept_id                               filterDeptId,	");
        query.append("       SFAIDTODESC(x.filter_dept_id, '', 'DEPT', x.comp_no)      filterDeptDesc,  ");
        

        query.append("		x.eqloc_id			eqLocId,				");
        query.append("     (select aa.full_desc from TAEQLOC aa      	");
        query.append("        where aa.eqloc_id = x.eqloc_id      		");
        query.append("          and aa.comp_no = x.comp_no 				");
        query.append("      ) as eqLocDesc								");
        query.append("      ,x.menu_display menuDisplay                  ");
        query.append("      ,SFACODE_TO_DESC(x.menu_display, 'MENU_DISPLAY', 'SYS', x.comp_no,'"+lang+"') menuDisplayDesc   ");
        query.append("      ,x.filter_wcode_id          AS wcodeId      ");
        query.append("      ,(SELECT                                    ");
        query.append("              bb.wname                            ");
        query.append("        FROM  TAWAREHOUSE bb                      ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   bb.comp_no = x.comp_no              ");
        query.append("        AND   bb.wcode_id = x.filter_wcode_id     ");
        query.append("      )                           AS wcodeDesc    ");
        query.append("FROM   TAUSER x									");
        query.append("     ,taemp y ");
        query.append("WHERE  x.user_id = '"+loginId+"'					");
        query.append("  AND  x.comp_no = '"+compNo+"'					");
        query.append("    and x.comp_no = y.comp_no ");
        query.append("    and x.emp_id = y.emp_id ");

    
        MaMyInfoCommonDTO maMyInfoCommonDTO1 = 
        		(MaMyInfoCommonDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMyInfoCommonDTO()));
        
        return maMyInfoCommonDTO1;
    }
	
	/**
     * detail update
     * @author kim21017
     * @version $Id: MaMyInfoDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBtnMngDetailDTO
     * @return
     */
    public int updateDetail(MaMyInfoCommonDTO maMyInfoCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAUSER SET		");
    	query.append("	m_phone		= ?,	");
    	query.append("  menu_display = ?,   ");
    	query.append("	e_mail		= ?,	");
    	query.append("	init_menu_id= ?,	");
    	query.append("	secur_grade= ?,		");
    	query.append("	shift_type= ?,		");
    	query.append("  alarm_view_yn= ?,   ");
    	query.append("	scrn_font_size= ?,	");
    	query.append("	eqctg_type		= ?,	");
    	query.append("	filter_dept_id	= ?,	");
    	query.append("	eqloc_id= ?,		");
    	query.append("	filter_wcode_id= ?	");
    	query.append("WHERE user_id = ?		");
    	query.append("  AND comp_no = ?		");
    	
    	Object[] objects = new Object[] {
    			maMyInfoCommonDTO.getPhone(),
    			maMyInfoCommonDTO.getMenuDisplay(),
    			maMyInfoCommonDTO.getEmail(),
    			maMyInfoCommonDTO.getMenuId(),
    			maMyInfoCommonDTO.getSecurGradeId(),
    			maMyInfoCommonDTO.getShiftTypeId(),
    			maMyInfoCommonDTO.getAlarmViewYn(),
    			maMyInfoCommonDTO.getScrnFontSizeId(),
    			maMyInfoCommonDTO.getEqCtgTypeId(),
    			maMyInfoCommonDTO.getFilterDeptId(),
    			maMyInfoCommonDTO.getEqLocId(),
    			maMyInfoCommonDTO.getWcodeId(),
    			maMyInfoCommonDTO.getUserId(),
    			maMyInfoCommonDTO.getCompNo()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QueryBuffer();
    	query.append("update taemp set                                 ");
    	query.append("        plant = ?,                               ");
    	query.append("        wkctr_id = ?                             ");
    	query.append("where comp_no =  ?                               ");
    	query.append("    and emp_id = ( select emp_id                 ");
    	query.append("                           from tauser           ");
    	query.append("                           where comp_no = ?     ");
    	query.append("                           and user_id = ?       ");
    	query.append("                         )                       ");

    	
    	objects = new Object[] {
    			maMyInfoCommonDTO.getPlant(),
    			maMyInfoCommonDTO.getWkCtrId(),
    			maMyInfoCommonDTO.getCompNo(),
    			maMyInfoCommonDTO.getCompNo(),
    			maMyInfoCommonDTO.getUserId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}