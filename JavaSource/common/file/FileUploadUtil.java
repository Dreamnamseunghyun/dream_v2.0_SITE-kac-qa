package common.file;

import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.imageio.ImageIO;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.struts.upload.FormFile;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.sax.BodyContentHandler;
import org.xml.sax.SAXException;

import common.bean.MwareConfig;

/**
 * 첨부파일 upLoad
 * @author  javaworker
 * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
 * @since   1.0
 *
 */
public class FileUploadUtil 
{
    /**
     * Logger for this class
     */
    private static final Logger logger = Logger.getLogger(FileUploadUtil.class);
    
    public static final String KOR_CHARSET = "MS949"; //EUC-KR
    public static final String ENG_CHARSET = "ISO-8859-1";
    public static String K2E(String korean) 
    {
         String english = null;
         
         if (korean == null ) {
             return null;
         }
         
         try { 
             english = new String(korean.getBytes(KOR_CHARSET), ENG_CHARSET);
         } catch (UnsupportedEncodingException e) {
             english = new String(korean);
         }

         return english;
     }
    
    public static Map<String,String> checkFile(List<FileItem> fileList, String fileType)
    {
    	int sysFileSize 		= Integer.parseInt(MwareConfig.getMaxFileSize()) * 1000000;
    	String sysFileExt		= MwareConfig.getFileType();
    	String sysImgFileExt 	= sysFileExt+MwareConfig.getImgFileType();
    	
    	Map<String,String> resultMap = new HashMap<String,String>();
    	resultMap.put("state","OK");
    	resultMap.put("info","");
    	
    	
    	if(fileList != null)
	    	for (FileItem item : fileList)
	        {
	    		
	    		if(item == null) continue;
	    		
	    		String filename = FilenameUtils.getName(item.getName());
	    		
	    		if (filename == null || "".equals(filename))
	            {
	                continue;
	            }

	    		if(item.getSize() > sysFileSize)
	    		{
	    			resultMap.put("state", "ERROR");
	    			resultMap.put("info", "Exceed the File Size limitation.");
	    			
	    			break;
	    		} 
	    		
	    		if((sysFileExt.toUpperCase()).indexOf(FilenameUtils.getExtension(item.getName()).toUpperCase()) > 0)
	    		{
	    			resultMap.put("state", "ERROR");
	    			resultMap.put("info", FilenameUtils.getExtension(item.getName())+", File Extension is not allowed.");
	    			
	    			break;
	    		}
	    		
	    		if("IMAGE".equals(fileType))
	    		{
	    			if((sysImgFileExt.toUpperCase()).indexOf(FilenameUtils.getExtension(item.getName()).toUpperCase()) == -1)
	    			{	    				
	    				resultMap.put("state", "ERROR");
	    				resultMap.put("info", FilenameUtils.getExtension(item.getName())+", File Extension is not allowed.");
	    				
	    				break;
	    			}
	    			
	    			// MIME 타입 검사
	    	        String mimeType = item.getContentType();
	    	        if (!isAllowedMimeImageType(mimeType)) {
	    	            resultMap.put("state", "ERROR");
	    	            resultMap.put("info", "MIME type " + mimeType + " is not allowed.");
	    	            break;
	    	        }
	    	        
	    	        if(!sanitizeImageContent(item))
	    	        {
	    	        	resultMap.put("state", "ERROR");
	    	            resultMap.put("info", "HTML is not allowed.");
	    	            break;
	    	        }
	    		}
	    		else
	    		{
	    			// MIME 타입 검사
	    	        String mimeType = item.getContentType();
	    	        if (isNotAllowedMimeType(mimeType)) {
	    	            resultMap.put("state", "ERROR");
	    	            resultMap.put("info", "MIME type " + mimeType + " is not allowed.");
	    	            break;
	    	        }
	    		}
	    		
	        }
    	
    	return resultMap;
    }
    
