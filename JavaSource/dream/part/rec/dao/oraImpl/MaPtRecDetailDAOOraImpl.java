package dream.part.rec.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.rec.dao.MaPtRecDetailDAO;
import dream.part.rec.dto.MaPtRecDetailDTO;

/**
 * 구매입고 - 상세 dao
 * 
 * @author ssong
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maPtRecDetailDAOTarget"
 * @spring.txbn id="maPtRecDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtRecDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtRecDetailDAO
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param prRecListId
     * @return
     */
    public MaPtRecDetailDTO findDetail(String compNo,String langId, String prRecListId)
    {
        QueryBuffer query = new QueryBuffer();
        
//        String compNo = user.getCompNo();
        
        query.append("SELECT x.comp_no                             compNo,      ");
        query.append("       x.prreclist_id                        prRecListId, ");
        query.append("       x.prreclist_no                        prRecListNo, ");
        query.append("       x.prreclist_status                    prRecListStatus,");
        query.append("       SFACODE_TO_DESC(x.prreclist_status, 'PRRECLIST_STATUS', 'SYS', x.comp_no,'"+langId+"') prRecListStatusDesc, "); 
        query.append("       x.rec_date                            recDate,     "); 
        query.append("       x.vendor_id                           vendorId,    "); 
        query.append("       SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no) vendorDesc,  "); 
        query.append("       x.part_id                             partId,      "); 
        query.append("       y.part_no                             partNo,      ");
        query.append("       x.dept_id                             deptId,      "); 
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc, "); 
        query.append("       y.description||', '||y.pt_size        partNameSize,     ");
        query.append("       x.wcode_id                            wcodeId,     ");
        query.append("      (SELECT wname FROM TAWAREHOUSE                      ");
        query.append("       WHERE  comp_no  = x.comp_no                        ");
        query.append("         AND  wcode_id = x.wcode_id)         wname,       "); //창고명         
        query.append("       NVL(x.rec_qty, 0)                     recQty,      "); 
        query.append("       NVL(x.unit_price, 0)                  unitPrice,   "); 
        query.append("       x.inspector                           inspector,   ");  
        query.append("       SFAIDTODESC(x.inspector, '', 'EMP', x.comp_no) inspectorName, ");  
        query.append("       NVL(x.tot_price, 0)                   totPrice,    "); 
        query.append("       x.part_grade partGrade,                            ");
        query.append("       x.remark                              remark,      "); 
        query.append("       y.is_serial_part                      isSerial,    ");
        query.append("(SELECT COUNT(*) FROM TAEQUIPMENT z WHERE x.comp_no =z.comp_no AND z.equip_id IN (SELECT z1.equip_id FROM TAPTPRRECLIST_SERIAL z1 WHERE z1.prreclist_id=x.prreclist_id AND x.comp_no=z1.comp_no ) AND eq_status='R') countWo		");
        query.append("FROM   TAPTPRRECLIST x ,TAPARTS y                         ");
        query.append("WHERE  x.comp_no      = y.comp_no(+)	                    ");
        query.append("  AND  x.part_id      = y.part_id(+)                      ");
        query.append("  AND  x.comp_no      = '"+compNo+"'	                    ");
        query.append("  AND  x.prreclist_id = '"+prRecListId+"'                 ");
    
        MaPtRecDetailDTO maPtRecDetailDTO = 
        		(MaPtRecDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPtRecDetailDTO()));
        
        return maPtRecDetailDTO;
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertDetail(MaPtRecDetailDTO maPtRecDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPTPRRECLIST (                               ");
    	query.append("  comp_no,   prreclist_id, prreclist_no, prreclist_status,");
    	query.append("  dept_id,   wcode_id,     vendor_id,    rec_date,        ");
    	query.append("  part_id,   rec_qty,      unit_price,   tot_price, 	    ");
    	query.append("	inspector, remark                                       ");
    	query.append(")	VALUES (                                                ");
    	query.append("  ?,         ?,             ?,            ?,              ");
    	query.append("  ?,         ?,             ?,            ?,              ");
    	query.append("  ?,         ?,             ?,            ?,              ");
    	query.append("  ?,         ?							                ");
    	query.append(")                                                         ");
    	
    	Object[] objects = new Object[] {
    			maPtRecDetailDTO.getCompNo(),
    			maPtRecDetailDTO.getPrRecListId(),
    			maPtRecDetailDTO.getPrRecListNo(),
    			maPtRecDetailDTO.getPrRecListStatus(),
    			maPtRecDetailDTO.getDeptId(),
    			maPtRecDetailDTO.getWcodeId(),
    			maPtRecDetailDTO.getVendorId(),
    			maPtRecDetailDTO.getRecDate(),
    			maPtRecDetailDTO.getPartId(),
    			maPtRecDetailDTO.getRecQty(),
    			maPtRecDetailDTO.getUnitPrice(),
    			maPtRecDetailDTO.getTotPrice(),
    			maPtRecDetailDTO.getInspector(),
    			maPtRecDetailDTO.getRemark()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail stock
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int updateDetail(MaPtRecDetailDTO maPtRecDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPTPRRECLIST SET		      ");
    	query.append("	     prreclist_status   = ?,      ");
        query.append("       dept_id            = ?,      ");
        query.append("       wcode_id           = ?,      ");
        query.append("       vendor_id          = ?,      ");    
        query.append("       rec_date           = ?,      ");    
        query.append("       part_id            = ?,      ");
        query.append("       rec_qty            = ?,      ");     
        query.append("       unit_price         = ?,      ");  
        query.append("       tot_price          = ?,      ");
        query.append("       inspector          = ?,      ");
        query.append("       prreclist_no       = ?,      ");
        query.append("       remark             = ?       ");
    	query.append("WHERE  comp_no            = ?	      ");
    	query.append("  AND  prreclist_id       = ?       ");
    	
    	Object[] objects = new Object[] {
                maPtRecDetailDTO.getPrRecListStatus(),
                maPtRecDetailDTO.getDeptId(),
                maPtRecDetailDTO.getWcodeId(),
                maPtRecDetailDTO.getVendorId(),
                maPtRecDetailDTO.getRecDate(),
                maPtRecDetailDTO.getPartId(),
                maPtRecDetailDTO.getRecQty(),
                maPtRecDetailDTO.getUnitPrice(),
                maPtRecDetailDTO.getTotPrice(),
                maPtRecDetailDTO.getInspector(),
                maPtRecDetailDTO.getPrRecListNo(),
                maPtRecDetailDTO.getRemark(),
                maPtRecDetailDTO.getCompNo(),
                maPtRecDetailDTO.getPrRecListId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail 상태 Update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int updatePtRecListStatus(MaPtRecDetailDTO maPtRecDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAPTPRRECLIST SET		      ");
        query.append("	     prreclist_status   = ?       ");
        query.append("WHERE  comp_no            = ?	      ");
        query.append("  AND  prreclist_id       = ?       ");
        
        Object[] objects = new Object[] {
                maPtRecDetailDTO.getPrRecListStatus(),
                maPtRecDetailDTO.getCompNo(),
                maPtRecDetailDTO.getPrRecListId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
       
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public String validPrRecListNo(MaPtRecDetailDTO maPtRecDetailDTO)
    {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*)                                           ");
        query.append("FROM   TAPTPRRECLIST x                                    ");
        query.append("WHERE  comp_no      = '"+maPtRecDetailDTO.getCompNo()+"'  ");
        query.append("  AND  prreclist_no = '"+maPtRecDetailDTO.getPrRecListNo()+"'  ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public String validSerialCount(MaPtRecDetailDTO maPtRecDetailDTO)
    {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*) serialCount                               ");
        query.append("FROM   TAPTPRRECLIST_SERIAL x                             ");
        query.append("WHERE  comp_no      = '"+maPtRecDetailDTO.getCompNo()+"'  ");
        query.append("  AND  prreclist_id = '"+maPtRecDetailDTO.getPrRecListId()+"'  ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    /**
     * 상태 조회
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public String findPrRecListStatus(String compNo, String prRecListId)
    {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT prreclist_status                                   ");
        query.append("FROM   TAPTPRRECLIST x                                    ");
        query.append("WHERE  comp_no      = '"+compNo+"'                        ");
        query.append("  AND  prreclist_id = '"+prRecListId+"'                   ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
      
    /**
     * 입고 History insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertRecHistory(String ptRecHistId, MaPtRecDetailDTO maPtRecDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAPTRECHIST                                   ");
        query.append("SELECT x.comp_no,     '"+ptRecHistId+"',                  ");
        query.append("       '"+maPtRecDetailDTO.getPtRecMode()+"' ptrecMode,   ");
        query.append("       'PRREC'                               ptrecType,   ");
        query.append("       prreclist_id,  dept_id,    x.wcode_id,    vendor_id,");
        query.append("       rec_date,      x.part_id,  x.part_grade,  rec_qty,  ");
        query.append("       unit_price,    tot_price                           ");
        query.append("FROM   TAPTPRRECLIST x                                    ");
        query.append("WHERE  x.comp_no      = '"+maPtRecDetailDTO.getCompNo()+"'      ");
        query.append("  AND  x.prreclist_id = '"+maPtRecDetailDTO.getPrRecListId()+"' ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 입고완료 전에 SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executeSpPtInstock(String compNo, String ptRecHistId) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PT_INSTOCK('"+compNo+"', '"+ptRecHistId+"' );          ");
        query.append("end;                                                      ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

    public String checkExistValue(String ptRecListId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPTPRRECLIST x                                    ");
        query.append("WHERE  x.prreclist_id = '"+ptRecListId+"'                 ");
    
        List resultList= getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public String checkExistNonValue(String fcRecListId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPTFCRECLIST x                                    ");
        query.append("WHERE  x.fcreclist_id = '"+fcRecListId+"'                 ");
    
        List resultList= getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * 시리얼 리스트를 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findSerialList(MaPtRecDetailDTO maPtRecDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT 		");
        query.append("      x.prreclist_serial_id prreclistSerialId		");
        query.append("      ,x.part_id partId		");
        query.append("      ,x.serial_no serialNo 		");
        query.append("      ,x.equip_id	equipId	");
        query.append("FROM TAPTPRRECLIST_SERIAL	x	");
        query.append("WHERE  x.prreclist_id = '"+maPtRecDetailDTO.getPrRecListId()+"'                 ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertEquipment(String serialNo, String compNo, String equipId,String partId, String deptId)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQUIPMENT (                               ");
    	query.append("  comp_no,   equip_id, item_no, description,");
    	query.append("  eq_status, serial_no, eqctg_type, dept_id,      								");
    	query.append("  revision_status, is_last_version    								");
    	query.append(")	VALUES (                                                ");
    	query.append("  ?,         ?,             ?,      (SELECT description FROM TAPARTS WHERE part_id=?),              ");
    	query.append("  'S',   ?,           'PT', ?,             ");
    	query.append("  'C',   'Y'            ");
    	query.append(")                                                         ");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,equipId
    			,equipId
    			,partId
    			,serialNo
    			,deptId
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertEqDevice(String compNo, String equipId,String partId,String wcodeId)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQDEVICE (                               ");
    	query.append("  comp_no,   equip_id, part_id, wcode_id");
    	query.append(")	VALUES (                                                ");
    	query.append("  ?,         ?,             ? , ?                ");
    	query.append(")                                                         ");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,equipId
    			,partId
    			,wcodeId
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSerial(MaPtRecDetailDTO maPtRecDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPTPRRECLIST_SERIAL		              ");
    	query.append("WHERE  comp_no       = '"+maPtRecDetailDTO.getCompNo()+"'		  ");
    	query.append("  AND  prreclist_id  = '"+maPtRecDetailDTO.getPrRecListId()+"'    ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    /**
     * detail stock
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int updateSerial(String compNo, String equipId,String prreclistSerialId)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPTPRRECLIST_SERIAL SET		    ");
    	query.append("	     equip_id  			 	= ?      	");
    	query.append("WHERE  comp_no            	= ?	      	");
    	query.append("  AND  prreclist_serial_id    = ?       	");
    	
    	Object[] objects = new Object[] {
    			equipId
    			,compNo
    			,prreclistSerialId
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public int updateEquipment(String compNo, String isEquipId,String status) {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAEQUIPMENT SET		      	");
    	query.append("	     eq_status  		= ?     	");
    	query.append("WHERE  comp_no            = ?	      	");
    	query.append("  AND  equip_id       	= ?       	");
    	
    	Object[] objects = new Object[] {
    			status
    			,compNo
    			,isEquipId
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
    /**
     * detail stock
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     */
    public int updateSerialPart(MaPtRecDetailDTO maPtRecDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPTPRRECLIST_SERIAL SET		      ");
    	query.append("	     part_id  			 = ?      ");
    	query.append("WHERE  comp_no            = ?	      ");
    	query.append("  AND  prreclist_id       = ?       ");
    	
    	Object[] objects = new Object[] {
    			maPtRecDetailDTO.getPartId()
    			,maPtRecDetailDTO.getCompNo()
    			,maPtRecDetailDTO.getPrRecListId()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public void updateEqRecPt(String recptstockId, String equipId, String serialNo) 
	{
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TARECPTSTOCK SET		      ");
    	query.append("	     equip_id   		= ?,      ");
        query.append("       serial_no          = ?       ");
    	query.append("WHERE  recptstock_id      = ?	      ");
    	
    	Object[] objects = new Object[] {
                equipId,
                serialNo,
                recptstockId
    	};
    	
    	this.getJdbcTemplate().update(query.toString(), objects);
	}
}