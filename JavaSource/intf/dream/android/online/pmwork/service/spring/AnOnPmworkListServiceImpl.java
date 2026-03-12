package intf.dream.android.online.pmwork.service.spring;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.struts.upload.FormFile;

import common.bean.MwareConfig;
import common.file.FileUploadUtil;
import common.file.MwareFile;
import common.util.CommonUtil;
import dream.doc.file.dao.MaDocLibDetailDAO;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.doc.file.dto.MaDocLibDetailDTO;
import intf.dream.android.offline.mainspection.dao.AnIfInspectionListDAO;
import intf.dream.android.offline.pmi.day.dao.AnIfPmiDayListDAO;
import intf.dream.android.offline.pmi.patrol.dao.AnIfPmiPatrolListDAO;
import intf.dream.android.offline.pmi.routine.dao.AnIfPmiRoutineListDAO;
import intf.dream.android.online.pmwork.dao.AnOnPmworkListDAO;
import intf.dream.android.online.pmwork.service.AnOnPmworkListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnPmworkListServiceTarget"
 * @spring.txbn id="anOnPmworkListService"
 * @spring.property name="anOnPmworkListDAO" ref="anOnPmworkListDAO"
 * @spring.property name="maDocLibDetailDAO" ref="maDocLibDetailDAO"
 * @spring.property name="anIfPmiDayListDAO" ref="anIfPmiDayListDAO"
 * @spring.property name="anIfPmiRoutineListDAO" ref="anIfPmiRoutineListDAO"
 * @spring.property name="anIfPmiPatrolListDAO" ref="anIfPmiPatrolListDAO"
 * @spring.property name="anIfInspectionListDAO" ref="anIfInspectionListDAO"
 */
public class AnOnPmworkListServiceImpl implements AnOnPmworkListService
{
    private AnOnPmworkListDAO anOnPmworkListDAO = null;
    private MaDocLibDetailDAO maDocLibDetailDAO = null;
    
    private AnIfPmiDayListDAO anIfPmiDayListDAO = null;
    
    private AnIfPmiRoutineListDAO anIfPmiRoutineListDAO = null;
    
    private AnIfPmiPatrolListDAO anIfPmiPatrolListDAO = null;

    private AnIfInspectionListDAO anIfInspectionListDAO = null;

    
    public AnIfInspectionListDAO getAnIfInspectionListDAO() {
		return anIfInspectionListDAO;
	}

	public void setAnIfInspectionListDAO(AnIfInspectionListDAO anIfInspectionListDAO) {
		this.anIfInspectionListDAO = anIfInspectionListDAO;
	}

	public AnIfPmiDayListDAO getAnIfPmiDayListDAO() {
		return anIfPmiDayListDAO;
	}

	public void setAnIfPmiDayListDAO(AnIfPmiDayListDAO anIfPmiDayListDAO) {
		this.anIfPmiDayListDAO = anIfPmiDayListDAO;
	}

	public AnIfPmiRoutineListDAO getAnIfPmiRoutineListDAO() {
		return anIfPmiRoutineListDAO;
	}

	public void setAnIfPmiRoutineListDAO(AnIfPmiRoutineListDAO anIfPmiRoutineListDAO) {
		this.anIfPmiRoutineListDAO = anIfPmiRoutineListDAO;
	}

	public AnIfPmiPatrolListDAO getAnIfPmiPatrolListDAO() {
		return anIfPmiPatrolListDAO;
	}

	public void setAnIfPmiPatrolListDAO(AnIfPmiPatrolListDAO anIfPmiPatrolListDAO) {
		this.anIfPmiPatrolListDAO = anIfPmiPatrolListDAO;
	}

	public MaDocLibDetailDAO getMaDocLibDetailDAO() {
		return maDocLibDetailDAO;
	}

