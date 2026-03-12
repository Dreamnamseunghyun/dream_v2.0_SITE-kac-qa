package dream.asset.airport.service.spring;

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
import dream.asset.airport.dao.AssetAirportDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportDetailDTO;
import dream.asset.airport.form.AssetAirportDetailForm;
import dream.asset.airport.service.AssetAirportDetailService;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.doc.img.dao.MaDocImgDetailDAO;

/**
 * 공항현황 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: AssetAirportDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportDetailServiceTarget"
 * @spring.txbn id="assetAirportDetailService"
 * @spring.property name="assetAirportDetailDAO" ref="assetAirportDetailDAO"
 * @spring.property name="maDocImgDetailDAO" ref="maDocImgDetailDAO"
 */
public class AssetAirportDetailServiceImpl implements AssetAirportDetailService
{
    private AssetAirportDetailDAO assetAirportDetailDAO = null;
    private MaDocImgDetailDAO maDocImgDetailDAO = null;
    
    public MaDocImgDetailDAO getMaDocImgDetailDAO() {
		return maDocImgDetailDAO;
	}

	public void setMaDocImgDetailDAO(MaDocImgDetailDAO maDocImgDetailDAO) {
		this.maDocImgDetailDAO = maDocImgDetailDAO;
	}

	public AssetAirportDetailDAO getAssetAirportDetailDAO() {
		return assetAirportDetailDAO;
	}

	public void setAssetAirportDetailDAO(AssetAirportDetailDAO assetAirportDetailDAO) {
		this.assetAirportDetailDAO = assetAirportDetailDAO;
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
    
	public List findSlideImage(AssetAirportCommonDTO assetAirportCommonDTO, String compNo)
    {
        // TODO Auto-generated method stub
        return fileCopy(assetAirportCommonDTO.getAirportId(), "ARP");
    }
	
	public AssetAirportDetailForm findDetail(AssetAirportDetailForm assetAirportDetailForm,User user)throws Exception
    {
		AssetAirportCommonDTO assetAirportCommonDTO = assetAirportDetailForm.getAssetAirportCommonDTO();
		
		List resultList = fileCopy(assetAirportCommonDTO.getAirportId(), "ARP");
		
		AssetAirportDetailDTO assetAirportDetailDTO = assetAirportDetailDAO.findDetail(assetAirportCommonDTO.getAirportId(), user);
		
		assetAirportDetailDTO.setSlideFileList(resultList);
		
		assetAirportDetailForm.setAssetAirportDetailDTO(assetAirportDetailDTO);
		
        return assetAirportDetailForm;
    }
	
	public int insertDetail(AssetAirportDetailDTO assetAirportDetailDTO) throws Exception
    {   
		return assetAirportDetailDAO.insertDetail(assetAirportDetailDTO);
    }
	
	public int updateDetail(AssetAirportDetailDTO assetAirportDetailDTO, User user) throws Exception
    {        
		return assetAirportDetailDAO.updateDetail(assetAirportDetailDTO, user);
    }
}
