package enhance.ottogi.mawo.woresult.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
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
public class MaWoResultFailDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoResultFailDetailDAO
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
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT																				");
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
        query.append("  AND ROWNUM = 1																		");
    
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
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAWOFAIL a																							");
    	query.append("USING(	SELECT 	? eqAsmbId,																					");
    	query.append("					? moCd,																						");
    	query.append("					? moDesc,																					");
    	query.append("					? caCd,																						");
    	query.append("					? caDesc,																					");
    	query.append("					? reCd,																						");
    	query.append("					? reDesc,																					");
    	query.append("					? eqDnStartDate,																			");
    	query.append("					? eqDnStartTime,																			");
    	query.append("					? eqDnEndDate,																				");
    	query.append("					? eqDnEndTime,																				");
    	query.append("					? eqDnWorkTime,																				");
    	query.append("					? lnDnStartDate,																			");
    	query.append("					? lnDnStartTime,																			");
    	query.append("					? lnDnEndDate,																				");
    	query.append("					? lnDnEndTime,																				");
    	query.append("					? lnDnWorkTime,																				");
    	query.append("					? remark,																					");
    	query.append("					? wkOrId,																					");
    	query.append("					? compNo																					");
    	query.append("			FROM DUAL) b																						");
    	query.append("ON(	a.comp_no = b.compNo																					");
    	query.append("	AND a.wkor_id = b.wkOrId	)																				");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.eqasmb_id = b.eqAsmbId,																		");
    	query.append("				a.mo_cd = b.moCd,																				");
    	query.append("				a.mo_desc = b.moDesc,																			");
    	query.append("				a.ca_cd = b.caCd,																				");
    	query.append("				a.ca_desc = b.caDesc,																			");
    	query.append("				a.re_cd = b.reCd,																				");
    	query.append("				a.re_desc = reDesc,																				");
    	query.append("				a.eqdn_start_date = b.eqDnStartDate,															");
    	query.append("				a.eqdn_start_time = b.eqDnStartTime,															");
    	query.append("				a.eqdn_end_date = b.eqDnEndDate,																");
    	query.append("				a.eqdn_end_time = b.eqDnEndTime,																");
    	query.append("				a.eqdn_work_time = b.eqDnWorkTime,																");
    	query.append("				a.lndn_start_date = b.lnDnStartDate,															");
    	query.append("				a.lndn_start_time = b.lnDnStartTime,															");
    	query.append("				a.lndn_end_date = b.lnDnEndDate,																");
    	query.append("				a.lndn_end_time = b.lnDnEndTime,																");
    	query.append("				a.lndn_work_time = b.lnDnWorkTime,																");
    	query.append("				a.remark	= b.remark																			");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (a.comp_no,			a.wofail_id,		a.wkor_id,			a.eqasmb_id, 		a.ca_cd,			");
    	query.append("			a.ca_desc, 			a.re_cd,			a.re_desc,			a.eqdn_start_date,	a.eqdn_start_time,	");
    	query.append("			a.eqdn_end_date,	a.eqdn_end_time,	a.eqdn_work_time,	a.lndn_start_date,	a.lndn_start_time,	");
    	query.append("			a.lndn_end_date,	a.lndn_end_time,	a.lndn_work_time,	a.remark,								");
    	query.append("			a.mo_cd,	        a.mo_desc                                       							)	");
    	query.append("	VALUES (b.compNo,			SQAWOFAIL_ID.nextval,b.wkOrId,			b.eqAsmbId,			b.caCd,				");
    	query.append("			b.caDesc,			b.reCd,				b.reDesc,			b.eqDnStartDate,	b.eqDnStartTime,	");
    	query.append("			b.eqDnEndDate,		b.eqDnEndTime,		b.eqDnWorkTime,		b.lnDnStartDate,	b.lnDnStartTime,	");
    	query.append("			b.lnDnEndDate,		b.lnDnEndTime,		b.lnDnWorkTime,		b.remark,								");
    	query.append("			b.moCd,				b.moDesc                                                                   )	");
    	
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
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
}