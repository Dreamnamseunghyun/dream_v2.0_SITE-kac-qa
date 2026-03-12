package enhance.kac.fins.service.spring;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import enhance.kac.fins.dao.WorkFinsDetailDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;
import enhance.kac.fins.service.WorkFinsDetailService;

/**
 * 비행검사 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: WorkFinsDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsDetailServiceTarget"
 * @spring.txbn id="workFinsDetailService"
 * @spring.property name="workFinsDetailDAO" ref="workFinsDetailDAO"
  * @spring.property name="commRevService" ref="commRevService"
 */
public class WorkFinsDetailServiceImpl implements WorkFinsDetailService
{
    private WorkFinsDetailDAO workFinsDetailDAO = null;
    
    private CommRevService commRevService = null;
    
    
    public CommRevService getCommRevService() {
		return commRevService;
	}

	public void setCommRevService(CommRevService commRevService) {
		this.commRevService = commRevService;
	}

	public WorkFinsDetailDAO getWorkFinsDetailDAO() {
		return workFinsDetailDAO;
	}

	public void setWorkFinsDetailDAO(WorkFinsDetailDAO workFinsDetailDAO) {
		this.workFinsDetailDAO = workFinsDetailDAO;
	}

	public WorkFinsDetailDTO findDetail(WorkFinsCommonDTO workFinsCommonDTO, User user)throws Exception
    {
        return workFinsDetailDAO.findDetail(workFinsCommonDTO,user);
    }
	
	public int updateDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception
    {   
		WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
		workFinsCommonDTO.setFinslstId(workFinsDetailDTO.getFinslstId());
		workFinsCommonDTO.setCompNo(workFinsDetailDTO.getCompNo());
		
		WorkFinsDetailDTO oldDetailDTO = workFinsDetailDAO.findDetail(workFinsCommonDTO,new User());
		
		//검사예정일이 수정되면 검사예정일 수정일 항목을 오늘 날짜로 수정한다.
		if(!workFinsDetailDTO.getInsPlanDate().equals(CommonUtil.convertDate(oldDetailDTO.getInsPlanDate())))
		{
			workFinsDetailDTO.setPlanUpdateDate(DateUtil.getDate());
		}
		else workFinsDetailDTO.setPlanUpdateDate(oldDetailDTO.getPlanUpdateDate());
		
		
        return workFinsDetailDAO.updateDetail(workFinsDetailDTO);
    }
	public int confirmDetail(WorkFinsDetailDTO workFinsDetailDTO, User user) throws Exception
    {        
        return workFinsDetailDAO.confirmDetail(workFinsDetailDTO);
    }
	public int createDetail(WorkFinsDetailDTO workFinsDetailDTO, User user) throws Exception
    {        
        //비행점검 데이터의 설비와, 비행점검종류를 받는다.
		List equipList = workFinsDetailDAO.findEquipList(workFinsDetailDTO);

		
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
            String preInsDate     = (String)tempMap.get("PREINSDATE");   
            String posInsDate     = String.valueOf(tempMap.get("POSINSDATE"));
            String rsltInsDate     = String.valueOf(tempMap.get("RSLTINSDATE"));  
            
            //사전검사
            if(!"".equals(preInsDate)&&preInsDate!=null&&!"null".equals(preInsDate))
            {
            	initMakePm(workFinsDetailDTO,equipId,eqctgId,preInsDate,posInsDate,rsltInsDate,"FPREINS", user);            	
            }  
            //사후검사
            if(!"".equals(posInsDate)&&posInsDate!=null&&!"null".equals(posInsDate))
            {
            	initMakePm(workFinsDetailDTO,equipId,eqctgId,preInsDate,posInsDate,rsltInsDate,"FPOSINS", user);            	
            }  
            //결과레포트
            if(!"".equals(rsltInsDate)&&rsltInsDate!=null&&!"null".equals(rsltInsDate))
            {
            	initMakePm(workFinsDetailDTO,equipId,eqctgId,preInsDate,posInsDate,rsltInsDate,"FRSTINS", user);            	
            }  
        }
		
