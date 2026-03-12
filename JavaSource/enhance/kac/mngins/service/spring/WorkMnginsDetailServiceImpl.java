package enhance.kac.mngins.service.spring;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import enhance.kac.mngins.dao.WorkMnginsDetailDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;
import enhance.kac.mngins.service.WorkMnginsDetailService;

/**
 * 관리검사 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: WorkMnginsDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMnginsDetailServiceTarget"
 * @spring.txbn id="workMnginsDetailService"
 * @spring.property name="workMnginsDetailDAO" ref="workMnginsDetailDAO"
  * @spring.property name="commRevService" ref="commRevService"
 */
public class WorkMnginsDetailServiceImpl implements WorkMnginsDetailService
{
    private WorkMnginsDetailDAO workMnginsDetailDAO = null;
    
    private CommRevService commRevService = null;
    
    
    public CommRevService getCommRevService() {
		return commRevService;
	}

	public void setCommRevService(CommRevService commRevService) {
		this.commRevService = commRevService;
	}

	public WorkMnginsDetailDAO getWorkMnginsDetailDAO() {
		return workMnginsDetailDAO;
	}

	public void setWorkMnginsDetailDAO(WorkMnginsDetailDAO workMnginsDetailDAO) {
		this.workMnginsDetailDAO = workMnginsDetailDAO;
	}

	public WorkMnginsDetailDTO findDetail(WorkMnginsCommonDTO workMnginsCommonDTO, User user)throws Exception
    {
        return workMnginsDetailDAO.findDetail(workMnginsCommonDTO,user);
    }
	