    private static String extractFileContent(FileItem fileItem) {
        try {
            // 파일의 내용을 바이트 배열로 읽은 뒤 문자열로 변환
            byte[] fileData = fileItem.get();
            return new String(fileData);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    private static boolean sanitizeImageContent(FileItem fileItem) {
        try {
            // FileItem에서 파일 데이터를 가져와 InputStream으로 변환
            InputStream inputStream = fileItem.getInputStream();
            
            // 이미지를 BufferedImage로 읽음
            BufferedImage image = ImageIO.read(inputStream);
            
            if (image != null) {
                // 이미지가 올바른 형식인 경우, 파일 내용 검사
                String fileContent = extractFileContent(fileItem);
                
                // 악성 코드나 HTML 태그가 포함된 경우 차단
                if (fileContent.contains("<script>") || fileContent.contains("<html>")) {
                    return false; // 악성 코드가 포함된 경우 차단
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true; // 정상적인 이미지인 경우
    }
    
    private static boolean isAllowedMimeImageType(String mimeType) {
        // 허용할 MIME 타입 리스트 예시 (필요에 따라 수정)
        List<String> allowedMimeTypes = Arrays.asList(
                "image/jpeg",  // jpg, jpeg
                "image/png",   // png
                "image/gif",   // gif
                "image/bmp",   // bmp
                "image/tiff",  // tiff
                "image/x-canon-cr2" // raw 파일 (카메라 형식에 따라 달라질 수 있음)
                //"application/pdf" // pdf
        );
        return allowedMimeTypes.contains(mimeType);
    }
    
    private static boolean isNotAllowedMimeType(String mimeType) {
        // 허용할 MIME 타입 리스트 예시 (필요에 따라 수정)
        List<String> notAllowedMimeTypes = Arrays.asList(
        		"application/x-httpd-php",        // PHP 파일
                "application/x-httpd-php3",       // PHP3 파일
                "application/java-archive",       // WAR 파일
                "text/asp",                       // ASP 파일
                "text/aspx",                      // ASPX 파일
                "text/html",                      // JSP 파일
                "application/pkix-cert",          // CER 파일
                "application/asp",                // ASA 파일
                "application/cdx"                 // CDX 파일
        );
        return notAllowedMimeTypes.contains(mimeType);
    }
    
    public static MwareFile doFileUpload(FormFile formFile, 
            String physicalName, String folerPath) throws FileNotFoundException, IOException 
    {   
        logger.debug("doFileUpload(FormFile) start!");
        
        if (formFile == null)
        {
            return null;
        }

        logger.debug("===================File Upload====================");
        logger.debug("File Name   : [" + K2E(formFile.getFileName()) + "]");
        logger.debug("ContentType : [" + formFile.getContentType() + "]");
        logger.debug("File Size   : [" + formFile.getFileSize() + "]");
        logger.debug("Image Type  : [" + folerPath + "]");
        logger.debug("==================================================");
        
        InputStream stream = formFile.getInputStream();
        
        // 첨부파일이 중복되지 않게 하기 위해
        
        String newFileName = "";
        if (physicalName == null || "".equals(physicalName))
        {
            return null;
        }

        newFileName = physicalName;
        // Long.toString(System.currentTimeMillis());
        
        //========================================
        // File 저장 경로
        String fileDir = MwareConfig.getFileDir();
        //========================================
        
        //fileDir = "C:\\GMMS_Service_Dev\\File_data\\";
        //File dir = new File(fileDir + folerPath + "\\");
        /*
         *Linux (In Linux, it make folder like this 'SAFETY\'
         */
        File dir = new File(fileDir + folerPath);
        
        if(!dir.exists())
        {
           dir.mkdirs();
        }
        
        //=============================================
        //folerPath을 사용할 경우 경로를 fileDir뒤에 folerPath을
        //=============================================
        //OutputStream bos = new FileOutputStream(fileDir + folerPath + "\\" + newFileName);
        /*
         * Linux
         */
        OutputStream bos = new FileOutputStream(fileDir + folerPath + "/" + newFileName);
        
        int bytesRead = 0;
        byte[] buffer = new byte[8192];
        while ((bytesRead = stream.read(buffer, 0, 8192)) != -1) 
        {
            bos.write(buffer, 0, bytesRead);
        }
        
        bos.close();
        stream.close();

        MwareFile mwareFile = new MwareFile();
        mwareFile.setFileName(K2E(formFile.getFileName()));
        mwareFile.setFileType(getFileType(mwareFile.getFileName()));
        mwareFile.setPhysicalFileName(newFileName);
        mwareFile.setFileSize(formFile.getFileSize());

        if (logger.isDebugEnabled())
        {
            logger.debug("doFileUpload(FormFile) end!");
        }
        
        return mwareFile;
    }
    
    /**
     * file Name에서 뒤의 확장자를 추출하여 
     * 리턴한다.
     * @author  javaworker
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param fileName
     * @return
     */
    private static String getFileType(String fileName) 
    {
        // fileName을 . 으로 토튼을 설정하면 가장 뒤에 토튼이 확장자가 된다. 
        
        StringTokenizer stFileName = new StringTokenizer(fileName, ".");
        
        String fileType = "";
        
        while (stFileName.hasMoreTokens())
        {
            fileType = stFileName.nextToken();
        }
        
        
        return fileType;
    }
    
    /**
     * WAS로 파일을 업로드 한다.
     * @author  javaworker
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param formFile
     * @param physicalName
     * @return
     * @throws FileNotFoundException
     * @throws IOException
     */
    public static MwareFile doFileUploadToWas(FormFile formFile, 
            String physicalName, String pFileDir) throws FileNotFoundException, IOException 
    {      
        if (logger.isDebugEnabled())
        {
            logger.debug("doFileUpload(FormFile) start!");
        }
        
        if (formFile == null || physicalName == null || "".equals(physicalName))
        {
            return null;
        }
        
        // 파일 이름 셋팅한다.
        String newFileName = physicalName;
        
        logger.debug("===================File Upload====================");
        logger.debug("File Name      : [" + formFile.getFileName() + "]");
        logger.debug("ContentType    : [" + formFile.getContentType() + "]");
        logger.debug("File Size      : [" + formFile.getFileSize() + "]");
        logger.debug("File Directory : [" + pFileDir + "]");
        logger.debug("==================================================");
        
        InputStream stream = formFile.getInputStream();

        //===========================================
        // File 저장 경로
        String fileDir = pFileDir;
        //===========================================
        
        OutputStream bos = new FileOutputStream(fileDir + newFileName);
        int bytesRead = 0;
        byte[] buffer = new byte[8192];
        while ((bytesRead = stream.read(buffer, 0, 8192)) != -1) 
        {
            bos.write(buffer, 0, bytesRead);
        }
        
        bos.close();
        stream.close();

        MwareFile mwareFile = new MwareFile();
        mwareFile.setFileName(formFile.getFileName());
        mwareFile.setFileType(getFileType(mwareFile.getFileName()));
        mwareFile.setPhysicalFileName(newFileName);
        mwareFile.setFileSize(formFile.getFileSize());
        
        if (logger.isDebugEnabled())
        {
            logger.debug("doFileUpload(FormFile) end!");
        }
        
        return mwareFile;
    }

    /**
     * excelFileDir 의 uploadFileId 의 file 을
     * file 서버의 작업 dir 의  input_excel 의 디렉토리로 이동한다. 
     * @author  javaworker
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param excelFileDir
     * @param uploadFileId
     * @param input_excel
     */
    public static void doFileMoveToFileServer(String excelFileDir, 
            String uploadFileId, String inputExcel) throws Exception
    {
        
        // FTP로 업로드된 파일을 WAS 에서 삭제한다.
        File file = new File(excelFileDir + uploadFileId);
        
        // 이동될 파일의 경로 + 이름
        //String newFilePath = BaseForm.getFileDir() + inputExcel  + uploadFileId;
        String newFilePath = MwareConfig.getFileDir() + uploadFileId;
        
        // 파일이름
        file.renameTo(new File(newFilePath));
    }

    /**
     * 파일 복사시 이용
     * @author  javaworker
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param in
     * @param out
     * @throws IOException
     */
    public static void fileCopy(String originFilePath, String destFilePath) throws IOException 
    {
        logger.debug("FILE_PATH  : [" + originFilePath + "]");
        logger.debug("WAS_PATH   : [" + destFilePath + "]");
        
        File file = new File(originFilePath);
        
        if(!file.exists()) return;
        
        FileInputStream in   = null;
        FileOutputStream out = null;  
        
        BufferedInputStream bin  = null;
        BufferedOutputStream bos = null;
        
        try 
        {
            in = new FileInputStream(originFilePath);  
            out = new FileOutputStream(destFilePath);  
            
            bin = new BufferedInputStream(in);
            bos = new BufferedOutputStream(out);
        
            byte[] buf = new byte[2048]; //buffer size 2K.
            int read = 0;
            while ((read = bin.read(buf)) != -1) 
            {
                bos.write(buf,0,read);
            }
            
            bos.flush();
        }
        finally 
        {
            bos.close();
            bin.close();
            in.close();
            out.close();
        }        
    }
    
    /**
     * 파일 복사
     * @author  hiimkkm
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param originFilePath
     * @param destFilePath
     * @param destFolder
     * @throws IOException
     */
    public static void fileCopy(String originFilePath, String destFilePath, String destFolder) throws IOException 
    {
        logger.debug("FILE_PATH  : [" + originFilePath + "]");
        logger.debug("WAS_PATH   : [" + destFilePath + "]");
        
        File originFile = new File(originFilePath);
        
        if(!originFile.exists()) return;
        
        File file = new File(destFolder);
        // 일치하는 폴더가 없으면 생성
        if(!file.exists())
        {
            file.mkdirs();
        }
        
        FileInputStream in   = null;
        FileOutputStream out = null;  
        
        BufferedInputStream bin  = null;
        BufferedOutputStream bos = null;
        
        try 
        {
            in = new FileInputStream(originFilePath);  
            out = new FileOutputStream(destFilePath);  
            
            bin = new BufferedInputStream(in);
            bos = new BufferedOutputStream(out);
        
            byte[] buf = new byte[2048]; //buffer size 2K.
            int read = 0;
            while ((read = bin.read(buf)) != -1) 
            {
                bos.write(buf,0,read);
            }
            
            bos.flush();
        }
        finally 
        {
            bos.close();
            bin.close();
            in.close();
            out.close();
        }        
    }
    
    /**
     * image type 에 해당하는 파일을 WAS에서 삭제한다. 
     * @author  javaworker
     * @version $Id: FileUploadUtil.java,v 1.5 2014/02/07 05:05:26 javaworker Exp $
     * @since   1.0
     * 
     * @param imageType
     * @param imageNo
     * @return
     */
    public static boolean deleteFile(String imageType, String imageNo)
    {
        String wasFilePath = MwareConfig.getFileDir() + imageType + "\\" + imageNo;
        
        // FTP로 업로드된 파일을 WAS 에서 삭제한다.
        File file = new File(wasFilePath);
        if (file.delete())
        {
            logger.debug("============== WAS FILE =============");
            logger.debug(wasFilePath+":DELETE!!!");
            logger.debug("=====================================");
            return true;
        }
        
        logger.debug("============== WAS FILE =============");
        logger.debug(wasFilePath+":DELETE ERROR");
        logger.debug("=====================================");
        return false;
    }

    public String parseToPlainText(InputStream stream) throws IOException, SAXException, TikaException 
    { 
        BodyContentHandler handler = new BodyContentHandler(); 
        AutoDetectParser parser = new AutoDetectParser(); 
        org.apache.tika.metadata.Metadata metadata = new org.apache.tika.metadata.Metadata(); 
        parser.parse(stream, handler, metadata); 
        return handler.toString(); 
    }
    
    /**
     * Dhtmlx Vault File Upload
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param item
     * @param physicalName
     * @param nfFilePath
     * @return
     * @throws IOException
     */
    public static MwareFile doFileUpload(FileItem item, String physicalName, String nfFilePath) throws IOException
    {
        // Process form file field (input type="file").
        String fieldname = item.getFieldName();
        String filename = FilenameUtils.getName(item.getName());
        
        // 파일명에서 특수문자와 널 문자를 제거
        String sanitizedFileName = filename.replaceAll("[^ㄱ-ㅎㅏ-ㅣ가-힣a-zA-Z0-9.-]", "_"); // 특수문자 제거
        filename = sanitizedFileName.replaceAll("\0", ""); // 널 문자 제거

        String validFileType = MwareConfig.getImgFileType();

        String fileExtension = FilenameUtils.getExtension(filename).toLowerCase();
        
        //모의해킹 테스트 보안처리 로직. jsp파일 우회업로드시 서버에서 validation 처리한다.
        if(fileExtension.equals("jsp")||fileExtension.equals("java"))
        {
        	System.out.println("사용 불가능한 파일 업로드");
        	throw new IOException();
        }
        else
        {
        	int filesize = 0;
            
            //========================================
            // File 저장 경로
            String fileDir = MwareConfig.getFileDir();
            //========================================
            //fileDir = "C:\\GMMS_Service_Dev\\File_data\\";
            //File dir = new File(fileDir + folerPath + "\\");
            /*
             *Linux (In Linux, it make folder like this 'SAFETY\'
             */
            File dir = new File(fileDir + nfFilePath);
            
            if(!dir.exists())
            {
               dir.mkdirs();
            }
            
            InputStream inStream = item.getInputStream();

            InputStream filecontent = item.getInputStream();

            // Write to file
            File f=new File(fileDir + nfFilePath + "/" + physicalName);
            FileOutputStream fout=new FileOutputStream(f);
            byte buf[]=new byte[1024];
            int len;
            while((len=filecontent.read(buf))>0) {
                fout.write(buf,0,len);
                filesize+=len;
            }
            fout.close(); 

            
            if(MwareConfig.getImgFileType().toLowerCase().contains(fileExtension) && !"png".equals(fileExtension))
            {
                Tika tika = new Tika();
                String mimeType = tika.detect(inStream);
                
                String[] validMimeTypes = {"text/plain","text/x-jsp","text"};  // 확장자가 이미지타입인데 내용이 이미지가 아닌 경우 Exception

                for (String validMimeType : validMimeTypes) 
                {
                    if (StringUtils.startsWith(mimeType, validMimeType)) 
                    {
                        throw new IOException();
                    }
                }

            }
            
            MwareFile mwareFile = new MwareFile();
            mwareFile.setFileName(filename);
            mwareFile.setFileType(FilenameUtils.getExtension(filename));
            mwareFile.setPhysicalFileName(physicalName);
            mwareFile.setFileSize(filesize);
            
            return mwareFile;
        }
        
        
    }
    
    
}