        return workFinsDetailDAO.createDetail(workFinsDetailDTO);
    }
	
	public String checkDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception
    {        
        return workFinsDetailDAO.checkDetail(workFinsDetailDTO);
    }
	public int insertDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception
    {        
        return workFinsDetailDAO.insertDetail(workFinsDetailDTO);
    }
	
	public void initMakePm(WorkFinsDetailDTO workFinsDetailDTO,String equipId,String eqctgId,String preInsDate,String posInsDate,String rsltInsDate,String workKind, User user) throws Exception
    {        
    	//내 비행검사와 매치되는 표줌점검의 표준점검번호를 받는다.
    	List stdList = workFinsDetailDAO.findStdList(workFinsDetailDTO,eqctgId ,workKind);
    	
    	Hashtable stdPathTable = new Hashtable();
        
        int stdListuSize = stdList.size();
        Map tempMap2 = null;
        

		CommRevForm commRevForm = new CommRevForm();
		
		String lastPmId = null;
   	 	String schedId = workFinsDetailDAO.getNextSequence("SQAPMEVENTSCHED_ID");
     // List 수만큼 반복한다.
   	 	System.out.println(stdListuSize+"사이즈");
        for (int j=0; j<stdListuSize; j++)
        {   System.out.println(j+"실행");
        	tempMap2 = (Map)stdList.get(j);
            
        	
            // 해당 row map 의 user_group 과 object_type 을 추출한다.
            String stwrkId = String.valueOf(tempMap2.get("STWRKID"));
             //매치되는 표준점검이 있는경우에만 예방작업 마스터 검색 실행
            if(!"".equals(stwrkId))
            {
            	 //예방점검마스터에서 내 섭리와 매치되는 pmId 를 받는다.
            	 String pmId = workFinsDetailDAO.findPmList(workFinsDetailDTO,equipId ,workKind);

                 
                 //예방점검이 없는경우 점검마스터 생성. 있는경우 수정을 실행
            	 //예방점검이 있기때문에 수정을 실행
                 if(!"".equals(pmId))
                 {
                	 String pmEquipId = workFinsDetailDAO.getNextSequence("SQAPMEQUIP_ID");
                	 workFinsDetailDAO.mergePmPointDetail(workFinsDetailDTO,pmId, stwrkId,workKind,pmEquipId, user);
                 }
                 //pmId가 없기때문에 새로 pm을 생성한다.
                 else
                 {
                	 pmId = workFinsDetailDAO.getNextSequence("SQAPM_ID");
                	 String pmEquipId = workFinsDetailDAO.getNextSequence("SQAPMEQUIP_ID");
                	 //workFinsDetailDAO.insertPmDetail(workFinsDetailDTO,pmId, equipId,workKind, user);
                	 workFinsDetailDAO.insertPmEquipDetail(workFinsDetailDTO,pmId, equipId,pmEquipId, user);
                	 workFinsDetailDAO.insertPmPointDetail(workFinsDetailDTO,pmId, stwrkId,pmEquipId, user);
                	 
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
                	 
            		 workFinsDetailDAO.updatePmDetail(workFinsDetailDTO,pmId, equipId,workKind, user);
                 }
                 

            	 
         	     workFinsDetailDAO.updateFinsEq(workFinsDetailDTO,pmId,workKind, schedId,equipId,user);
         	     
         	     lastPmId=pmId;
            }
            
        }
       
        if(stdListuSize>0)
        {
            workFinsDetailDAO.insertPmSchedDetail(workFinsDetailDTO,lastPmId, equipId,workKind,schedId,user);
            //스케쥴러 실행
           workFinsDetailDAO.createPmSchedule(workFinsDetailDTO,lastPmId, user);
           workFinsDetailDAO.createWorkOrder(workFinsDetailDTO,lastPmId, user);
        }
        //end for

        
    }
}
