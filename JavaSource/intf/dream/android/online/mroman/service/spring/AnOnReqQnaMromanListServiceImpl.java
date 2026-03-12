package intf.dream.android.online.mroman.service.spring;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.file.FileUploadUtil;
import intf.dream.android.online.mroman.dao.AnOnReqQnaMromanListDAO;
import intf.dream.android.online.mroman.service.AnOnReqQnaMromanListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnReqQnaMromanListServiceTarget"
 * @spring.txbn id="anOnReqQnaMromanListService"
 * @spring.property name="anOnReqQnaMromanListDAO" ref="anOnReqQnaMromanListDAO"
 */
public class AnOnReqQnaMromanListServiceImpl implements AnOnReqQnaMromanListService
{
    private AnOnReqQnaMromanListDAO anOnReqQnaMromanListDAO = null;

	public AnOnReqQnaMromanListDAO getAnOnReqQnaMromanListDAO() {
		return anOnReqQnaMromanListDAO;
	}
	public void setAnOnReqQnaMromanListDAO(AnOnReqQnaMromanListDAO anOnReqQnaMromanListDAO) {
		this.anOnReqQnaMromanListDAO = anOnReqQnaMromanListDAO;
	}
	
	public List findReqQnaMromanList(Map map) throws Exception
	{      
		return anOnReqQnaMromanListDAO.findReqQnaMromanList(map);
	}
	
	public List findDocumentList(Map map) throws Exception
	{      
		List list = anOnReqQnaMromanListDAO.findDocumentList(map);
		
		return list;
	}
	
	public List fileCopyList(Map map) throws Exception
	{      
		List list = anOnReqQnaMromanListDAO.findDocumentList(map);
		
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
						FileUploadUtil.fileCopy(originFile, targetFile, MwareConfig.getWebAppPath()+"dream\\android\\");
					}
	           }catch (IOException e){}
			
		}
		
		return list;
	}
	
	
}

