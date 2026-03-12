package dream.pers.priv.info.service.spring;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.file.FileUploadUtil;
import common.util.DateUtil;
import dream.doc.img.dao.MaDocImgDetailDAO;
import dream.pers.priv.info.dao.MaMyInfoDAO;
import dream.pers.priv.info.dto.MaMyInfoCommonDTO;
import dream.pers.priv.info.service.MaMyInfoService;

/**
 * 내정보 serviceimpl
 * @author kim21017
 * @version $Id: MaMyInfoServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMyInfoServiceTarget"
 * @spring.txbn id="maMyInfoService"
 * @spring.property name="maMyInfoDAO" ref="maMyInfoDAO"
 * @spring.property name="maDocImgDetailDAO" ref="maDocImgDetailDAO"
 */
public class MaMyInfoServiceImpl implements MaMyInfoService
{
    private MaMyInfoDAO maMyInfoDAO = null;
    private MaDocImgDetailDAO maDocImgDetailDAO = null;
    
    public MaDocImgDetailDAO getMaDocImgDetailDAO() {
		return maDocImgDetailDAO;
	}

	public void setMaDocImgDetailDAO(MaDocImgDetailDAO maDocImgDetailDAO) {
		this.maDocImgDetailDAO = maDocImgDetailDAO;
	}

	public MaMyInfoDAO getMaMyInfoDAO() {
		return maMyInfoDAO;
	}

	public void setMaMyInfoDAO(MaMyInfoDAO maMyInfoDAO) {
		this.maMyInfoDAO = maMyInfoDAO;
	}

	public MaMyInfoCommonDTO findDetail(MaMyInfoCommonDTO maMyInfoCommonDTO) throws Exception
    {      
		List resultList = fileCopy(maMyInfoCommonDTO.getUserId(), "USERID");
		
		MaMyInfoCommonDTO maMyInfoCommonDTOTemp = maMyInfoDAO.findDetail(maMyInfoCommonDTO);
		maMyInfoCommonDTOTemp.setSlideFileList(resultList);
		
        return maMyInfoCommonDTOTemp;
    }
	
	public int updateDetail(MaMyInfoCommonDTO maMyInfoCommonDTO) throws Exception
    {        
        return maMyInfoDAO.updateDetail(maMyInfoCommonDTO);
    }

	@Override
	public List findSlideImage(MaMyInfoCommonDTO maMyInfoCommonDTO, String compNo) {
		return fileCopy(maMyInfoCommonDTO.getUserId(), "USERID");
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
	           }catch (IOException e){
	        	   e.printStackTrace();
	           }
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
}

