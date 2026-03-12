package intf.enhance.dymos.pda.madoclib.service.spring;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.struts.upload.FormFile;

import common.bean.User;
import common.file.FileUploadUtil;
import common.file.MwareFile;
import common.finder.valid.dao.ValidationDAO;
import intf.enhance.dymos.pda.madoclib.dao.IfDocLibListDAO;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;
import intf.enhance.dymos.pda.madoclib.service.IfDocLibListService;
import dream.doc.file.dao.MaDocLibDetailDAO;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.doc.file.dto.MaDocLibDetailDTO;


/**
 * 첨부파일 - 목록 serviceimpl
 * @author jung7126
 * @version $Id: IfDocLibListServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="ifDocLibListServiceTarget"
 * @spring.txbn id="ifDocLibListService"
 * @spring.property name="ifDocLibListDAO" ref="ifDocLibListDAO"
 * @spring.property name="maDocLibDetailDAO" ref="maDocLibDetailDAO"
 * @spring.property name="validationDAO" ref="validationDAO"
 */
public class IfDocLibListServiceImpl implements IfDocLibListService
{
    private IfDocLibListDAO ifDocLibListDAO = null;

    private MaDocLibDetailDAO maDocLibDetailDAO = null;
    
    private ValidationDAO validationDAO = null;
    
    
    public MaDocLibDetailDAO getMaDocLibDetailDAO()
    {
        return maDocLibDetailDAO;
    }

    public void setMaDocLibDetailDAO(MaDocLibDetailDAO maDocLibDetailDAO)
    {
        this.maDocLibDetailDAO = maDocLibDetailDAO;
    }

    public ValidationDAO getValidationDAO()
    {
        return validationDAO;
    }

    public void setValidationDAO(ValidationDAO validationDAO)
    {
        this.validationDAO = validationDAO;
    }

    public IfDocLibListDAO getIfDocLibListDAO() {
		return ifDocLibListDAO;
	}

	public void setIfDocLibListDAO(IfDocLibListDAO ifDocLibListDAO) {
		this.ifDocLibListDAO = ifDocLibListDAO;
	}

	public List findList(IfDocLibCommonDTO ifDocLibCommonDTO, User user)
    {      
        return ifDocLibListDAO.findList(ifDocLibCommonDTO,user);
    }
	
	public int deleteList(String[] deleteRows, IfDocLibCommonDTO ifDocLibCommonDTO, User user) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                //첨부문서 메뉴에서 삭제시...
                if(ifDocLibCommonDTO.getObjectId() == "")
                {
                    result = result + ifDocLibListDAO.deleteDoc(id);   //문서분류 (문서) 삭제
                    List fileList = validationDAO.findFileAttach(id, "", user); //File 삭제
                    for(int i = 0; fileList.size() > i ; i++)
                    {
                        Map map = (Map)fileList.get(i);
                        
                        String docdataId = String.valueOf(map.get("DOCDATA_ID"));
                        String nfPath = String.valueOf(map.get("NFFILEPATH"));
                        
                        FileUploadUtil.deleteFile(nfPath, docdataId);
                    }
                    result = result + ifDocLibListDAO.deleteDocData(id); //문서파일 (첨부파일) 정보 삭제
                    result = result + ifDocLibListDAO.deleteObjDoc(id, "", "");  //문서연결정보 (링크) 삭제
                }
                else
                {
                    result = result + ifDocLibListDAO.deleteObjDoc(id, ifDocLibCommonDTO.getObjectId(), ifDocLibCommonDTO.getObjectType());  //문서연결정보 (링크)
                }
            }
        
        return result;
    }

    public int uploadFiles(Map map, FormFile[] fileList) throws FileNotFoundException, IOException
    {
        int result = 0;
        
        if (fileList == null) return 0;
        //월별로 폴더를 만들어 저장한다.
        Date date = new Date();
        SimpleDateFormat ft = new SimpleDateFormat ("yyyyMM");
        
        
        String docId = maDocLibDetailDAO.getNextSequence("SQADOC_ID");
        //objectType (IMG, DOC) 에 따라 두가지 타입으로 저장 필요.
        MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
        MaDocLibDetailDTO maDocLibDetailDTO = new MaDocLibDetailDTO();
        maDocLibDetailDTO.setCompNo(String.valueOf(map.get("compNo")));
        maDocLibDetailDTO.setDocId(docId);
        maDocLibDetailDTO.setRegId(String.valueOf(map.get("empNo")));
        maDocLibDetailDTO.setSecurGrade("3");
        maDocLibDetailDTO.setDocCateg("DOC");
        maDocLibCommonDTO.setObjectType(String.valueOf(map.get("ifType")));
        
        //새로 생성된 Work Order의 첨부파일은 wkorId 조회후 입력
        if("Y".equals(String.valueOf(map.get("mobinsYn"))))
        {
            String[] objectIDArr = maDocLibDetailDAO.getWkorId(String.valueOf(map.get("objectId")));
            map.put("objectId", objectIDArr[0]);
            maDocLibDetailDTO.setDescription(objectIDArr[1]);
        }
        else //제목 조회
        {
            String[] objectIDArr = maDocLibDetailDAO.getWkorDesc(String.valueOf(map.get("objectId")));
            maDocLibDetailDTO.setDescription(objectIDArr[1]);
        }
        
        maDocLibDetailDTO.setDocNo(String.valueOf(map.get("objectId")));
        maDocLibCommonDTO.setObjectId(String.valueOf(map.get("objectId")));
        
        //Header 생성
        maDocLibDetailDAO.insertDetail(maDocLibCommonDTO, maDocLibDetailDTO);
        
        maDocLibDetailDAO.insertObjDoc(maDocLibCommonDTO, maDocLibDetailDTO);
        
        //저장 경로 저장
        String nfFilePath =  maDocLibDetailDTO.getCompNo() + "\\DOCUMENT\\" + ft.format(date);   //D:\mware_data\file\100\201601\IMAGE\xxxxx 
        maDocLibDetailDTO.setNfFilePath(nfFilePath);
        
        for (int i=0; i < fileList.length; i++)
        {
            if (fileList[i] == null || "".equals(fileList[i].getFileName()))
            {
                continue;
            }

            //================================================================================
            // 첨부파일을 upload 한다.
            String docDataId = ifDocLibListDAO.getNextSequence("SQADOCDATA_NO")+"";   //저장된 파일 이름
            maDocLibDetailDTO.setDocDataId(docDataId);
            MwareFile mwareFile = FileUploadUtil.doFileUpload(fileList[i], 
                    maDocLibDetailDTO.getDocDataId(), nfFilePath); //file, physicalName(저장될 이름), 저장될 폴더  
            //================================================================================

            result += maDocLibDetailDAO.insertFileInfo(mwareFile, maDocLibDetailDTO);
        }
        
        
        return result;
    }
}

