package dream.asset.list.service.spring;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.bean.User;
import common.file.FileUploadUtil;
import common.finder.valid.service.ValidationService;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.asset.list.dao.MaEqMstrDetailDAO;
import dream.asset.list.dto.MaEqBuildMstrDetailDTO;
import dream.asset.list.dto.MaEqDeviceMstrDetailDTO;
import dream.asset.list.dto.MaEqMoldMstrDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.dto.MaEqNaviMstrDetailDTO;
import dream.asset.list.dto.MaEqToolMstrDetailDTO;
import dream.asset.list.form.MaEqMstrDetailForm;
import dream.asset.list.service.MaEqMstrDetailService;
import dream.doc.img.dao.MaDocImgDetailDAO;
import dream.work.pm.std.dao.MaStdPointHdrDetailDAO;
import dream.work.pm.std.dto.MaStdPointHdrDetailDTO;

/**
 * 설비마스터 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaEqMstrDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrDetailServiceTarget"
 * @spring.txbn id="maEqMstrDetailService"
 * @spring.property name="maEqMstrDetailDAO" ref="maEqMstrDetailDAO"
 * @spring.property name="maDocImgDetailDAO" ref="maDocImgDetailDAO"
 * @spring.property name="maStdPointHdrDetailDAO" ref="maStdPointHdrDetailDAO"
 */
public class MaEqMstrDetailServiceImpl implements MaEqMstrDetailService
{
    private MaEqMstrDetailDAO maEqMstrDetailDAO = null;
    
    private MaDocImgDetailDAO maDocImgDetailDAO = null;
    
    private MaStdPointHdrDetailDAO maStdPointHdrDetailDAO = null;
    
    public MaDocImgDetailDAO getMaDocImgDetailDAO()
    {
        return maDocImgDetailDAO;
    }

    public void setMaDocImgDetailDAO(MaDocImgDetailDAO maDocImgDetailDAO)
    {
        this.maDocImgDetailDAO = maDocImgDetailDAO;
    }
    
    public void setMaStdPointHdrDetailDAO(MaStdPointHdrDetailDAO maStdPointHdrDetailDAO)
    {
        this.maStdPointHdrDetailDAO = maStdPointHdrDetailDAO;
    }

    public MaEqMstrDetailDAO getMaEqMstrDetailDAO() {
		return maEqMstrDetailDAO;
	}

	public void setMaEqMstrDetailDAO(MaEqMstrDetailDAO maEqMstrDetailDAO) {
		this.maEqMstrDetailDAO = maEqMstrDetailDAO;
	}

	public MaEqMstrDetailForm findDetail(MaEqMstrDetailForm maEqMstrDetailForm, User user)throws Exception
    {
		MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrDetailForm.getMaEqMstrCommonDTO();
		List resultList = fileCopy(maEqMstrCommonDTO.getEquipId(), "EQMSTR");
	      
        MaEqMstrDetailDTO maEqMstrDetailDTO =  maEqMstrDetailDAO.findDetail(maEqMstrCommonDTO.getEquipId(),user);
        
        maEqMstrDetailDTO.setSlideFileList(resultList);

		maEqMstrCommonDTO.setEquipDesc(maEqMstrDetailDTO.getEquipDesc());
        maEqMstrCommonDTO.setDeptId(maEqMstrDetailDTO.getDeptId());
        
        if("MD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	//금형 상세 부분
        	MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO = findMoldDetail(maEqMstrCommonDTO, user);
        	maEqMstrDetailForm.setMaEqMoldMstrDetailDTO(maEqMoldMstrDetailDTO);
        } 
        else if("TL".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	//계측기 상세 부분
        	MaEqToolMstrDetailDTO maEqToolMstrDetailDTO = findToolDetail(maEqMstrCommonDTO, user);
        	maEqMstrDetailForm.setMaEqToolMstrDetailDTO(maEqToolMstrDetailDTO);
        } 
        else if("BD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	//건물 상세 부분
        	MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO = findBuildDetail(maEqMstrCommonDTO, user);
        	maEqMstrDetailForm.setMaEqBuildMstrDetailDTO(maEqBuildMstrDetailDTO);
        }
        else if("PT".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	//건물 상세 부분
        	MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO = findDeviceDetail(maEqMstrCommonDTO, user);
        	maEqMstrDetailForm.setMaEqDeviceMstrDetailDTO(maEqDeviceMstrDetailDTO);
        }
        else if("AS".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	//항행시설설비 상세 부분
        	MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO = findNaviDetail(maEqMstrCommonDTO, user);
        	maEqMstrDetailForm.setMaEqNaviMstrDetailDTO(maEqNaviMstrDetailDTO);
        }
        
        maEqMstrDetailForm.setMaEqMstrDetailDTO(maEqMstrDetailDTO);
        
        return maEqMstrDetailForm;
    }
	
