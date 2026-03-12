package enhance.ottogi.makpi.maptbg.dao.oraImpl;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaPtBgListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtBgListDAO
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
        QueryBuffer query = new QueryBuffer();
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
        query.append("        rownum ID,                                                        ");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+user.getLangId()+"'			");
        query.append("            and y.key_type = aa.key_type					");
        query.append("            and y.key_no = aa.key_no), y.description)		");
        query.append("       ACCOUNTDESC,										");
        query.append("        k.deptId || y.cdsysd_no deptId,                                   ");
        query.append("        SFAIDTODESC(k.deptId, '', 'DEPT','"+compNo+"') DEPTDESC,        	");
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
            query.append("          AND  SUBSTR(b.upd_date,0,6) =  '"+year+month+"') \"0"+year+month+"\",	");
            query.append("       (SELECT SUM(b.act_amt) 										");
            query.append("        FROM   TABGTPLAN a, TABGTDEPTPLAN b 							");
            query.append("        WHERE  a.bgt_plan_id = b.bgt_plan_id 							");
            query.append("          AND  a.accnt_no =  y.cdsysd_no								");
            query.append("          AND  b.dept_id =K.deptId 									");
            query.append("          AND  SUBSTR(b.upd_date,0,6) =  '"+year+month+"') \"1"+year+month+"\",	");
            query.append("       (SELECT SUM(b.gl_amt) 											");
            query.append("        FROM   TABGTPLAN a, TABGTDEPTPLAN b 							");
            query.append("        WHERE  a.bgt_plan_id = b.bgt_plan_id 							");
            query.append("          AND  a.accnt_no =  y.cdsysd_no								");
            query.append("          AND  b.dept_id =K.deptId 									");
            query.append("          AND  SUBSTR(b.upd_date,0,6) =  '"+year+month+"') \"2"+year+month+"\",	");

            startCalendar.add(Calendar.MONTH, 1);
        }
        query.append("       k.lvl,								");
        query.append("       k.minLvl,           				");
        query.append("		 k.pdeptId || y.cdsysd_no pdeptId   ");
        query.append("FROM   TACDSYSM x ,TACDSYSD y , (SELECT 	");
        query.append("                                        LEVEL lvl                                        		");
        query.append("                                        ,MIN(LEVEL) OVER( ORDER BY z.ord_no) AS minLvl    	");
        query.append("                                        ,z.dept_id AS deptId                            		");
        query.append("                                        ,z.p_dept_id AS pdeptId                            	");
        query.append("                                        ,z.description AS deptDesc            			    ");
        query.append("                                 FROM   TADEPT z 												");
        query.append("                                 WHERE  1 = 1 												");
        query.getCodeLikeQuery("z.dept_id", "z.description", maPtBgListDTO.getDeptId(), maPtBgListDTO.getDeptDesc());
        query.append("                                 START WITH z.p_dept_id = 0                                 	");
        query.append("                                 CONNECT BY PRIOR z.dept_id = z.p_dept_id ) K                 ");
        query.append("WHERE  x.cdsysm_id = y.cdsysm_id																");
        query.append("AND x.list_type = 'ACCNT_NO'																	");
        query.getCodeLikeQuery("y.cdsysd_no", "y.description", maPtBgListDTO.getAccountNo(), maPtBgListDTO.getAccountDesc());
        query.append("ORDER BY 2, 3	");

        
//        query.append("SELECT                                                                    ");
//        query.append("         DISTINCT                                                         ");
//        query.append("         '' SEQNO,                                                        ");
//        query.append("         SFACODE_TO_DESC( x.accnt_no,'ACCNT_NO','SYS','','"+user.getLangId()+"') ACCOUNTDESC,      ");
//        query.append("         y.dept_id,                                                       ");
//        query.append("         SFAIDTODESC(y.dept_id, '', 'DEPT','"+compNo+"') DEPTDESC,        ");
//        for(int i = 0; diffMonth >= i ; i++)
//        {
//            String year =startCalendar.get(Calendar.YEAR)+"";
//            int mon = startCalendar.get(Calendar.MONTH);
//            String month = mon <10?"0"+mon:mon+"";
//            
//            query.append("     DECODE( SUBSTR(y.upd_date,0,6) , '"+year+month+"',SUM(y.plan_amt) OVER (PARTITION BY x.accnt_no, Y.DEPT_ID),'') \"0"+year+month+"\", ");
//            query.append("     DECODE( SUBSTR(y.upd_date,0,6) , '"+year+month+"',SUM(y.act_amt) OVER (PARTITION BY x.accnt_no, Y.DEPT_ID),'') \"1"+year+month+"\", ");
//            query.append("     DECODE( SUBSTR(y.upd_date,0,6) , '"+year+month+"',SUM(y.gl_amt) OVER (PARTITION BY x.accnt_no, Y.DEPT_ID),'') \"2"+year+month+"\", ");
//            startCalendar.add(Calendar.MONTH, 1);
//        }
//        query.append("        '' blank                              ");
//        query.append("FROM    TABGTPLAN x, TABGTDEPTPLAN y          ");
//        query.append("WHERE   x.bgt_plan_id = y.bgt_plan_id         ");
//        query.append(this.getWhere(maPtBgListDTO,user));
//        query.append("ORDER BY 2, 3 ");

        
        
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
        QueryBuffer query = new QueryBuffer();
        query.getCodeLikeQuery("x.accnt_no", "SFACODE_TO_DESC( x.accnt_no,'ACCNT_NO','SYS','','"+user.getLangId()+"')", maPtBgListDTO.getAccountNo(), maPtBgListDTO.getAccountDesc());
        query.getCodeLikeQuery("y.dept_id", "SFAIDTODESC(y.dept_id, '', 'DEPT','"+maPtBgListDTO.getCompNo()+"')", maPtBgListDTO.getDeptId(), maPtBgListDTO.getDeptDesc());
        
        return query.toString();
    }
    
}