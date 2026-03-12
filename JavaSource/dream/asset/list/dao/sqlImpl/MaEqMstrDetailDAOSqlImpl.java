package dream.asset.list.dao.sqlImpl;

import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.MaEqMstrDetailDAO;
import dream.asset.list.dto.MaEqBuildMstrDetailDTO;
import dream.asset.list.dto.MaEqDeviceMstrDetailDTO;
import dream.asset.list.dto.MaEqMoldMstrDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.dto.MaEqNaviMstrDetailDTO;
import dream.asset.list.dto.MaEqToolMstrDetailDTO;

/**
 * 설비마스터 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaEqMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maEqMstrDetailDAOTarget"
 * @spring.txbn id="maEqMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param compNo
     * @return
     */
    public MaEqMstrDetailDTO findDetail(String equipId, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT															");
        query.append("		x.equip_id									equipId		");
        query.append("		,x.item_no									itemNo			");
        query.append("		,x.description								equipDesc		");
        query.append("		,x.eqloc_id									eqLocId		");
        query.append("		,(SELECT full_desc											");
        query.append("		   FROM TAEQLOC												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqloc_id = x.eqloc_id)				eqLocDesc		");
        query.append("		,x.eqctg_id									eqCtgId		");
        query.append("		,(SELECT full_desc											");
        query.append("		   FROM TAEQCTG												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqctg_id = x.eqctg_id)				eqCtgDesc		");
        query.append("		,x.maker										maker			");
        query.append("		,x.model_no									modelNo		");
        query.append("	    ,x.eq_status								eqStatusId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') eqStatusDesc");
        query.append("		,x.eqctg_type								eqCtgTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"') eqCtgTypeDesc");
        query.append("		,x.plf_type									plfTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')	plfTypeDesc");
        query.append("		,x.setup_date								setupDate		");
        query.append("		,x.capacity									capacity		");
        query.append("		,x.util_capa								utilCapa		");
        query.append("		,x.buy_amt									buyAmt			");
        query.append("		,x.is_law_eq								isLawEq		");
        query.append("		,x.dept_id									deptId			");
        query.append("		,(SELECT description											");
        query.append("		   FROM TADEPT												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND dept_id = x.dept_id)				deptDesc		");
        query.append("		,x.main_mng_id								mainMngId		");
        query.append("		,(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.main_mng_id)				mainMngName	");
        query.append("		,x.sub_mng_id								subMngId		");
        query.append("		,(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.sub_mng_id)				subMngName		");
        query.append("		 ,x.remark									remark			");
        query.append("		 ,x.ord_no									ordNo			");
        query.append("		 ,x.old_eq_no								oldEqNo		");
        query.append("		 ,x.serial_no								serialNo		");
        query.append("		 ,x.as_vendor								asVendor		");
        query.append("		 ,x.as_name									asName			");
        query.append("		 ,x.as_phone									asPhone		");
        query.append("		 ,x.eq_grade									eqGradeId		");
        query.append("		,x.excel_no									excelNo		");
        query.append("		,dbo.SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"')	eqGradeDesc ");
        query.append("		,x.p_equip_id							    parentEquipId	");
        query.append("		,y.item_no								    parentItemNo	    ");
        query.append("		,y.description								parentEquipDesc 	");
        query.append("		,x.is_last_version							isLastVersion 		");
        query.append("		,x.revisionhist_id							revisionHistId		");
        query.append("		,x.revision_status							revisionStatusId	");
        query.append("FROM   TAEQUIPMENT x left outer join TAEQUIPMENT y on x.comp_no = y.comp_no and x.p_equip_id = y.equip_id  ");
        query.append("WHERE  x.equip_id = ?													");
        query.append("  AND  x.comp_no  = ?													");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        MaEqMstrDetailDTO maEqMstrDetailDTO = 
        		(MaEqMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqMstrDetailDTO()));
        
        return maEqMstrDetailDTO;
    }
    
    public MaEqMoldMstrDetailDTO findMoldDetail(String equipId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT															");
        query.append("		x.equip_id									equipId,		");
        query.append("		x.eqmold_atype								eqMoldAtype,	");
        query.append("		dbo.SFACODE_TO_DESC(x.eqmold_atype,'EQMOLD_ATYPE','SYS','','"+user.getLangId()+"')	eqMoldAtypeDesc,");
        query.append("		x.eqmold_btype								eqMoldBtype,	");
        query.append("		dbo.SFACODE_TO_DESC(x.eqmold_btype,'EQMOLD_BTYPE','SYS','','"+user.getLangId()+"')	eqMoldBtypeDesc");
        query.append("FROM   TAEQMOLD x													");
        query.append("WHERE  x.equip_id = ?												");
        query.append("  AND  x.comp_no  = ?												");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
    	MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO = 
        		(MaEqMoldMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqMoldMstrDetailDTO()));
        
        return maEqMoldMstrDetailDTO;
    }
    
	public MaEqToolMstrDetailDTO findToolDetail(String equipId, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		query.append("SELECT															");
        query.append("		x.equip_id									equipId		    ");
        query.append("		,x.measure_unit								measureUnit	    ");
        query.append("		,x.guage_type								guaTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.guage_type,'GUAGE_TYPE','USR','"+user.getCompNo()+"','"+user.getLangId()+"')	guaTypeDesc	");
        query.append("		,x.is_standard_eq							isStandardEq	");
        query.append("		,x.base_equip_id								baseEquipId	");
        query.append("		,(SELECT a.description										");
        query.append("		   FROM TAEQUIPMENT a										");
        query.append("		  WHERE a.comp_no = x.comp_no								");
        query.append("			AND	a.equip_id = x.base_equip_id) 		baseEquipDesc	");
        query.append("		,x.min_unit_value							minUnitVal		");
        query.append("		,x.min_value								minVal			");
        query.append("		,x.max_value								maxVal			");
        query.append("		,x.measure_tool								measureTool	    ");
        query.append("		,x.measure_categ							measureCateg	");
        query.append("		,x.pmc_type								    pmcTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.pmc_type,'PMC_TYPE','SYS','','"+user.getLangId()+"')	pmcTypeDesc	");
        query.append("		,x.pmcalibstdtp_id							pmCalibStdTpId	");
        query.append("		,(SELECT a.measure_range									");
        query.append("		   FROM TAPMCALIBSTDTP a									");
        query.append("		  WHERE a.comp_no = x.comp_no								");
        query.append("			AND	a.pmcalibstdtp_id = x.pmcalibstdtp_id) pmCalibStdTpRange	");
        query.append("FROM   TAEQTOOL x                                                  ");
        query.append("WHERE  x.equip_id = ?												");
        query.append("  AND  x.comp_no  = ?												");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
        MaEqToolMstrDetailDTO maEqToolMstrDetailDTO = 
        		(MaEqToolMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqToolMstrDetailDTO()));
        
        return maEqToolMstrDetailDTO;
	}

	public MaEqBuildMstrDetailDTO findBuildDetail(String equipId, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT													");
        query.append("		x.equip_id							equipId,		");
        query.append("		x.addr								eqBuildAddr,		");
        query.append("		x.area								eqBuildArea,		");
        query.append("		x.struct							eqBuildStruct,	");
        query.append("		x.floor								eqBuildFloor,	");
        query.append("		x.section							eqBuildSection	");
        query.append("FROM   TAEQBUILDING x										");
        query.append("WHERE  x.equip_id = ?										");
        query.append("  AND  x.comp_no  = ?										");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
        MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO = 
        		(MaEqBuildMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqBuildMstrDetailDTO()));
        
        return maEqBuildMstrDetailDTO;
	}
	
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertDetail(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQUIPMENT						");
    	query.append("	(comp_no,		equip_id,		item_no,	");
    	query.append("	 description,	eqloc_id,		eqctg_id,	");
    	query.append("	 eq_status,		dept_id,		main_mng_id,");
    	query.append("	 sub_mng_id,	setup_date,		buy_amt,	");
    	query.append("	 plf_type,		maker,			model_no,	");
    	query.append("	 capacity,		util_capa,		is_law_eq,	");
    	query.append("	 ord_no,		remark,			old_eq_no,	");
    	query.append("	 serial_no,		as_vendor,		as_name,	");
    	query.append("	 as_phone,		eq_grade,       plant,		");
    	query.append("	 eqctg_type,    p_equip_id		            ");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,             ?							");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getItemNo(),
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getSetupDate(),
    			maEqMstrDetailDTO.getBuyAmt(),
    			maEqMstrDetailDTO.getPlfTypeId(),
    			maEqMstrDetailDTO.getMaker(),
    			maEqMstrDetailDTO.getModelNo(),
    			maEqMstrDetailDTO.getCapacity(),
    			maEqMstrDetailDTO.getUtilCapa(),
    			maEqMstrDetailDTO.getIsLawEq(),
    			maEqMstrDetailDTO.getOrdNo(),
    			maEqMstrDetailDTO.getRemark(),
    			maEqMstrDetailDTO.getOldEqNo(),
    			maEqMstrDetailDTO.getSerialNo(),
    			maEqMstrDetailDTO.getAsVendor(),
    			maEqMstrDetailDTO.getAsName(),
    			maEqMstrDetailDTO.getAsPhone(),
    			maEqMstrDetailDTO.getEqGradeId(),
    			maEqMstrDetailDTO.getPlant(),
    			maEqMstrDetailDTO.getEqCtgTypeId(),
    			maEqMstrDetailDTO.getParentEquipId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public int mergeMoldDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAEQMOLD a																		");
    	query.append("USING(	SELECT 	? compNo,																");
    	query.append("					? equipId,																");
    	query.append("					? eqMoldAtype,															");
    	query.append("					? eqMoldBtype															");
    	query.append("		) b																					");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.eqmold_atype = b.eqMoldAtype,												");
    	query.append("				a.eqmold_btype = b.eqMoldBtype												");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (comp_no,		equip_id,		eqmold_atype,			eqmold_btype	)		");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.eqMoldAtype,			b.eqMoldBtype	);		");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMoldMstrDetailDTO.getEqMoldAtype(),
    			maEqMoldMstrDetailDTO.getEqMoldBtype()
    	};
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
	public int mergeToolDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqToolMstrDetailDTO maEqToolMstrDetailDTO, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("MERGE INTO TAEQTOOL a																		");
    	query.append("USING(	SELECT 	? compNo																");
    	query.append("					,? equipId																");
    	query.append("                    ,? guaTypeId                                                              ");
    	query.append("					,? measureUnit															");
    	query.append("					,? isStandardEq															");
    	query.append("					,? baseEquipId															");
    	query.append("					,? measureTool															");
    	query.append("					,? measureCateg															");
    	query.append("					,? minUnitVal															");
    	query.append("					,? minVal																");
    	query.append("					,? maxVal																");
    	query.append("					,? pmcTypeId															");
    	query.append("					,? pmCalibStdTpId														");
    	query.append("			FROM DUAL) b																	");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.guage_type = b.guaTypeId												");
        query.append("                ,a.measure_unit = b.measureUnit                                          ");
    	query.append("				,a.is_standard_eq = b.isStandardEq											");
    	query.append("				,a.base_equip_id = b.baseEquipId											");
    	query.append("				,a.measure_tool = b.measureTool												");
    	query.append("				,a.measure_categ = b.measureCateg											");
    	query.append("				,a.min_unit_value = b.minUnitVal											");
    	query.append("				,a.min_value = b.minVal														");
    	query.append("				,a.max_value = b.maxVal														");
    	query.append("				,a.pmc_type = b.pmcTypeId													");
    	query.append("				,a.pmcalibstdtp_id = b.pmCalibStdTpId													");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (a.comp_no,		a.equip_id,		    a.guage_type, 	    a.measure_unit,	a.is_standard_eq		");
	    query.append("			,a.base_equip_id ,a.measure_tool,	a.measure_categ,	    a.min_unit_value,	a.min_value			    ");
	    query.append("			,a.max_value      ,a.pmc_type,		a.pmcalibstdtp_id				");
    	query.append("	)VALUES (b.compNo,		b.equipId,		    b.guaTypeId,        	b.measureUnit,		b.isStandardEq			");
    	query.append("			,b.baseEquipId   ,b.measureTool,  	b.measureCateg,		b.minUnitVal,		b.minVal			        ");
    	query.append("			,b.maxVal          ,b.pmcTypeId,	b.pmCalibStdTpId				");
    	query.append("	)		");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,maEqMstrDetailDTO.getEquipId()
    			,maEqToolMstrDetailDTO.getGuaTypeId()
    			,maEqToolMstrDetailDTO.getMeasureUnit()
    			,maEqToolMstrDetailDTO.getIsStandardEq()
    			,maEqToolMstrDetailDTO.getBaseEquipId()
    			,maEqToolMstrDetailDTO.getMeasureTool()
    			,maEqToolMstrDetailDTO.getMeasureCateg()
    			,maEqToolMstrDetailDTO.getMinUnitVal()
    			,maEqToolMstrDetailDTO.getMinVal()
    			,maEqToolMstrDetailDTO.getMaxVal()
    			,maEqToolMstrDetailDTO.getPmcTypeId()
    			,maEqToolMstrDetailDTO.getPmCalibStdTpId()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}

	public int mergeBuildDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,	MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAEQBUILDING a													");
    	query.append("USING(	SELECT 	? compNo,												");
    	query.append("					? equipId,												");
    	query.append("					? eqBuildAddr,											");
    	query.append("					? eqBuildArea,											");
    	query.append("					? eqBuildStruct,											");
    	query.append("					? eqBuildFloor,											");
    	query.append("					? eqBuildSection											");
    	query.append("		) b																	");
    	query.append("ON(	a.comp_no = b.compNo												");
    	query.append("	AND a.equip_id = b.equipId	)											");
    	query.append("WHEN MATCHED THEN															");
    	query.append("	UPDATE SET 	a.addr = b.eqBuildAddr,										");
    	query.append("				a.area = b.eqBuildArea,										");
    	query.append("				a.struct = b.eqBuildStruct,									");
    	query.append("				a.floor = b.eqBuildFloor,									");
    	query.append("				a.section = b.eqBuildSection									");
    	query.append("WHEN NOT MATCHED THEN														");
	    query.append("	INSERT (comp_no,		equip_id,		addr,			area,			");
	    query.append("			struct,			floor,			section						)	");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.eqBuildAddr,	b.eqBuildArea,	");
    	query.append("			b.eqBuildStruct,	b.eqBuildFloor,	b.eqBuildSection				);	");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqBuildMstrDetailDTO.getEqBuildAddr(),
    			maEqBuildMstrDetailDTO.getEqBuildArea(),
    			maEqBuildMstrDetailDTO.getEqBuildStruct(),
    			maEqBuildMstrDetailDTO.getEqBuildFloor(),
    			maEqBuildMstrDetailDTO.getEqBuildSection()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
    /**
     * 설비변경이력 insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqHist(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQALTHIST								");
    	query.append("	(comp_no,		eqalthist_id,		upd_date,		");
    	query.append("	 upd_by,		equip_id,			item_no,		");
    	query.append("	 description,	eqloc_id,			eqctg_id,		");
    	query.append("	 eq_status,		dept_id,			main_mng_id,	");
    	query.append("	 sub_mng_id,	is_law_eq,			remark			");
    	query.append("	)	VALUES											");
    	query.append("	(?,				NEXT VALUE FOR SQAEQALTHIST_ID,CONVERT(VARCHAR, GETDATE(), 112) +' '+ CONVERT(VARCHAR, GETDATE(), 108),	");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?			");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEnterBy(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getItemNo(),
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getIsLawEq(),
    			maEqMstrDetailDTO.getRemark()
    	};
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("INSERT INTO TAEQASMB(                                 ");
		query.append("    comp_no                                           ");
		query.append("    ,eqasmb_id                                        ");
		query.append("    ,equip_id                                         ");
		query.append("    ,eq_ctg_asmb_id                                   ");
		query.append("    ,eqctg_id                                         ");
		query.append("    ,is_eqtype_asmb                                   ");
		query.append("    ,description                                      ");
		query.append("    ,is_use                                           ");
		query.append("    ,ord_no                                           ");
		query.append(") SELECT                                              ");
		query.append("           comp_no                                    ");
		query.append("          ,SQAEQASMB_ID.nextval                       ");
		query.append("          ,?                                          ");
		query.append("          ,eq_ctg_asmb_id                             ");
		query.append("          ,eqctg_id                                   ");
		query.append("          ,'Y'                                        ");
		query.append("          ,description                                ");
		query.append("          ,is_use                                     ");
		query.append("          ,ord_no                                     ");
		query.append("FROM TAEQCTGASMB                                      ");
		query.append(" WHERE comp_no  = ?                                   ");
		query.append("          AND eqctg_id = ?                            ");
		query.append("          and is_use = 'Y'                            ");

    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAEQPART(                                   ");
    	query.append("     comp_no                                            ");
    	query.append("    ,eqpart_id                                          ");
    	query.append("    ,eq_ctg_part_id                                     ");
    	query.append("    ,eq_ctg_asmb_id                                     ");
    	query.append("    ,equip_id                                           ");
    	query.append("    ,part_id                                            ");
    	query.append("    ,consist_qty                                        ");
    	query.append(") SELECT                                                ");
    	query.append("           comp_no                                      ");
    	query.append("          ,SQAEQPART_ID.nextval                         ");
    	query.append("          ,eq_ctg_part_id                               ");
    	query.append("          ,eq_ctg_asmb_id                               ");
    	query.append("          ,?                                            ");
    	query.append("          ,part_id                                      ");
    	query.append("          ,use_qty                                     ");
    	query.append("FROM TAEQCTGPART                                       ");
    	query.append(" WHERE comp_no  = ?                                    ");
    	query.append("          AND eqctg_id = ?                             ");
    	query.append("          and is_use = 'Y'                             ");

    	
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
    	query.append("INSERT INTO TAEQASMB(                                 ");
		query.append("    comp_no                                           ");
		query.append("    ,eqasmb_id                                        ");
		query.append("    ,equip_id                                         ");
		query.append("    ,eq_ctg_asmb_id                                   ");
		query.append("    ,eqctg_id                                         ");
		query.append("    ,is_eqtype_asmb                                   ");
		query.append("    ,description                                      ");
		query.append("    ,is_use                                           ");
		query.append("    ,ord_no                                           ");
		query.append(") SELECT                                              ");
		query.append("           comp_no                                    ");
		query.append("          ,SQAEQASMB_ID.nextval                       ");
		query.append("          ,?                                          ");
		query.append("          ,eq_ctg_asmb_id                             ");
		query.append("          ,eqctg_id                                   ");
		query.append("          ,'Y'                                        ");
		query.append("          ,description                                ");
		query.append("          ,is_use                                     ");
		query.append("          ,ord_no                                     ");
		query.append("FROM TAEQCTGASMB a                                     ");
		query.append(" WHERE comp_no  = ?                                   ");
		query.append("          AND eqctg_id = ?                            ");
		query.append("          and is_use = 'Y'                                    ");
		query.append("          and not exists (select 1 from taeqasmb aa           ");
		query.append("               where a.comp_no = aa.comp_no                   ");
		query.append("                   and a.eq_ctg_asmb_id = aa.eq_ctg_asmb_id   ");
		query.append("              )                                               ");
		
		Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
		
    
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAEQPART(                                   ");
    	query.append("     comp_no                                            ");
    	query.append("    ,eqpart_id                                          ");
    	query.append("    ,eq_ctg_part_id                                     ");
    	query.append("    ,eq_ctg_asmb_id                                     ");
    	query.append("    ,equip_id                                           ");
    	query.append("    ,part_id                                            ");
    	query.append("    ,consist_qty                                        ");
    	query.append(") SELECT                                                ");
    	query.append("           a.comp_no                                    ");
    	query.append("          ,SQAEQPART_ID.nextval                         ");
    	query.append("          ,a.eq_ctg_part_id                             ");
    	query.append("          ,a.eq_ctg_asmb_id                             ");
    	query.append("          ,?                                            ");
    	query.append("          ,a.part_id                                    ");
    	query.append("          ,a.use_qty                                    ");
    	query.append("FROM TAEQCTGPART a                                      ");
    	query.append(" WHERE a.comp_no  = ?                                    ");
    	query.append("          AND a.eqctg_id = ?                             ");
    	query.append("          and a.is_use = 'Y'                             ");
    	query.append("          and not exists (select 1 from TAEQPART aa           ");
    	query.append("               where a.comp_no = aa.comp_no                   ");
    	query.append("                   and a.eq_ctg_part_id = aa.eq_ctg_part_id   ");
    	query.append("              )                                               ");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateDetail(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAEQUIPMENT SET						");
    	query.append("	description		= ?, eqloc_id		= ?,	");
    	query.append("	eqctg_id		= ?, maker			= ?,	");
    	query.append("	model_no		= ?, capacity		= ?,	");
    	query.append("	setup_date		= ?, plf_type		= ?,	");
    	query.append("	util_capa		= ?, dept_id		= ?,	");
    	query.append("	buy_amt			= ?, is_law_eq		= ?,	");
    	query.append("	main_mng_id		= ?, sub_mng_id		= ?,	");
    	query.append("	ord_no			= ?, remark			= ?,	");
    	query.append("	eq_status		= ?, old_eq_no		= ?,	");
    	query.append("	serial_no		= ?, as_vendor		= ?,	");
    	query.append("	as_name			= ?, as_phone		= ?,	");
    	query.append("	eq_grade		= ?, eqctg_type		= ?,	");
    	query.append("	p_equip_id    	= ?							");
    	query.append("WHERE equip_id 	= ?							");
    	query.append("  AND comp_no		= ?							");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getMaker(),
    			maEqMstrDetailDTO.getModelNo(),
    			maEqMstrDetailDTO.getCapacity(),
    			maEqMstrDetailDTO.getSetupDate(),
    			maEqMstrDetailDTO.getPlfTypeId(),
    			maEqMstrDetailDTO.getUtilCapa(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getBuyAmt(),
    			maEqMstrDetailDTO.getIsLawEq(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getOrdNo(),
    			maEqMstrDetailDTO.getRemark(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getOldEqNo(),
    			maEqMstrDetailDTO.getSerialNo(),
    			maEqMstrDetailDTO.getAsVendor(),
    			maEqMstrDetailDTO.getAsName(),
    			maEqMstrDetailDTO.getAsPhone(),
    			maEqMstrDetailDTO.getEqGradeId(),
    			maEqMstrDetailDTO.getEqCtgTypeId(),
    			maEqMstrDetailDTO.getParentEquipId(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 예방점검 시행여부 N으로 변경
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updatePmActive(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAPMLST SET							");
    	query.append("	is_active		= 'N'						");
    	query.append("WHERE pm_id IN (SELECT pm_id 					");
    	query.append("					FROM TAPMEQUIP				");
    	query.append("				   WHERE comp_no = ?			");
    	query.append("					 AND equip_id = ?)			");
    	query.append("  AND comp_no		= ?							");
    	
//    	query.append("UPDATE TAPMLST SET							");
//    	query.append("	is_active		= 'N'						");
//    	query.append("WHERE equip_id 	= ?							");
//    	query.append("  AND comp_no		= ?							");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * 오늘날짜 이후 wo미발행 스케쥴 삭제
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int deletePmSched(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE x FROM TAPMSCHED x								");
    	query.append("WHERE  x.plan_date > CONVERT(VARCHAR, GETDATE(), 112)		");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  x.wkor_id	IS NULL								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportEquipDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, User user) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maEqMstrDetailDTO.getUserLang();
		
        query.append("SELECT																										");
        query.append("		x.equip_id									EQUIPID,													");
        query.append("		x.item_no									ITEMNO,														");
        query.append("		x.description								EQUIPDESC,													");
        query.append("		x.maker										MAKER,														");
        query.append("		x.model_no									MODEL,														");
        query.append("		(SELECT TOP 1 (SELECT description 																		");
        query.append("					FROM TAASSET																				");
        query.append("					WHERE asset_id = a.asset_id																	");
        query.append("					  AND comp_no = a.comp_no)																	");
        query.append("			FROM TAEQASSET a																					");
        query.append("			WHERE a.comp_no = x.comp_no																			");
        query.append("			  AND a.equip_id = x.equip_id																		");
        query.append("		) ASSETNO,																								");
        query.append("		dbo.SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') EQSTATUSDESC,				");
        query.append("		dbo.SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') EQGRADEDESC,					");
        query.append("		CONVERT(DATE, x.setup_date) SETUPDATE,																	");
        query.append("		 x.capacity									CAPACITY,													");
        query.append("		 x.util_capa								UTILCAPA,													");
        query.append("		 x.buy_amt									BUYAMT,														");
        query.append("		(SELECT description																						");
        query.append("		   FROM TADEPT																							");
        query.append("		  WHERE comp_no = x.comp_no																				");
        query.append("		    AND dept_id = x.dept_id)				DEPTDESC,													");
        query.append("		(SELECT full_desc																						");
        query.append("		   FROM TAEQLOC																							");
        query.append("		  WHERE comp_no = x.comp_no																				");
        query.append("		    AND eqloc_id = x.eqloc_id)				EQLOCDESC,													");
        query.append("		CONVERT(VARCHAR, GETDATE(), 23) +' '+ LEFT(CONVERT(VARCHAR, GETDATE(), 108),5) TODAY,										");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqGrade' AND key_type='LABEL') EQGRADE,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='rPrList' AND key_type='LABEL') RPRLIST,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='title' AND key_type='LABEL') TITLE,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='location' AND key_type='LABEL') EQLOCATION,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') EQUIPNO,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqMainHist' AND key_type='LABEL') EQMAINHIST,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='deptDesc' AND key_type='LABEL') EQDEPTDESC,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') EQUIPNAME,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='setupDate' AND key_type='LABEL') EQSETUPDATE,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='setupAmt' AND key_type='LABEL') SETUPAMT,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maker' AND key_type='LABEL') EQMAKER,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') EQMODEL,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqPtSizeList' AND key_type='LABEL') EQPTSIZELIST,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqPart' AND key_type='LABEL') EQPART,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repChgList' AND key_type='LABEL') REPCHGLIST,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repairPart' AND key_type='LABEL') REPAIRPART,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='EQPHOTO' AND key_type='LABEL') EQPHOTO,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqHistCard' AND key_type='LABEL') EQHISTCARD,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='yyyymmdd' AND key_type='LABEL') REPYYYYMMDD,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repChgDesc' AND key_type='LABEL') REPCHGDESC,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') MANAGER,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woNo' AND key_type='LABEL') WONO,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partCode' AND key_type='LABEL') PARTCODE,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') PARTNAMESIZE,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') EQPARTREMARK					");
        query.append("FROM   TAEQUIPMENT x																							");
        query.append("WHERE  x.equip_id = '"+maEqMstrDetailDTO.getEquipId()+"'														");
        query.append("  AND  x.comp_no  = '"+maEqMstrDetailDTO.getCompNo()+"'														");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 설비부품
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPartDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT (SELECT description								");
        query.append("			FROM TAEQASMB 									");
        query.append("			WHERE equip_id = x.equip_id						");
        query.append("			  AND comp_no = x.comp_no						");
        query.append("			  AND eqasmb_id= x.eqasmb_id) EQPARTTYPE,		");
        query.append("		ISNULL(y.description,'')+'('+ISNULL(y.pt_size,'')+')'  EQPARTDESC,		");
        query.append("		y.part_no PARTNO									");
        query.append("FROM TAEQPART x, TAPARTS y								");
        query.append("WHERE x.comp_no = y.comp_no								");
        query.append("  AND x.part_id = y.part_id								");
        query.append("  AND x.equip_id="+maEqMstrDetailDTO.getEquipId()+"		");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.eqasmb_id										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 수리 및 교체내역
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoRepDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT CONVERT(DATE, x.wkor_date) REPENDDATE,				");
        query.append("		x.description REPDESC,								");
        query.append("		(SELECT emp_name									");
        query.append("		FROM TAEMP											");
        query.append("		WHERE comp_no=x.comp_no								");
        query.append("		  AND emp_id = x.emp_id) REPMANAGER,				");
        query.append("		x.wo_no REPWONO										");
        query.append("FROM TAWORKORDER x										");
        query.append("WHERE 1=1													");
        query.append("AND wkor_id IN (SELECT wkor_id							");
        query.append("					FROM TAWOEQUIP							");
        query.append("					WHERE comp_no = x.comp_no				");
        query.getAndQuery("equip_id", maEqMstrDetailDTO.getEquipId());
        query.append("					)										");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.wkor_date										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 주유현황
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoOilDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT CONVERT(DATE, x.end_date) oilEndDate,				");
        query.append("		(SELECT												");
        query.append("			(SELECT description								");
        query.append("				FROM TAEQASMB								");
        query.append("				WHERE eqasmb_id=a.eqasmb_id					");
        query.append("				  AND comp_no = x.comp_no)					");
        query.append("			FROM TAWOFAIL a									");
        query.append("			WHERE comp_no = x.comp_no						");
        query.append("			  AND wkor_id = x.wkor_id) oilAsmb,				");
        query.append("		x.description oilDesc,								");
        query.append("		(SELECT emp_name									");
        query.append("		FROM TAEMP											");
        query.append("		WHERE comp_no=x.comp_no								");
        query.append("		  AND emp_id = x.emp_id) oilEmpName					");
        query.append("FROM TAWORKORDER x										");
        query.append("WHERE x.pm_type IN ('OIL')								");
        query.append("  AND x.equip_id="+maEqMstrDetailDTO.getEquipId()+"		");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.end_date										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    public List findReportWoImgDetail(String objectId, String objectType) {

		QueryBuffer query = new QueryBuffer();
		String fileDir = MwareConfig.getFileDir();
		

		query.append("SELECT                                        ");
        query.append("       '"+fileDir+"' + CONVERT(VARCHAR,x.nf_file_path) + '\\' + CONVERT(VARCHAR,x.imgdata_id) AS FILENAME 	");
        query.append("FROM   TAIMGDATA x                            ");
        query.append("WHERE x.image_id IN (SELECT a.image_id        ");
        query.append("                     FROM   TAIMAGE a         ");
        query.append("                     WHERE  a.object_id = '"+objectId+"'      ");
        query.append("                       AND  a.object_type = '"+objectType+"'  ");
        query.append("                                 )            ");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    public void SP_IF_UPD_TXEQUIPMENT(String equipId, User loginUser) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("EXEC dbo.SP_IF_UPD_TXEQUIPMENT '"+loginUser.getCompNo()+"',"+equipId+",'"+loginUser.getUserNo()+"'     ");
        
        this.getJdbcTemplate().execute(query.toString());
    }
    
    public String findEqPlant(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("select plant                                              ");
    	query.append("from taeqloc                                              ");
    	query.append("where comp_no = '"+maEqMstrDetailDTO.getCompNo()+"'       ");
    	query.append("    and eqloc_id = '"+maEqMstrDetailDTO.getEqLocId()+"'   ");
    	
    	return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));

    }

	@Override
	public MaEqDeviceMstrDetailDTO findDeviceDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		query.append("SELECT                                                    		");
		query.append("        x.equip_id                            equipId,        	");
		query.append("        x.comp_no                            compNo,            	");
		query.append("        x.part_id                            partId, 				");
		query.append("        y.description partDesc,           						");
		query.append("        x.wcode_id                    eqdeviceLocNo    	");
		query.append("        ,(SELECT a.wname FROM TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no = x.comp_no)  eqdeviceLocNoDesc     		");
		query.append("FROM  TAEQDEVICE x INNER JOIN TAPARTS y ON x.part_id = y.part_id AND  x.comp_no = y.comp_no                                      		");
        query.append("WHERE x.equip_id = ?										");
        query.append("  AND x.comp_no  = ?										");
        
        Object[] objects = new Object[] {
        		maEqMstrCommonDTO.getEquipId(),
        		user.getCompNo()
    	};
        
       return (MaEqDeviceMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqDeviceMstrDetailDTO()));
	}

	@Override
	public int mergeDeviceDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO,
			User loginUser) {
		QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQDEVICE a																	");
    	query.append("USING(	SELECT 	? compNo,																");
    	query.append("					? equipId,																");
    	query.append("					? partId,																");
    	query.append("					? wcodeId																");
    	query.append("	    ) b																					");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.part_id = b.partId,														");
    	query.append("				a.wcode_id = b.wcodeId														");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (comp_no,		equip_id,		part_id,			wcode_id	)				");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.partId,			b.wcodeId		);			");
    	
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqDeviceMstrDetailDTO.getPartId(),
    			maEqDeviceMstrDetailDTO.getEqdeviceLocNo()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int updateIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("UPDATE TAEQUIPMENT SET		");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no = ?				");
    	query.append("AND revisionhist_id = ?		");
    	
    	Object[] objects = new Object[] {
    			"Y"
    			,"C"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getRevisionhistId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int updateRevisionHist(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("UPDATE TAREVISIONHIST SET			");
    	query.append("	revision_status 		= ?		");
    	query.append("	,revision_step_status 	= ?		");
    	query.append("WHERE 1=1							");
    	query.append("AND comp_no = ?					");
    	query.append("AND revisionhist_id	 = ?		");
    	
    	Object[] objects = new Object[] {
    			"C"
    			,"CMP"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getRevisionhistId()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int updateBeforeIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQUIPMENT SET		");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no = ?				");
    	query.append("AND item_no = ?				");
    	
    	Object[] objects = new Object[] {
    			"N"
    			,"C"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getItemNo()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public MaEqNaviMstrDetailDTO findNaviDetail(String equipId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void mergeNaviDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO,
			User loginUser) {
		// TODO Auto-generated method stub
		
	}

    /* (non-Javadoc)
     * @see dream.asset.list.dao.MaEqMstrDetailDAO#findEqLocLvl(dream.asset.list.dto.MaEqMstrDetailDTO)
     */
    @Override
    public String findEqLocLvl(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see dream.asset.list.dao.MaEqMstrDetailDAO#updateEqMngUser(dream.asset.list.dto.MaEqMstrDetailDTO)
     */
    @Override
    public int updateEqMngUser(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
        // TODO Auto-generated method stub
        return 0;
    }

	@Override
	public String reloadDetail(String equipId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int updatePmLst(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updatePmEquip(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateWkor(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsSched(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsList(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsPoint(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsDSched(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsDList(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsDPoint(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}
}