	public int updateDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception
    {        
        return workMnginsDetailDAO.updateDetail(workMnginsDetailDTO);
    }
	public int confirmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, User user) throws Exception
    {        
        return workMnginsDetailDAO.confirmDetail(workMnginsDetailDTO);
    }
	public int createDetail(WorkMnginsDetailDTO workMnginsDetailDTO, User user) throws Exception
    {        
        //비행점검 데이터의 설비와, 비행점검종류를 받는다.
		List equipList = workMnginsDetailDAO.findEquipList(workMnginsDetailDTO);

		
        Hashtable menuPathTable = new Hashtable();
        
        int pageMenuSize = equipList.size();

        Map tempMap = null;
        
        // List 수만큼 반복한다.
        for (int i=0; i<pageMenuSize; i++)
        {
            tempMap = (Map)equipList.get(i);
            
            // 해당 row map 의 user_group 과 object_type 을 추출한다.
            String equipId = String.valueOf(tempMap.get("EQUIPID"));
            String eqctgId = String.valueOf(tempMap.get("EQCTGID"));
            String firInsDate     = (String)tempMap.get("FIRINSDATE");   
            String secInsDate     = String.valueOf(tempMap.get("SECINSDATE"));
            String perfInsDate     = String.valueOf(tempMap.get("PERFINSDATE"));  
            
            //사전검사
            if(!"".equals(firInsDate)&&firInsDate!=null&&!"null".equals(firInsDate))
            {
            	initMakePm(workMnginsDetailDTO,equipId,eqctgId,firInsDate,secInsDate,perfInsDate,"MNGFINS", user);            	
            }  
            //사후검사
            if(!"".equals(secInsDate)&&secInsDate!=null&&!"null".equals(secInsDate))
            {
            	initMakePm(workMnginsDetailDTO,equipId,eqctgId,firInsDate,secInsDate,perfInsDate,"MNGSINS", user);            	
            }  
            //결과레포트
            if(!"".equals(perfInsDate)&&perfInsDate!=null&&!"null".equals(perfInsDate))
            {
            	initMakePm(workMnginsDetailDTO,equipId,eqctgId,firInsDate,secInsDate,perfInsDate,"MNGPINS", user);            	
            }  
        }
		
        return workMnginsDetailDAO.createDetail(workMnginsDetailDTO);
    }
	
	public String checkDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception
    {        
        return workMnginsDetailDAO.checkDetail(workMnginsDetailDTO);
    }
	public int insertDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception
    {        
        return workMnginsDetailDAO.insertDetail(workMnginsDetailDTO);
    }
	
	public void initMakePm(WorkMnginsDetailDTO workMnginsDetailDTO,String equipId,String eqctgId,String firInsDate,String secInsDate,String perfInsDate,String workKind, User user) throws Exception
    {        
		   
    	//내 비행검사와 매치되는 표줌점검의 표준점검번호를 받는다.
    	List stdList = workMnginsDetailDAO.findStdList(workMnginsDetailDTO,eqctgId ,workKind);
    	
    	Hashtable stdPathTable = new Hashtable();
        
        int stdListuSize = stdList.size();
        Map tempMap2 = null;
        

		CommRevForm commRevForm = new CommRevForm();
		
		String lastPmId = null;
   	 	String schedId = workMnginsDetailDAO.getNextSequence("SQAPMEVENTSCHED_ID");
     // List 수만큼 반복한다.
        for (int j=0; j<stdListuSize; j++)
        {
        	tempMap2 = (Map)stdList.get(j);
            
        	
            // 해당 row map 의 user_group 과 object_type 을 추출한다.
            String stwrkId = String.valueOf(tempMap2.get("STWRKID"));
             //매치되는 표준점검이 있는경우에만 예방작업 마스터 검색 실행
            if(!"".equals(stwrkId))
            {
            	 //예방점검마스터에서 내 섭리와 매치되는 pmId 를 받는다.
            	 String pmId = workMnginsDetailDAO.findPmList(workMnginsDetailDTO,equipId ,workKind);
         
                 
                 //예방점검이 없는경우 점검마스터 생성. 있는경우 수정을 실행
            	 //예방점검이 있기때문에 수정을 실행
                 if(!"".equals(pmId))
                 {
                	 String pmEquipId = workMnginsDetailDAO.getNextSequence("SQAPMEQUIP_ID");
                	 workMnginsDetailDAO.mergePmPointDetail(workMnginsDetailDTO,pmId, stwrkId,workKind,pmEquipId, user);
                 }
                 //pmId가 없기때문에 새로 pm을 생성한다.
                 else
                 {
                	 pmId = workMnginsDetailDAO.getNextSequence("SQAPM_ID");
                	 String pmEquipId = workMnginsDetailDAO.getNextSequence("SQAPMEQUIP_ID");
                	 //workMnginsDetailDAO.insertPmDetail(workMnginsDetailDTO,pmId, equipId,workKind, user);
                	 workMnginsDetailDAO.insertPmEquipDetail(workMnginsDetailDTO,pmId, equipId,pmEquipId, user);
                	 workMnginsDetailDAO.insertPmPointDetail(workMnginsDetailDTO,pmId, stwrkId,pmEquipId, user);
                	 
                	 //리비전, TAPMLST  생성
                	 CommRevCommonDTO commRevCommonDTO= commRevForm.getCommRevCommonDTO();
                     commRevCommonDTO.setEnterBy(user.getUserId());
                     commRevCommonDTO.setCompNo(user.getCompNo());
                     commRevCommonDTO.setRevisionObjType("PMSTD");
            		
            		 commRevCommonDTO.setObjectId(pmId);
            		 commRevCommonDTO.setObjectNo(pmId);
            		 commRevCommonDTO.setRevisionStatusId("C");
            		 commRevCommonDTO.setRevisionType("C");
            		 commRevCommonDTO.setWrkDate(CommonUtil.convertDate(DateUtil.getDate()));
            		 commRevCommonDTO.setWrkEmpId(user.getEmpId());
            		 commRevService.insertRegislate(commRevForm, user);
                	 
            		 workMnginsDetailDAO.updatePmDetail(workMnginsDetailDTO,pmId, equipId,workKind, user);
                 }
                             	 
         	     
         	     lastPmId=pmId;
            }
            
        }
        if(stdListuSize>0)
        {
            workMnginsDetailDAO.insertPmSchedDetail(workMnginsDetailDTO,lastPmId, equipId,workKind,schedId,user);
            //스케쥴러 실행
           workMnginsDetailDAO.createPmSchedule(workMnginsDetailDTO,lastPmId, user);
           workMnginsDetailDAO.createWorkOrder(workMnginsDetailDTO,lastPmId, user);
           
           workMnginsDetailDAO.updateMnginsEq(workMnginsDetailDTO,lastPmId,workKind, schedId,equipId,user,firInsDate,secInsDate,perfInsDate);
        }
        //end for

        
    }
}