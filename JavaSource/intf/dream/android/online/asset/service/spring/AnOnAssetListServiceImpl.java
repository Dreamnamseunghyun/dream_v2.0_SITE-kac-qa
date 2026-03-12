package intf.dream.android.online.asset.service.spring;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import common.bean.MwareConfig;
import common.file.FileUploadUtil;
import intf.dream.android.online.asset.dao.AnOnAssetListDAO;
import intf.dream.android.online.asset.service.AnOnAssetListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnAssetListServiceTarget"
 * @spring.txbn id="anOnAssetListService"
 * @spring.property name="anOnAssetListDAO" ref="anOnAssetListDAO"
 */
public class AnOnAssetListServiceImpl implements AnOnAssetListService
{
    private AnOnAssetListDAO anOnAssetListDAO = null;

	public AnOnAssetListDAO getAnOnAssetListDAO() {
		return anOnAssetListDAO;
	}
	public void setAnOnAssetListDAO(AnOnAssetListDAO anOnAssetListDAO) {
		this.anOnAssetListDAO = anOnAssetListDAO;
	}
	
	public List findAssetList(Map map) throws Exception
	{      
		return anOnAssetListDAO.findAssetList(map);
	}
	public List findAssetPartList(Map map) throws Exception
	{      
		return anOnAssetListDAO.findAssetPartList(map);
	}
	public List findAssetSpecList(Map map) throws Exception
	{      
		return anOnAssetListDAO.findAssetSpecList(map);
	}
	public List findDocumentList(Map map) throws Exception
	{      
		List list = anOnAssetListDAO.findDocumentList(map);
		
		return list;
	}
	public List fileCopyList(Map map) throws Exception
	{      
		List list = anOnAssetListDAO.findDocumentList(map);
		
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
	public List findWoHistList(Map map) throws Exception
	{      
		return anOnAssetListDAO.findWoHistList(map);
	}
}