	private MaEqNaviMstrDetailDTO findNaviDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) 
	{
		MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO =  maEqMstrDetailDAO.findNaviDetail(maEqMstrCommonDTO.getEquipId(),user);
        
        return maEqNaviMstrDetailDTO;
	}

	public MaEqMoldMstrDetailDTO findMoldDetail(MaEqMstrCommonDTO maEqmstrCommonDTO, User user)throws Exception
    {
	    MaEqMoldMstrDetailDTO MaEqMoldMstrDetailDTO =  maEqMstrDetailDAO.findMoldDetail(maEqmstrCommonDTO.getEquipId(),user);
        
        return MaEqMoldMstrDetailDTO;
    }
	public MaEqToolMstrDetailDTO findToolDetail(MaEqMstrCommonDTO maEqmstrCommonDTO, User user)throws Exception
    {
	    MaEqToolMstrDetailDTO maEqToolMstrDetailDTO =  maEqMstrDetailDAO.findToolDetail(maEqmstrCommonDTO.getEquipId(),user);
        
        return maEqToolMstrDetailDTO;
    }
	public MaEqBuildMstrDetailDTO findBuildDetail(MaEqMstrCommonDTO maEqmstrCommonDTO, User user)throws Exception
    {
		MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO =  maEqMstrDetailDAO.findBuildDetail(maEqmstrCommonDTO.getEquipId(),user);
        
        return maEqBuildMstrDetailDTO;
    }
	
	public int insertDetail(MaEqMstrDetailForm maEqMstrDetailForm, User loginUser) throws Exception
    {   
        
	    MaEqMstrDetailDTO     maEqMstrDetailDTO     = maEqMstrDetailForm.getMaEqMstrDetailDTO();
        MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO = maEqMstrDetailForm.getMaEqMoldMstrDetailDTO();
        MaEqToolMstrDetailDTO maEqToolMstrDetailDTO = maEqMstrDetailForm.getMaEqToolMstrDetailDTO();
        MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO = maEqMstrDetailForm.getMaEqBuildMstrDetailDTO();
        MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO = maEqMstrDetailForm.getMaEqDeviceMstrDetailDTO();
        MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO = maEqMstrDetailForm.getMaEqNaviMstrDetailDTO();
        MaEqMstrCommonDTO     maEqMstrCommonDTO     = maEqMstrDetailForm.getMaEqMstrCommonDTO();
        
        maEqMstrDetailDTO.setEnterBy(loginUser.getUserId());
        maEqMstrDetailDTO.setCompNo(loginUser.getCompNo());
        
        maEqMstrDetailDTO.setPlant(maEqMstrDetailDAO.findEqPlant(maEqMstrDetailDTO));
        maEqMstrDetailDAO.insertDetail(maEqMstrDetailDTO);
        maEqMstrDetailDAO.insertEqAsmb(maEqMstrDetailDTO);
        maEqMstrDetailDAO.insertEqPart(maEqMstrDetailDTO);
        
        MaStdPointHdrDetailDTO makeMaStdPointHdrDetailDTO = this.makeMaStdPointHdrDetailDTO(maEqMstrDetailDTO, loginUser);
        maStdPointHdrDetailDAO.insertDetail(makeMaStdPointHdrDetailDTO, loginUser);
        
        if("MD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 금형
            insertMoldDetail(maEqMstrDetailDTO, maEqMoldMstrDetailDTO,loginUser);
        } 
        else if("TL".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 계측기
            insertToolDetail(maEqMstrDetailDTO, maEqToolMstrDetailDTO,loginUser);
        }
        else if("BD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 건물
            insertBuildDetail(maEqMstrDetailDTO, maEqBuildMstrDetailDTO,loginUser);
       }
        else if("PT".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 자재
            insertDeviceDetail(maEqMstrDetailDTO, maEqDeviceMstrDetailDTO,loginUser);
        }
        else if("AS".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	insertNaviDetail(maEqMstrDetailDTO, maEqNaviMstrDetailDTO,loginUser);
        }
        
       
        maEqMstrDetailDAO.insertEqHist(maEqMstrDetailDTO);
        maEqMstrDetailDAO.SP_IF_UPD_TXEQUIPMENT(maEqMstrDetailDTO.getEquipId(),loginUser);
        return 0;
    }
	
	public MaStdPointHdrDetailDTO makeMaStdPointHdrDetailDTO(MaEqMstrDetailDTO maEqMstrDetailDTO,User loginUser) {
        ValidationService validationService = (ValidationService)CommonUtil.getBean("validationService");
        String stWrkId = validationService.findNextVal("SQASTWRK_ID");
        
		MaStdPointHdrDetailDTO maStdPointHdrDetailDTO = new MaStdPointHdrDetailDTO();
        maStdPointHdrDetailDTO.setCompNo(loginUser.getCompNo());
        maStdPointHdrDetailDTO.setStWrkId(stWrkId);
        maStdPointHdrDetailDTO.setStWrkNo(stWrkId);
        maStdPointHdrDetailDTO.setStWrkDesc(maEqMstrDetailDTO.getManualTitle());
        maStdPointHdrDetailDTO.setEqCtgId(maEqMstrDetailDTO.getEqCtgId());
        maStdPointHdrDetailDTO.setManualTitle(maEqMstrDetailDTO.getManualTitle());
        maStdPointHdrDetailDTO.setManualInitDate(maEqMstrDetailDTO.getManualInitDate());
        maStdPointHdrDetailDTO.setEquipId(maEqMstrDetailDTO.getEquipId());
		
        return maStdPointHdrDetailDTO;
	}
	
	
	private void insertNaviDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO,User loginUser) {
		maEqMstrDetailDAO.mergeNaviDetail(maEqMstrDetailDTO, maEqNaviMstrDetailDTO, loginUser);
	}

	public int insertMoldDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO, User loginUser) throws Exception
	{   
		maEqMstrDetailDAO.mergeMoldDetail(maEqMstrDetailDTO, maEqMoldMstrDetailDTO, loginUser);
		return 0;
	}
	
	
	public int insertToolDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqToolMstrDetailDTO maEqToolMstrDetailDTO, User loginUser) throws Exception
	{   
		maEqMstrDetailDAO.mergeToolDetail(maEqMstrDetailDTO, maEqToolMstrDetailDTO, loginUser);
		return 0;
	}
	
	
	public int insertBuildDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO, User loginUser) throws Exception
	{   
		maEqMstrDetailDAO.mergeBuildDetail(maEqMstrDetailDTO, maEqBuildMstrDetailDTO, loginUser);
		return 0;
	}
	
	
	public int updateDetail(MaEqMstrDetailForm maEqMstrDetailForm, User loginUser) throws Exception
    {
	    MaEqMstrDetailDTO maEqMstrDetailDTO        = maEqMstrDetailForm.getMaEqMstrDetailDTO();
        MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO = maEqMstrDetailForm.getMaEqMoldMstrDetailDTO();
        MaEqToolMstrDetailDTO maEqToolMstrDetailDTO = maEqMstrDetailForm.getMaEqToolMstrDetailDTO();
        MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO = maEqMstrDetailForm.getMaEqBuildMstrDetailDTO();
        MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO = maEqMstrDetailForm.getMaEqDeviceMstrDetailDTO();
        MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO = maEqMstrDetailForm.getMaEqNaviMstrDetailDTO();
        MaEqMstrCommonDTO     maEqMstrCommonDTO     = maEqMstrDetailForm.getMaEqMstrCommonDTO();
        
        maEqMstrDetailDTO.setEnterBy(loginUser.getUserId());
        maEqMstrDetailDTO.setCompNo(loginUser.getCompNo());
        
        maEqMstrDetailDTO.setPlant(maEqMstrDetailDAO.findEqPlant(maEqMstrDetailDTO));
        
        maEqMstrDetailDAO.updateDetail(maEqMstrDetailDTO);
        maEqMstrDetailDAO.updateEqAsmb(maEqMstrDetailDTO);
        maEqMstrDetailDAO.updateEqPart(maEqMstrDetailDTO);
        // 시설의 위치변경 시 해당 시설로 만들어진 점검(TAPMLST) 및 작업(TAWORKORDER)에 위치 ID 업데이트. By hankyul(20181113)
        maEqMstrDetailDAO.updatePmLst(maEqMstrDetailDTO);
        maEqMstrDetailDAO.updatePmEquip(maEqMstrDetailDTO);
        maEqMstrDetailDAO.updateWkor(maEqMstrDetailDTO);
        
        MaStdPointHdrDetailDTO makeMaStdPointHdrDetailDTO = new MaStdPointHdrDetailDTO();
        makeMaStdPointHdrDetailDTO.setManualInitDate(maEqMstrDetailDTO.getManualInitDate());
        makeMaStdPointHdrDetailDTO.setManualTitle(maEqMstrDetailDTO.getManualTitle());
        makeMaStdPointHdrDetailDTO.setEquipId(maEqMstrDetailDTO.getEquipId());
        String stwrkId = maStdPointHdrDetailDAO.findStWrkId(makeMaStdPointHdrDetailDTO,loginUser);
        if(!CommonUtil.isNullCheck(stwrkId)) {
        	makeMaStdPointHdrDetailDTO.setStWrkId(stwrkId);
        	maStdPointHdrDetailDAO.updateDetail(makeMaStdPointHdrDetailDTO, loginUser);
        }else {        
        	makeMaStdPointHdrDetailDTO = this.makeMaStdPointHdrDetailDTO(maEqMstrDetailDTO, loginUser);
            maStdPointHdrDetailDAO.insertDetail(makeMaStdPointHdrDetailDTO, loginUser);
        }
        
        
        if("MD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 금형
            updateMoldDetail(maEqMstrDetailDTO, maEqMoldMstrDetailDTO,loginUser);
        }
        else if("TL".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 계측기
            updateToolDetail(maEqMstrDetailDTO, maEqToolMstrDetailDTO,loginUser);
        }
        else if("BD".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 건물
            updateBuildDetail(maEqMstrDetailDTO, maEqBuildMstrDetailDTO,loginUser);
        }
        else if("PT".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null){
            // 자재
            updateDeviceDetail(maEqMstrDetailDTO, maEqDeviceMstrDetailDTO,loginUser);
        }
        else if("AS".equals(maEqMstrCommonDTO.getSelectedEqCtgTypeId())&&maEqMstrCommonDTO.getSelectedEqCtgTypeId()!=null)
        {
        	updateNaviDetail(maEqMstrDetailDTO, maEqNaviMstrDetailDTO,loginUser);
        }
        
	    //불용설비, 예비설비 또는  폐기설비로 변경 시
		if("S".equals(maEqMstrDetailDTO.getEqStatusId())||"D".equals(maEqMstrDetailDTO.getEqStatusId())||"X".equals(maEqMstrDetailDTO.getEqStatusId())){
			//폐기일때 예방작업일정을 전체 삭제해야 함.
			maEqMstrDetailDAO.updatePmActive(maEqMstrDetailDTO);
			
			maEqMstrDetailDAO.deletePmInsPoint(maEqMstrDetailDTO);
			maEqMstrDetailDAO.deletePmInsDPoint(maEqMstrDetailDTO);
			
			maEqMstrDetailDAO.deletePmInsList(maEqMstrDetailDTO);
			maEqMstrDetailDAO.deletePmInsDList(maEqMstrDetailDTO);

			maEqMstrDetailDAO.deletePmSched(maEqMstrDetailDTO);
			maEqMstrDetailDAO.deletePmInsSched(maEqMstrDetailDTO);
			maEqMstrDetailDAO.deletePmInsDSched(maEqMstrDetailDTO);
		}
		
		//관리자(정,부)를 변경시 해당 시설위치의 현장레벨 아래는 모두 같은 관리자로 변경
		//해당 시설위치의 현장아래의 모든 시설 업데이트
		if(!"".equals(maEqMstrDetailDTO.getEqLocId()) && maEqMstrDetailDTO.getEqLocId() != null)
		{
		    String eqlocLvl = maEqMstrDetailDAO.findEqLocLvl(maEqMstrDetailDTO);
		    if("4".equals(eqlocLvl) || "5".equals(eqlocLvl))
		    {
		        maEqMstrDetailDAO.updateEqMngUser(maEqMstrDetailDTO);
		    }
		}
        
		maEqMstrDetailDAO.insertEqHist(maEqMstrDetailDTO);
		maEqMstrDetailDAO.SP_IF_UPD_TXEQUIPMENT(maEqMstrDetailDTO.getEquipId(), loginUser);
        
        return 0;
    }
   
	private void updateNaviDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO,
			User loginUser) {
		maEqMstrDetailDAO.mergeNaviDetail(maEqMstrDetailDTO, maEqNaviMstrDetailDTO, loginUser);
	}

	public int updateMoldDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO, User loginUser) throws Exception
	{
		maEqMstrDetailDAO.mergeMoldDetail(maEqMstrDetailDTO, maEqMoldMstrDetailDTO, loginUser);
		return 0;
	}
	
	public int updateToolDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqToolMstrDetailDTO maEqToolMstrDetailDTO, User loginUser) throws Exception
	{
		maEqMstrDetailDAO.mergeToolDetail(maEqMstrDetailDTO, maEqToolMstrDetailDTO, loginUser);
		return 0;
	}
	
	public int updateBuildDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO, User loginUser) throws Exception
	{
		maEqMstrDetailDAO.mergeBuildDetail(maEqMstrDetailDTO, maEqBuildMstrDetailDTO, loginUser);
		return 0;
	}
	
	public List fileCopy(String objectId, String objectType)
    {
       List imgList = maDocImgDetailDAO.getImgFileList(objectId, objectType);

       for(int i = 0; imgList.size() > i ; i++)
       {
           Map map = (Map)imgList.get(i);
           
           String fileNo = String.valueOf(map.get("IMGDATA_ID"));
           String fileName = String.valueOf(map.get("FILE_NAME"));
           String filePath = String.valueOf(map.get("NFFILEPATH"));
           
           String originFile = MwareConfig.getFileDir() + filePath + "\\" + fileNo;
           String targetFile = MwareConfig.getWebAppPath()+"dream\\imgSlide\\" + fileName;
           
           try
           {
               FileUploadUtil.fileCopy(originFile, targetFile, MwareConfig.getWebAppPath()+"dream\\imgSlide\\");
           }catch (IOException e){}
       }


        // file 복사
        
        deleteTempResultFiles();
        
        return imgList;
    }
    
    public void deleteTempResultFiles()
    {
        //=======================================================
        // 임시 파일 dir 에 모든 파일 을 삭제한다.
        File dirFile = new File(MwareConfig.getWebAppPath()+"dream\\imgSlide\\");
        File [] files = dirFile.listFiles();
        
        if(files == null) return;
        
        for (int i=0; i<files.length; i++)
        {
            // 일자가 오늘날짜 이전에 생성된것들은 모두 삭제한다.
            long fileDateLong = files[i].lastModified();
            Date fileDate = new Date(fileDateLong);

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
            
            // 파일 수정일자
            String madeDate = dateFormat.format(fileDate);
            
            // 현재일자
            String currentDate = DateUtil.getDateTime("yyyyMMdd");
            
            try
            {
                // 파일생성일자 < 현재일자 라면 삭제한다.
                if (DateUtil.compareDate(madeDate, null, "<", currentDate, null))
                {
                    files[i].delete();
                }
            }
            catch(Exception ex)
            {
                ex.printStackTrace();                
            }
        }
    }
    
    public List findSlideImage(MaEqMstrCommonDTO maEqMstrCommonDTO, String compNo)
    {
        // TODO Auto-generated method stub
        return fileCopy(maEqMstrCommonDTO.getEquipId(), "EQMSTR");
    }
    

	public List getReportView(MaEqMstrDetailDTO maEqMstrDetailDTO,User user) {
		Map<String, Object> reportMap = null;
		List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
		
		List detailList = maEqMstrDetailDAO.findReportEquipDetail(maEqMstrDetailDTO, user);
     	reportMap = (Map)detailList.get(0);
     	reportMap.put("EQPART_LIST", maEqMstrDetailDAO.findReportWoPartDetail(maEqMstrDetailDTO));
     	reportMap.put("REP_LIST", maEqMstrDetailDAO.findReportWoRepDetail(maEqMstrDetailDTO));
//     	reportMap.put("OIL_LIST", maEqMstrDetailDAO.findReportWoOilDetail(maEqMstrDetailDTO));
     	reportMap.put("IMG_LIST", maEqMstrDetailDAO.findReportWoImgDetail(maEqMstrDetailDTO.getEquipId(), "EQMSTR"));
        
     	reportList.add((Map)reportMap);

     	return reportList;
	}

	public MaEqDeviceMstrDetailDTO findDeviceDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) 
	{
		return maEqMstrDetailDAO.findDeviceDetail(maEqMstrCommonDTO ,user);
        
	}

	public void insertDeviceDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO,
			User loginUser) {
		maEqMstrDetailDAO.mergeDeviceDetail(maEqMstrDetailDTO, maEqDeviceMstrDetailDTO, loginUser);
		
	}

	public void updateDeviceDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO,
			User loginUser) {
		maEqMstrDetailDAO.mergeDeviceDetail(maEqMstrDetailDTO, maEqDeviceMstrDetailDTO, loginUser);
		
	}
	
	public int completeDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		
		maEqMstrDetailDAO.updateRevisionHist(maEqMstrCommonDTO, maEqMstrDetailDTO, user);
		
		if("W".equals(maEqMstrDetailDTO.getRevisionStatusId())){
			//제정중
			
		}else if("P".equals(maEqMstrDetailDTO.getRevisionStatusId())){
			//개정중
			maEqMstrDetailDAO.updateBeforeIsLastVersion(maEqMstrCommonDTO, maEqMstrDetailDTO, user);
		}
		
		maEqMstrDetailDAO.updateIsLastVersion(maEqMstrCommonDTO, maEqMstrDetailDTO, user);
		
		return 0;
	}

	@Override
	public String reloadDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception {
		
		return maEqMstrDetailDAO.reloadDetail(maEqMstrCommonDTO.getEquipId(), user);
	}
}
