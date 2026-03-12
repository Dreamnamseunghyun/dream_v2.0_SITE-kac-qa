package dream.work.pm.list.service.spring;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.comm.revision.dao.CommRevDAO;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.work.pm.list.dao.MaPmMstrListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.service.MaPmMstrListService;

/**
 * 예방작업기준 - 목록 serviceimpl
 * @author jung7126
 * @version $Id: MaPmMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPmMstrListServiceTarget"
 * @spring.txbn id="maPmMstrListService"
 * @spring.property name="maPmMstrListDAO" ref="maPmMstrListDAO"
 * @spring.property name="commRevDAO" ref="commRevDAO"
 */
public class MaPmMstrListServiceImpl implements MaPmMstrListService
{
    private MaPmMstrListDAO maPmMstrListDAO = null;
    
    private CommRevDAO commRevDAO = null;
    
	public CommRevDAO getCommRevDAO() {
		return commRevDAO;
	}
	public void setCommRevDAO(CommRevDAO commRevDAO) {
		this.commRevDAO = commRevDAO;
	}
	public MaPmMstrListDAO getMaPmMstrListDAO() {
		return maPmMstrListDAO;
	}
	public void setMaPmMstrListDAO(MaPmMstrListDAO maPmMstrListDAO) {
		this.maPmMstrListDAO = maPmMstrListDAO;
	}

	public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {      
        return maPmMstrListDAO.findList(maPmMstrCommonDTO,user);
    }
	public List findWorkList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {      
        return maPmMstrListDAO.findWorkList(maPmMstrCommonDTO,user);
    }
	public List findInsList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {      
        return maPmMstrListDAO.findInsList(maPmMstrCommonDTO,user);
    }
	public List findTrList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {      
        return maPmMstrListDAO.findTrList(maPmMstrCommonDTO,user);
    }
	public List findCalList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {      
        return maPmMstrListDAO.findCalList(maPmMstrCommonDTO,user);
    }
	public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        return maPmMstrListDAO.findTotalCount(maPmMstrCommonDTO, user);
    }
	public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null)){
        	for(String id : deleteRows)
            {
        		String revisionHistId = maPmMstrListDAO.findRevHistId(id, compNo);
        		
        		// 제개정 데이터 삭제
        		commRevDAO.deleteRevHist(revisionHistId, compNo);
        		
        		result += maPmMstrListDAO.updateRevStatus(id, compNo, "C");
        		result += maPmMstrListDAO.deleteList(id,compNo);
                result += maPmMstrListDAO.deletePmPart(id,compNo);
                result += maPmMstrListDAO.deletePmPoint(id,compNo);
                result += maPmMstrListDAO.deleteStEqPoint(id,compNo);
                result += maPmMstrListDAO.deletePmEquip(id,compNo);
                result += maPmMstrListDAO.deletePmEventSched(id,compNo);
            }
        }
            
        return result;
    }
	
	public List copyPm(MaPmMstrCommonDTO maPmMstrCommonDTO, String[] selectRows, User loginUser) throws Exception{
        int result = 0;
        List resultList = new ArrayList();
        Map map =  null;
        CommRevCommonDTO commRevCommonDTO = new CommRevCommonDTO();
        String copyEquipId = maPmMstrCommonDTO.getCopyEquipId();

        if(!selectRows.equals(null)){
            for(String id : selectRows)
            {
            	//새로운 시퀀스 받기.
        		String newSeq = maPmMstrListDAO.getNextSequence("SQAPM_ID");
        		String revhistId = maPmMstrListDAO.getNextSequence("SQAREVISIONHIST_ID");
        		
        		commRevCommonDTO.setCompNo(loginUser.getCompNo());
        		commRevCommonDTO.setObjectId(newSeq);
        		commRevCommonDTO.setObjectNo(newSeq);
				commRevCommonDTO.setOldObjectId(id);
        		commRevCommonDTO.setRevisionhistId(revhistId);
        		commRevCommonDTO.setRevisionStatusId("W");
        		commRevCommonDTO.setRevisionObjType("PMSTD");
        		commRevCommonDTO.setDocNo("");
        		commRevCommonDTO.setRevisionType("C");
        		commRevCommonDTO.setRevNo("");
        		commRevCommonDTO.setWrkDate(CommonUtil.convertDate(DateUtil.getDate()));
        		commRevCommonDTO.setWrkEmpId(loginUser.getEmpId());
        		commRevCommonDTO.setRevDesc("");
        		
        		map = new HashMap();
        		map.put("pmId", newSeq);
        		resultList.add(map);
        		//pm master insert
        		result +=  maPmMstrListDAO.insertCopyDetail(commRevCommonDTO, maPmMstrCommonDTO.getCopyEqLocId(), loginUser, true);
        		//pm schedule insert 
        		result += maPmMstrListDAO.insertCopyPoint(newSeq, id, loginUser);
        		 
        		if(!CommonUtil.isNullCheck(copyEquipId)) 
        		{
        			//복사 lov를 통해서 시설을 선택했을 때
        			//pm equip insert
        			result += maPmMstrListDAO.insertCopyEquip(newSeq, id, copyEquipId, loginUser);	
        		}
        		else 
        		{        			
        			//pm equip insert
        			result += maPmMstrListDAO.insertCopyEquip(newSeq, id, loginUser);
        		}
        		
        		//pm evt Schd insert
        		result += maPmMstrListDAO.insertCopyEvtSchd(newSeq, id, loginUser);
        		//pm schedule insert 
        		result += maPmMstrListDAO.insertCopySched(newSeq, id, loginUser);
        		//revisionhist insert
        		result += commRevDAO.insertRevHist(commRevCommonDTO);
            }
        }
//        maPmMstrListDAO.SP_IF_UPD_TXPARTS(loginUser);
        
        return resultList;
    }
	
	public int insertQrCode(String[] selectRows, User loginUser) throws Exception{
		
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maPmMstrListDAO.deleteQrCode(loginUser);
	    
        int result = 0;
        if(!selectRows.equals(null))
            for(String id : selectRows)
            {
                result = result + maPmMstrListDAO.insertQrCode(id,loginUser);
            }
        return result;
    }
	public int insertListQrCode(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) throws Exception{
		
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maPmMstrListDAO.deleteQrCode(loginUser);
		return maPmMstrListDAO.insertListQrCode(maPmMstrCommonDTO,loginUser);
	}
}

