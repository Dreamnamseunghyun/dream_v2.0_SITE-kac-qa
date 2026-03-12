package dream.asset.list.service.spring;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dream.asset.list.dao.MaEqMstrListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.MaEqMstrListService;
import dream.comm.revision.dao.CommRevDAO;
import dream.comm.revision.dto.CommRevCommonDTO;
import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;

/**
 * 설비마스터 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaEqMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrListServiceTarget"
 * @spring.txbn id="maEqMstrListService"
 * @spring.property name="maEqMstrListDAO" ref="maEqMstrListDAO"
 * @spring.property name="commRevDAO" ref="commRevDAO"
 */
public class MaEqMstrListServiceImpl implements MaEqMstrListService
{
    private MaEqMstrListDAO maEqMstrListDAO = null;
    private CommRevDAO commRevDAO = null;
    
	public CommRevDAO getCommRevDAO() {
		return commRevDAO;
	}

	public void setCommRevDAO(CommRevDAO commRevDAO) {
		this.commRevDAO = commRevDAO;
	}

	public MaEqMstrListDAO getMaEqMstrListDAO() {
		return maEqMstrListDAO;
	}

	public void setMaEqMstrListDAO(MaEqMstrListDAO maEqMstrListDAO) {
		this.maEqMstrListDAO = maEqMstrListDAO;
	}

	public List findEqMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        return maEqMstrListDAO.findEqMstrList(maEqMstrCommonDTO, user);
    }
	
    /**생산설비FIND */
    public List findEqMachMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
       
        return maEqMstrListDAO.findEqMachMstrList(maEqMstrCommonDTO, user);
    }
    /**Utility Find*/
	public List findEqUtilMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
	{
	    return maEqMstrListDAO.findEqUtilMstrList(maEqMstrCommonDTO, user);
	}
	/**토지,건물 Find*/
    public List findEqBuildMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        return maEqMstrListDAO.findEqBuildMstrList(maEqMstrCommonDTO, user);
    }
    /**계측기 Find*/
    public List findEqToolMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        return maEqMstrListDAO.findEqToolMstrList(maEqMstrCommonDTO, user);
    }
    /**금형 Find*/
    public List findEqMoldMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        return maEqMstrListDAO.findEqMoldMstrList(maEqMstrCommonDTO, user);
    }
	public String findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findTotalCount(maEqMstrCommonDTO, user);
	}
	
	public int deleteEqMstr(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrListDAO.deleteEqList(id,compNo);
                result = result + maEqMstrListDAO.deleteEqSpec(id,compNo);
                result = result + maEqMstrListDAO.deleteEqPart(id,compNo);
                result = result + maEqMstrListDAO.deleteEqAsmb(id,compNo);
                result = result + maEqMstrListDAO.deleteEqAsset(id,compNo);
                result = result + maEqMstrListDAO.deleteEqVendor(id,compNo);
                result = result + maEqMstrListDAO.deleteEqAppList(id,compNo);
                result = result + maEqMstrListDAO.deleteEqMold(id,compNo);
                result = result + maEqMstrListDAO.deleteEqTool(id,compNo);
                result = result + maEqMstrListDAO.deleteEqBuilding(id,compNo);
                result = result + maEqMstrListDAO.deleteEqItem(id,compNo);
                result = result + maEqMstrListDAO.deleteEqDevice(id,compNo);
            }
        return result;
    }
	
	public int insertQrCode(String[] selectRows, String compNo, User loginUser) throws Exception{
	
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maEqMstrListDAO.deleteQrCode(loginUser);
	    
        int result = 0;
        if(!selectRows.equals(null))
            for(String id : selectRows)
            {
                result = result + maEqMstrListDAO.insertQrCode(id,compNo,loginUser);
            }
        return result;
    }
	public int insertListQrCode(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser) throws Exception{
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maEqMstrListDAO.deleteQrCode(loginUser);
		return maEqMstrListDAO.insertListQrCode(maEqMstrCommonDTO,loginUser);
	}
	
	public List copyEquipment(String[] selectRows, User loginUser) throws Exception{
        int result = 0;
        List resultList = new ArrayList();
        Map map =  null;
        CommRevCommonDTO commRevCommonDTO = new CommRevCommonDTO();
        
        if(!selectRows.equals(null)){
            for(String oldId : selectRows)
            {
            	//새로운 시퀀스 받기.
        		String newSeq = maEqMstrListDAO.getNextSequence("SQAEQUIP_ID");
        		String revhistId = maEqMstrListDAO.getNextSequence("SQAREVISIONHIST_ID");
        		
        		commRevCommonDTO.setCompNo(loginUser.getCompNo());
        		commRevCommonDTO.setRevisionhistId(revhistId);
        		commRevCommonDTO.setObjectId(newSeq);
        		commRevCommonDTO.setObjectNo(newSeq);
        		commRevCommonDTO.setRevisionObjType("ASSET");
        		commRevCommonDTO.setDocNo("");
        		commRevCommonDTO.setRevisionStatusId("W");
        		commRevCommonDTO.setRevisionType("C");
        		commRevCommonDTO.setRevNo("");
        		commRevCommonDTO.setWrkDate(CommonUtil.convertDate(DateUtil.getDate()));
        		commRevCommonDTO.setWrkEmpId(loginUser.getEmpId());
        		commRevCommonDTO.setRevDesc("");
        		
        		commRevDAO.insertRevHist(commRevCommonDTO);
        		
        		map = new HashMap();
        		map.put("id", newSeq);
        		resultList.add(map);
        		//설비 데이터 복사
                result = result + insertCopyMstr(newSeq, oldId, revhistId, "W", loginUser, "Y");
            }
        }
        return resultList;
    }
	
	public int insertCopyMstr(String newSeq, String oldSeq, String revisionHistId, String revisionStatus, User loginUser, String isCopy) throws Exception{
		int result = 0;
		
		result = result + maEqMstrListDAO.insertCopyDetail(newSeq, oldSeq, revisionHistId, revisionStatus, loginUser, isCopy);
        result = result + maEqMstrListDAO.insertCopyEqAsmb(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqMold(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqTool(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqBuilding(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqSpec(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqPart(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqAsset(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqItems(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqVendor(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqDevice(newSeq, oldSeq, loginUser);
        result = result + maEqMstrListDAO.insertCopyEqHist(newSeq, oldSeq, loginUser);
        
        maEqMstrListDAO.SP_IF_UPD_TXEQUIPMENT(newSeq,loginUser);
		
		return result;
	}

	public List findEqPartMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) {
		return maEqMstrListDAO.findEqPartMstrList(maEqMstrCommonDTO, user);
	}
	
	public String findPtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findPtTotalCount(maEqMstrCommonDTO, user);
	}
	
	public String findMcTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findMcTotalCount(maEqMstrCommonDTO, user);
	}
	
	public String findUtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findUtTotalCount(maEqMstrCommonDTO, user);
	}
	
	public String findBdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findBdTotalCount(maEqMstrCommonDTO, user);
	}
	
	public String findTlTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findTlTotalCount(maEqMstrCommonDTO, user);
	}
	
	public String findMdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
		return maEqMstrListDAO.findMdTotalCount(maEqMstrCommonDTO, user);
	}

    public List findEqItMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        return maEqMstrListDAO.findEqItMstrList(maEqMstrCommonDTO, user);
    }
    public String findItTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        return maEqMstrListDAO.findItTotalCount(maEqMstrCommonDTO, user);
    }
}
