package enhance.ottogi.makpi.maptbg.dao.sqlImpl;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.ottogi.makpi.maptbg.dao.MaPtBgListDAO;
import enhance.ottogi.makpi.maptbg.dto.MaPtBgListDTO;

/**
 * DAO
 * @author  kim21017
 * @version $Id: MaPtBgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtBgListDAOTarget"
 * @spring.txbn id="maPtBgListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtBgListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtBgListDAO
{
    /**
     *  find grid
     * @author  kim21017
     * @version $Id: MaPtBgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBgListDTO
     * @return List
     */
    public List findBmList(MaPtBgListDTO maPtBgListDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyymmFrom = maPtBgListDTO.getYyyymmFrom();
        String yyyymmTo = maPtBgListDTO.getYyyymmTo();
        String compNo   = maPtBgListDTO.getCompNo();
        
        int yearFrom    = Integer.parseInt(yyyymmFrom.substring(0, 4));
        int monthFrom   = Integer.parseInt(yyyymmFrom.substring(4, 6));
        int yearTo      = Integer.parseInt(yyyymmTo.substring(0, 4));
        int monthTo     = Integer.parseInt(yyyymmTo.substring(4, 6));
 
        Calendar startCalendar = new GregorianCalendar();
        startCalendar.set(yearFrom, monthFrom, 01);
        Calendar endCalendar = new GregorianCalendar();
        endCalendar.set(yearTo, monthTo, 01);

        int diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
        int diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);
        
        query.append("SELECT                                       								");
        query.append("        '' SEQNO,                                                        	");
        query.append("        ROW_NUMBER() OVER (ORDER BY 2,3) ID,                              ");
        query.append("       ISNULL((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+user.getLangId()+"'			");
        query.append("            and y.key_type = aa.key_type					");
        query.append("            and y.key_no = aa.key_no), y.description)		");
        query.append("       ACCOUNTDESC,										");
        query.append("        k.deptId + y.cdsysd_no deptId,                                   ");
        query.append("        dbo.SFAIDTODESC(k.deptId, '', 'DEPT','"+compNo+"') DEPTDESC,        	");
//        query.append("       y.cdsysd_no,	");
        for(int i = 0; diffMonth >= i ; i++)
        {
            String year =startCalendar.get(Calendar.YEAR)+"";
            int mon = startCalendar.get(Calendar.MONTH);
            String month = mon <10?"0"+mon:mon+"";
            
            query.append("       (SELECT SUM(b.plan_amt) 										");
            query.append("        FROM   TABGTPLAN a, TABGTDEPTPLAN b 							");
            query.append("        WHERE  a.bgt_plan_id = b.bgt_plan_id 							");
            query.append("          AND  a.accnt_no =  y.cdsysd_no								");
            query.append("          AND  b.dept_id =K.deptId 									");
            query.append("          AND  SUBSTRING(b.upd_date,1,6) =  '"+year+month+"') \"0"+year+month+"\",	");
            query.append("       (SELECT SUM(b.act_amt) 										");
            query.append("        FROM   TABGTPLAN a, TABGTDEPTPLAN b 							");
            query.append("        WHERE  a.bgt_plan_id = b.bgt_plan_id 							");
            query.append("          AND  a.accnt_no =  y.cdsysd_no								");
            query.append("          AND  b.dept_id =K.deptId 									");
            query.append("          AND  SUBSTRING(b.upd_date,1,6) =  '"+year+month+"') \"1"+year+month+"\",	");
            query.append("       (SELECT SUM(b.gl_amt) 											");
            query.append("        FROM   TABGTPLAN a, TABGTDEPTPLAN b 							");
            query.append("        WHERE  a.bgt_plan_id = b.bgt_plan_id 							");
            query.append("          AND  a.accnt_no =  y.cdsysd_no								");
            query.append("          AND  b.dept_id =K.deptId 									");
            query.append("          AND  SUBSTRING(b.upd_date,1,6) =  '"+year+month+"') \"2"+year+month+"\",	");

            startCalendar.add(Calendar.MONTH, 1);
        }
        query.append("       k.lvl,								");
        query.append("       k.minLvl,           				");
        query.append("		 k.pdeptId + y.cdsysd_no pdeptId   ");
        query.append("FROM   TACDSYSM x ,TACDSYSD y , (SELECT 	");
        query.append("                                        d.lvl lvl                                        		");
        query.append("                                        ,MIN(d.lvl) OVER( ORDER BY z.ord_no) AS minLvl    	");
        query.append("                                        ,z.dept_id AS deptId                            		");
        query.append("                                        ,z.p_dept_id AS pdeptId                            	");
        query.append("                                        ,z.description AS deptDesc            			    ");
        query.append("                                 FROM   TADEPT z 												");
        query.append("                                 		 ,(SELECT * FROM dbo.SFADEPT_ALL('"+compNo+"','0')) d	");
        query.append("                                 WHERE  z.dept_id = d.dept_id									");
        query.getCodeLikeQuery("z.dept_id", "z.description", maPtBgListDTO.getDeptId(), maPtBgListDTO.getDeptDesc());
        query.append("                                ) k                	 										");
        query.append("WHERE  x.cdsysm_id = y.cdsysm_id																");
        query.append("AND x.list_type = 'ACCNT_NO'																	");
        query.getCodeLikeQuery("y.cdsysd_no", "y.description", maPtBgListDTO.getAccountNo(), maPtBgListDTO.getAccountDesc());
        query.append("ORDER BY 2, 3	");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPtBgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBgListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtBgListDTO maPtBgListDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getCodeLikeQuery("x.accnt_no", "dbo.SFACODE_TO_DESC( x.accnt_no,'ACCNT_NO','SYS','','"+user.getLangId()+"')", maPtBgListDTO.getAccountNo(), maPtBgListDTO.getAccountDesc());
        query.getCodeLikeQuery("y.dept_id", "dbo.SFAIDTODESC(y.dept_id, '', 'DEPT','"+maPtBgListDTO.getCompNo()+"')", maPtBgListDTO.getDeptId(), maPtBgListDTO.getDeptDesc());
        
        return query.toString();
    }
    
}