	public void setMaDocLibDetailDAO(MaDocLibDetailDAO maDocLibDetailDAO) {
		this.maDocLibDetailDAO = maDocLibDetailDAO;
	}
	public AnOnPmworkListDAO getAnOnPmworkListDAO() {
		return anOnPmworkListDAO;
	}
	public void setAnOnPmworkListDAO(AnOnPmworkListDAO anOnPmworkListDAO) {
		this.anOnPmworkListDAO = anOnPmworkListDAO;
	}
	
	public List findPmworkList(Map map) throws Exception
	{      
		return anOnPmworkListDAO.findPmworkList(map);
	}
	public int deletePmwork(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.deleteWoCraft(map);
			anOnPmworkListDAO.deleteWoParts(map);
			anOnPmworkListDAO.deleteWoequip(map);
			anOnPmworkListDAO.deletePmwork(map);
		}
		return resultQty;
	}
	public int insertPmwork(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.insertPmwork(map);
			anOnPmworkListDAO.insertWoequip(map);
		}
		return resultQty;
	}
	public int updatePmwork(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.updatePmwork(map);
		}
		return resultQty;
	}

	
	public List findWoCraftList(Map map) throws Exception
	{      
		return anOnPmworkListDAO.findWoCraftList(map);
	}
	public int insertWoCraft(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.insertWoCraft(map);
		}
		return resultQty;
	}
	public int updateWoCraft(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.updateWoCraft(map);
		}
		return resultQty;
	}
	public int deleteWoCraft(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.deleteWoCraft(map);
		}
		return resultQty;
	}

	public List findWoPartsList(Map map) throws Exception
	{      
		return anOnPmworkListDAO.findWoPartsList(map);
	}
	public int insertWoParts(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.insertWoParts(map);
		}
		return resultQty;
	}
	public int updateWoParts(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.updateWoParts(map);
		}
		return resultQty;
	}
	public int deleteWoParts(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmworkListDAO.deleteWoParts(map);
		}
		return resultQty;
	}
	public List findStockQty(Map map) throws Exception
	{      
		return anOnPmworkListDAO.findStockQty(map);
	}
	

	public List findPhotoList(Map map) throws Exception
	{      
		
		map.put("COMP_NO", CommonUtil.convertString(map.get("compNo")));
		//일상점검 or 파트체인지 점검
        if("PM_DAY_POINT".equals(CommonUtil.convertString(map.get("objectType")))||"PM_PART_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
        	String objectId = anIfPmiDayListDAO.getInsdpoint(map);
        	if("".equals(objectId)){
        		objectId = anIfPmiDayListDAO.getNextSequence("SQAPMINSDPOINT_ID");
        	}
        	map.put("objectId",objectId);
        }else if("PM_ROUTINE_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
        	String objectId = anIfPmiRoutineListDAO.getInspoint(map);
        	if("".equals(objectId)){
        		objectId = anIfPmiRoutineListDAO.getNextSequence("SQAPMINSPOINT_ID");
        	}
        	map.put("objectId",objectId);
        }else if("PM_PATROL_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
        	String objectId = anIfPmiPatrolListDAO.getInsppoint(map);
        	if("".equals(objectId)){
        		objectId = anIfPmiPatrolListDAO.getNextSequence("SQAPMPTRLRSLTPOINT_ID");
        	}
        	map.put("objectId",objectId);
        }else if("PM_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
        	String objectId = anIfInspectionListDAO.getWopoint(map);
        	if("".equals(objectId)){
        		objectId = anIfInspectionListDAO.getNextSequence("SQAWOPOINT_ID");
        	}
        	map.put("objectId",objectId);
        }
		
		
		List list = anOnPmworkListDAO.findPhotoList(map);
		for(int i=0; i<list.size(); i++){
			Map listMap = (Map)list.get(i);
			
			String fileNo = String.valueOf(listMap.get("ID"));	//docdata_id
			String fileName = String.valueOf(listMap.get("FILE_NAME"));	//file_name
			String filePath = String.valueOf(listMap.get("FILE_PATH"));	//file_path
			
			String originFile = "";
			String targetFile = "";
			if(MwareConfig.osName.indexOf("LINUX") >=0){
				originFile = MwareConfig.getFileDir() + filePath + "/" + fileNo;
				targetFile = MwareConfig.getWebAppPath() + "dream/android/" + fileNo;
			}else{
				originFile = MwareConfig.getFileDir() + filePath + "\\" + fileNo;
				targetFile = MwareConfig.getWebAppPath() + "dream\\android\\" + fileNo;
			}
			try
	           {
					File f = new File(targetFile);
					if (!f.isFile()) {
						if(MwareConfig.osName.indexOf("LINUX") >=0){
							FileUploadUtil.fileCopy(originFile, targetFile, MwareConfig.getWebAppPath()+"dream/android/");
						}else{
							FileUploadUtil.fileCopy(originFile, targetFile, MwareConfig.getWebAppPath()+"dream\\android\\");
						}
						
					}
	           }catch (IOException e){}
			
		}
		
		return list;
	}
	
	public int deleteTempPhoto(List list) throws Exception
	{      
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			List tempList = anOnPmworkListDAO.findPhotoList(map);
			
			String fileNo = String.valueOf(map.get("ID"));	//docdata_id
			String fileName = String.valueOf(map.get("FILE_NAME"));	//file_name
			String filePath = String.valueOf(map.get("FILE_PATH"));	//file_path
			
			String originFile = "";
			String targetFile = "";
			File dirFile = null;
			if(MwareConfig.osName.indexOf("LINUX") >=0){
				originFile = MwareConfig.getFileDir() + filePath + "/" + fileNo;
				targetFile = MwareConfig.getWebAppPath() + "dream/android/" + fileNo;
				
				dirFile = new File(MwareConfig.getWebAppPath() + "dream/android/");
			}else{
				originFile = MwareConfig.getFileDir() + filePath + "\\" + fileNo;
				targetFile = MwareConfig.getWebAppPath() + "dream\\android\\" + fileNo;
				
				dirFile = new File(MwareConfig.getWebAppPath() + "dream\\android\\");
			}
			
	        File [] files = dirFile.listFiles();
	        
	        if(files == null) return 0;
	        
	        for (int i=0; i<files.length; i++)
	        {
	        	try
	            {
		        	files[i].delete();
	            }
	            catch(Exception ex)
	            {
	                ex.printStackTrace();
	            }
	        }
	        
		}
		return resultQty;
	}
	
	public int deleteTempPhotoOne(Map map) throws Exception
	{      
		int resultQty = 0;
		List tempList = anOnPmworkListDAO.findPhotoList(map);
		
		String fileNo = String.valueOf(map.get("ID"));	//docdata_id
		String fileName = String.valueOf(map.get("FILE_NAME"));	//file_name
		String filePath = String.valueOf(map.get("FILE_PATH"));	//file_path
		
		String originFile = "";
		String targetFile = "";
		
		File dirFile = null;
		
		if(MwareConfig.osName.indexOf("LINUX") >=0){
			originFile = MwareConfig.getFileDir() + filePath + "/" + fileNo;
			targetFile = MwareConfig.getWebAppPath() + "dream/android/" + fileNo;
			
			dirFile = new File(MwareConfig.getWebAppPath() + "dream/android/");
		}else{
			originFile = MwareConfig.getFileDir() + filePath + "\\" + fileNo;
			targetFile = MwareConfig.getWebAppPath() + "dream\\android\\" + fileNo;
			
			dirFile = new File(MwareConfig.getWebAppPath() + "dream\\android\\");
		}
		
        File [] files = dirFile.listFiles();
        
        if(files == null) return 0;
        
        for (int i=0; i<files.length; i++)
        {
        	try
            {
	        	files[i].delete();
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }
        }
		return resultQty;
	}
	
	public int insertPhoto(List list, FormFile[] fileList)  throws Exception
	{
		int result = 0;
		if (fileList == null||fileList[1] == null) return 0; // 안드로이드에서 1번에 담아서 보냄
		MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
        MaDocLibDetailDTO maDocLibDetailDTO = new MaDocLibDetailDTO();
		for(Object obj : list){
			Map map = (Map)obj;
			String docId = anOnPmworkListDAO.findDoc(map);
			
			Date date = new Date();
	        SimpleDateFormat ft = new SimpleDateFormat ("yyyyMM");
	        maDocLibDetailDTO.setCompNo(String.valueOf(map.get("compNo")));
	        map.put("COMP_NO", String.valueOf(map.get("compNo")));

			if("0".equals(docId)&&!"".equals(docId)){
				//새 헤더 생성
				//월별로 폴더를 만들어 저장한다.
		        String newDocId = String.valueOf(map.get("docId"));
		        
		        maDocLibDetailDTO.setDocId(newDocId);
		        maDocLibDetailDTO.setRegId(String.valueOf(map.get("regId")));
		        maDocLibDetailDTO.setDeptId(String.valueOf(map.get("deptId")));
		        maDocLibDetailDTO.setSecurGrade("3");
		        maDocLibDetailDTO.setDocCateg("DOC");
		        maDocLibCommonDTO.setObjectType(String.valueOf(map.get("objectType")));
		        maDocLibDetailDTO.setDescription(String.valueOf(map.get("woDesc")));
		        
		        maDocLibDetailDTO.setDocNo(newDocId);
		        
		        //일상점검 or 파트체인지 점검
		        if("PM_DAY_POINT".equals(CommonUtil.convertString(map.get("objectType")))||"PM_PART_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
		        	String objectId = anIfPmiDayListDAO.getInsdpoint(map);
		        	if("".equals(objectId)){
		        		objectId = anIfPmiDayListDAO.getNextSequence("SQAPMINSDPOINT_ID");
		        	}
		        	map.put("objectId",objectId);
		        }else if("PM_ROUTINE_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
		        	String objectId = anIfPmiRoutineListDAO.getInspoint(map);
		        	if("".equals(objectId)){
		        		objectId = anIfPmiRoutineListDAO.getNextSequence("SQAPMINSPOINT_ID");
		        	}
		        	map.put("objectId",objectId);
		        }else if("PM_PATROL_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
		        	String objectId = anIfPmiPatrolListDAO.getInsppoint(map);
		        	if("".equals(objectId)){
		        		objectId = anIfPmiPatrolListDAO.getNextSequence("SQAPMPTRLRSLTPOINT_ID");
		        	}
		        	map.put("objectId",objectId);
		        }else if("PM_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
		        	String objectId = anIfInspectionListDAO.getWopoint(map);
		        	if("".equals(objectId)){
		        		objectId = anIfInspectionListDAO.getNextSequence("SQAWOPOINT_ID");
		        	}
		        	map.put("objectId",objectId);
		        }
		        maDocLibCommonDTO.setObjectId(String.valueOf(map.get("objectId")));

		      //Header 생성
		        maDocLibDetailDAO.insertDetail(maDocLibCommonDTO, maDocLibDetailDTO);
		        maDocLibDetailDAO.insertObjDoc(maDocLibCommonDTO, maDocLibDetailDTO);
		      
			}else if(!"0".equals(docId)&&!"".equals(docId)){
				maDocLibDetailDTO.setDocId(docId);
			}
			
			//점검항목에서 올린 파일을 점검리스트에서도 볼 수 있도록 LIST ID로 데이터를 생성.
			//파일 1개를 서로 공유합니다. 어느쪽에서 지워도 두 곳에서 못봄.
			if("PM_ROUTINE_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
				maDocLibDetailDAO.insertHdrTempObjDoc(String.valueOf(map.get("compNo")), "PM_ROUTINE_LIST", CommonUtil.convertString(map.get("PMINSLIST_ID")), maDocLibDetailDTO.getDocId());
	        }else if("PM_DAY_POINT".equals(CommonUtil.convertString(map.get("objectType")))){
	        	maDocLibDetailDAO.insertHdrTempObjDoc(String.valueOf(map.get("compNo")), "PM_DAY_LIST", CommonUtil.convertString(map.get("PMINSDLIST_ID")), maDocLibDetailDTO.getDocId());
	        }
			
			//저장 경로 저장
	        String nfFilePath =  "";
	        if(MwareConfig.osName.indexOf("LINUX") >=0){
	        	nfFilePath =  maDocLibDetailDTO.getCompNo() + "/DOCUMENT/" + ft.format(date);
	        }else{
	        	nfFilePath =  maDocLibDetailDTO.getCompNo() + "\\DOCUMENT\\" + ft.format(date);
	        }
	        maDocLibDetailDTO.setNfFilePath(nfFilePath);
	        
	        for (int i=0; i < fileList.length; i++)
	        {
	            if (fileList[i] == null || "".equals(fileList[i].getFileName()))
	            {
	                continue;
	            }

	            //================================================================================
	            // 첨부파일을 upload 한다.
	            String docDataId = String.valueOf(map.get("docDataId"));   //저장된 파일 이름
	            maDocLibDetailDTO.setDocDataId(docDataId);
	            MwareFile mwareFile = FileUploadUtil.doFileUpload(fileList[i], 
	                    maDocLibDetailDTO.getDocDataId(), nfFilePath); //file, physicalName(저장될 이름), 저장될 폴더  
	            //================================================================================

	            result += maDocLibDetailDAO.insertFileInfo(mwareFile, maDocLibDetailDTO);
	        }
			
		}
		return result;
	}
	public int updatePhoto(List list, FormFile[] fileList)  throws Exception
	{
		int result = 0;
		if (fileList == null||fileList[1]==null) return 0; // 안드로이드에서 1번에 담아서 보냄
		
		MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
        MaDocLibDetailDTO maDocLibDetailDTO = new MaDocLibDetailDTO();
        
        Date date = new Date();
        SimpleDateFormat ft = new SimpleDateFormat ("yyyyMM");
        
		for(Object obj : list){
			Map map = (Map)obj;

			String docDataId = String.valueOf(map.get("docDataId"));
			maDocLibDetailDAO.deleteFileInfo(docDataId);
			deleteTempPhotoOne(map);
			
			String docId = String.valueOf(map.get("docId"));
			
	        maDocLibDetailDTO.setCompNo(String.valueOf(map.get("compNo")));
	        
	        maDocLibDetailDTO.setDocId(docId);
			
			//저장 경로 저장
	        String nfFilePath =  "";
	        if(MwareConfig.osName.indexOf("LINUX") >=0){
	        	nfFilePath =  maDocLibDetailDTO.getCompNo() + "/DOCUMENT/" + ft.format(date);
	        }else{
	        	nfFilePath =  maDocLibDetailDTO.getCompNo() + "\\DOCUMENT\\" + ft.format(date);
	        }
	        maDocLibDetailDTO.setNfFilePath(nfFilePath);
	        
	        for (int i=0; i < fileList.length; i++)
	        {
	            if (fileList[i] == null || "".equals(fileList[i].getFileName()))
	            {
	                continue;
	            }

	            //================================================================================
	            // 첨부파일을 upload 한다.
	            maDocLibDetailDTO.setDocDataId(docDataId);
	            MwareFile mwareFile = FileUploadUtil.doFileUpload(fileList[i], 
	                    maDocLibDetailDTO.getDocDataId(), nfFilePath); //file, physicalName(저장될 이름), 저장될 폴더  
	            //================================================================================

	            result += maDocLibDetailDAO.insertFileInfo(mwareFile, maDocLibDetailDTO);
	        }
			
		}
		return result;
	}
	public int deletePhoto(List list)  throws Exception
	{
		int resultQty = 0;

		for(Object obj : list){
			Map map = (Map)obj;
			String docDataId = String.valueOf(map.get("docDataId"));
			maDocLibDetailDAO.deleteFileInfo(docDataId);
			deleteTempPhotoOne(map);
		}
		return resultQty;
	}
}

