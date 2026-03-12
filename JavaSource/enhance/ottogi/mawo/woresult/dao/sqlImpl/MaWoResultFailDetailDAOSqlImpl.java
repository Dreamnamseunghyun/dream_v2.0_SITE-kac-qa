package enhance.ottogi.mawo.woresult.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import enhance.ottogi.mawo.woresult.dao.MaWoResultFailDetailDAO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과-고장내역 상세 dao
 * @author  kim21017
 * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultFailDetailDAOTarget"
 * @spring.txbn id="maWoResultFailDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultFailDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoResultFailDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param compNo
     * @return
     */
    public MaWoResultFailDetailDTO findDetail(String wkOrId, String compNo, String lang)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT TOP 1																			");
        query.append("		x.eqasmb_id														eqAsmbId,		");
        query.append("		(SELECT description																");
        query.append("		   FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no														");
        query.append("			AND eqasmb_id = x.eqasmb_id) 								eqAsmbDesc,		");
        query.append("		x.ca_cd															caCd,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.ca_cd) 								caCdDesc,		");
        query.append("		x.ca_desc														caDesc,			");
        query.append("		x.re_cd															reCd,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.re_cd) 								reCdDesc,		");
        query.append("		x.re_desc														reDesc,			");
        query.append("		x.eqdn_start_date												eqDnStartDate,	");
        query.append("		x.eqdn_start_time												eqDnStartTime,	");
        query.append("		x.eqdn_end_date													eqDnEndDate,	");
        query.append("		x.eqdn_end_time													eqDnEndTime,	");
        query.append("		x.eqdn_work_time												eqDnWorkTime,	");
        query.append("		x.lndn_start_date												lnDnStartDate,	");
        query.append("		x.lndn_start_time												lnDnStartTime,	");
        query.append("		x.lndn_end_date													lnDnEndDate,	");
        query.append("		x.lndn_end_time													lnDnEndTime,	");
        query.append("		x.lndn_work_time												lnDnWorkTime,	");
        query.append("		x.remark														remark,			");
        query.append("		(SELECT equip_id																");
        query.append("		   FROM TAWORKORDER																");
        query.append("		  WHERE comp_no = x.comp_no														");
        query.append("			AND wkor_id = x.wkor_id) 									equipId			");
        query.append("FROM   TAWOFAIL x																		");
        query.append("WHERE  x.wkor_id  = "+wkOrId+" 														");
        query.append("  AND  x.comp_no  = '"+compNo+"' 														");
    
        MaWoResultFailDetailDTO maWoResultFailDetailDTO = 
        		(MaWoResultFailDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoResultFailDetailDTO()));
        
        return maWoResultFailDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateDetail(MaWoResultFailDetailDTO maWoResultFailDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DECLARE @t1 TABLE( 																							");
    	query.append("	eqAsmbId NVARCHAR(1000),                                                                                    ");
    	query.append("	moCd NVARCHAR(1000),                                                                                        ");
    	query.append("	moDesc NVARCHAR(1000),                                                                                     	");
    	query.append("	caCd NVARCHAR(1000),                                                                                        ");
    	query.append("	caDesc NVARCHAR(1000),                                                                                     	");
    	query.append("	reCd NVARCHAR(1000),                                                                                        ");
    	query.append("	reDesc NVARCHAR(1000),                                                                                     	");
    	query.append("	eqDnStartDate NVARCHAR(1000),                                                                             	");
    	query.append("	eqDnStartTime NVARCHAR(1000),                                                                             	");
    	query.append("	eqDnEndDate NVARCHAR(1000),                                                                                 ");
    	query.append("	eqDnEndTime NVARCHAR(1000),                                                                                 ");
    	query.append("	eqDnWorkTime NVARCHAR(1000),                                                                                ");
    	query.append("	lnDnStartDate NVARCHAR(1000),                                                                             	");
    	query.append("	lnDnStartTime NVARCHAR(1000),                                                                             	");
    	query.append("	lnDnEndDate NVARCHAR(1000),                                                                                 ");
    	query.append("	lnDnEndTime NVARCHAR(1000),                                                                                 ");
    	query.append("	lnDnWorkTime NVARCHAR(1000),                                                                                ");
    	query.append("	remark NVARCHAR(1000),                                                                                     	");
    	query.append("	wkOrId NVARCHAR(1000),                                                                                     	");
    	query.append("	compNo NVARCHAR(1000)  																						");
    	query.append(") 																											");
    	query.append(" 																												");
    	query.append("INSERT INTO @t1 VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) 												");
    	query.append(" 																												");
    	query.append("IF EXISTS( 																									");
    	query.append("	SELECT 1 																									");
    	query.append("	  FROM TAWOFAIL a JOIN @t1 b 																				");
    	query.append("		ON a.comp_no = b.compNo                                                                                 ");
    	query.append("	   AND a.wkor_id = b.wkOrId 																				");
    	query.append(")                                                                                         					");
    	query.append("    BEGIN 																									");
    	query.append("        UPDATE TAWOFAIL SET      																				");
    	query.append("                eqasmb_id = b.eqAsmbId,                                                                       ");
    	query.append("                mo_cd = b.moCd,                                                                               ");
    	query.append("                mo_desc = b.moDesc,                                                                           ");
    	query.append("                ca_cd = b.caCd,                                                                               ");
    	query.append("                ca_desc = b.caDesc,                                                                           ");
    	query.append("                re_cd = b.reCd,                                                                               ");
    	query.append("                re_desc = reDesc,                                                                             ");
    	query.append("                eqdn_start_date = b.eqDnStartDate,                                                            ");
    	query.append("                eqdn_start_time = b.eqDnStartTime,                                                            ");
    	query.append("                eqdn_end_date = b.eqDnEndDate,                                                                ");
    	query.append("                eqdn_end_time = b.eqDnEndTime,                                                                ");
    	query.append("                eqdn_work_time = b.eqDnWorkTime,                                                              ");
    	query.append("                lndn_start_date = b.lnDnStartDate,                                                            ");
    	query.append("                lndn_start_time = b.lnDnStartTime,                                                            ");
    	query.append("                lndn_end_date = b.lnDnEndDate,                                                                ");
    	query.append("                lndn_end_time = b.lnDnEndTime,                                                                ");
    	query.append("                lndn_work_time = b.lnDnWorkTime,                                                              ");
    	query.append("                remark    = b.remark 																			");
    	query.append("        FROM  TAWOFAIL a join @t1 b 																			");
    	query.append("          ON  a.comp_no = b.compNo                                                                            ");
    	query.append("         AND  a.wkor_id = b.wkOrId  																			");
    	query.append("    END 																										");
    	query.append("ELSE 																											");
    	query.append("    BEGIN 																									");
    	query.append("        INSERT INTO TAWOFAIL            																		");
    	query.append("        	(comp_no,          wofail_id,        wkor_id,           eqasmb_id,         ca_cd,             		");
    	query.append("           ca_desc,          re_cd,            re_desc,           eqdn_start_date,   eqdn_start_time,     	");
    	query.append("           eqdn_end_date,    eqdn_end_time,    eqdn_work_time,    lndn_start_date,   lndn_start_time,     	");
    	query.append("           lndn_end_date,    lndn_end_time,    lndn_work_time,    remark,                                 	");
    	query.append("           mo_cd,            mo_desc                                                                   )     	");
    	query.append("        SELECT b.compNo,     NEXT VALUE FOR SQAWOFAIL_ID, b.wkOrId,     b.eqAsmbId,         b.caCd,			");
    	query.append("            b.caDesc,        b.reCd,               b.reDesc,            b.eqDnStartDate,    b.eqDnStartTime,	");
    	query.append("            b.eqDnEndDate,   b.eqDnEndTime,        b.eqDnWorkTime,      b.lnDnStartDate,    b.lnDnStartTime,	");
    	query.append("            b.lnDnEndDate,   b.lnDnEndTime,        b.lnDnWorkTime,      b.remark,                             ");
    	query.append("            b.moCd,          b.moDesc       																	");
    	query.append("        FROM @t1 b   																							");
    	query.append("    END 																										");

    	Object[] objects = new Object[] {
    			maWoResultFailDetailDTO.getEqAsmbId(),
    			maWoResultFailDetailDTO.getMoCd(),
    			maWoResultFailDetailDTO.getMoDesc(),
    			maWoResultFailDetailDTO.getCaCd(),
    			maWoResultFailDetailDTO.getCaDesc(),
    			maWoResultFailDetailDTO.getReCd(),
    			maWoResultFailDetailDTO.getReDesc(),
    			maWoResultFailDetailDTO.getEqDnStartDate(),
    			maWoResultFailDetailDTO.getEqDnStartTime(),
    			maWoResultFailDetailDTO.getEqDnEndDate(),
    			maWoResultFailDetailDTO.getEqDnEndTime(),
    			maWoResultFailDetailDTO.getEqDnWorkTime(),
    			maWoResultFailDetailDTO.getLnDnStartDate(),
    			maWoResultFailDetailDTO.getLnDnStartTime(),
    			maWoResultFailDetailDTO.getLnDnEndDate(),
    			maWoResultFailDetailDTO.getLnDnEndTime(),
    			maWoResultFailDetailDTO.getLnDnWorkTime(),
    			maWoResultFailDetailDTO.getRemark(),
    			maWoResultMstrCommonDTO.getWkOrId(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
}