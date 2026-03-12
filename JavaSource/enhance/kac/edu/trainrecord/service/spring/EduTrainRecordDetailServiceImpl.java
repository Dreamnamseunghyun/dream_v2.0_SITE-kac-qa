package enhance.kac.edu.trainrecord.service.spring;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.bean.User;
import common.file.FileUploadUtil;
import common.util.DateUtil;
import dream.doc.img.dao.MaDocImgDetailDAO;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;
import enhance.kac.edu.trainrecord.service.EduTrainRecordDetailService;

/**
 * 교육훈련기록부 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordDetailServiceTarget"
 * @spring.txbn id="eduTrainRecordDetailService"
 * @spring.property name="eduTrainRecordDetailDAO" ref="eduTrainRecordDetailDAO"
 * @spring.property name="maDocImgDetailDAO" ref="maDocImgDetailDAO"
 * 
 */
public class EduTrainRecordDetailServiceImpl implements EduTrainRecordDetailService
{
    //교육훈련기록부 DAO
    private EduTrainRecordDetailDAO eduTrainRecordDetailDAO=null;
    private MaDocImgDetailDAO maDocImgDetailDAO = null;
    
    public MaDocImgDetailDAO getMaDocImgDetailDAO() {
		return maDocImgDetailDAO;
	}

	public void setMaDocImgDetailDAO(MaDocImgDetailDAO maDocImgDetailDAO) {
		this.maDocImgDetailDAO = maDocImgDetailDAO;
	}

	public EduTrainRecordDetailDAO getEduTrainRecordDetailDAO()
    {
        return eduTrainRecordDetailDAO;
    }

    public void setEduTrainRecordDetailDAO(EduTrainRecordDetailDAO eduTrainRecordDetailDAO)
    {
        this.eduTrainRecordDetailDAO = eduTrainRecordDetailDAO;
    }

    public EduTrainRecordDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user) throws Exception
    {
        return eduTrainRecordDetailDAO.findDetail(eduTrainRecordCommonDTO, user);
    }
    
    public String imgFileCopy(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user) throws Exception
    {
    	String userId = eduTrainRecordDetailDAO.findUserId(eduTrainRecordCommonDTO, user);
    	
    	return fileCopy(userId, "USERID");
    }
    
	public String fileCopy(String objectId, String objectType)
	{
		List imgList = maDocImgDetailDAO.getImgFileList(objectId, objectType);
		
		String fileURL = "";
		
		for(int i = 0; imgList.size() > i ; i++)
		{
			Map map = (Map)imgList.get(i);
	       
			String fileNo = String.valueOf(map.get("IMGDATA_ID"));
			String fileName = String.valueOf(map.get("FILE_NAME"));
			String filePath = String.valueOf(map.get("NFFILEPATH"));
	       
			String originFile = MwareConfig.getFileDir() + filePath + "\\" + fileNo;
			String targetFile = MwareConfig.getWebAppPath()+"dream\\imgSlide\\" + fileName;
			
			fileURL="http://"+MwareConfig.getServerName()+":"+MwareConfig.getServerPort()+MwareConfig.getContextPath()+"/dream/imgSlide/"+fileName;
	       
			try
			{
				FileUploadUtil.fileCopy(originFile, targetFile, MwareConfig.getWebAppPath()+"dream\\imgSlide\\");
			}catch (IOException e){
				e.printStackTrace();
			}
		}
		// file 복사
		deleteTempResultFiles();	        
		
		return fileURL;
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
}
