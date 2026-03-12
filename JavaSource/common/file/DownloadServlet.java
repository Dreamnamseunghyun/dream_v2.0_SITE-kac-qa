package common.file;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import common.bean.MwareConfig;
import common.bean.User;
import common.config.service.ConfigService;
import common.file.service.FileUploadService;
import common.struts.BaseAction;
import common.util.CommonUtil;
import common.util.MessageUtil;

/**
 * File Download Servlet
 * Web.xml에 등록되어 있다.
 * @author  javaworker
 * @version $Id: DownloadServlet.java,v 1.2 2014/01/06 06:20:34 javaworker Exp $
 * @since   1.0
 *
 */
public class DownloadServlet extends HttpServlet 
{
    /**
     * Logger for this class
     */
    private static final Logger logger = Logger.getLogger(DownloadServlet.class);

	protected void performTask(
		javax.servlet.http.HttpServletRequest request,
		javax.servlet.http.HttpServletResponse response)
		throws Exception 
    {   
        logger.debug("==============================");
        logger.debug("====== Download Servlet ======");
        logger.debug("==============================");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute(request.getSession().getId());

        if(CommonUtil.isNullCheck(user))
        {
            PrintWriter out = response.getWriter();
            out.println("<script>alert('Please LogIn');</script>");
            return;
        }
        
        String realName = request.getParameter("physicalFileName"); // 현재 업로드 되어있는 파일
        String fileType = request.getParameter("fileType");

        //===========================================================================
        // DB에서 파일이름을 조회한다.
        FileUploadService fileUploadService = (FileUploadService)BaseAction.ctx.getBean("fileUploadService");

        // 파일 정보 조회
        MwareFile mwareFile = fileUploadService.getFileInfo(realName, fileType);

        // 파일권한 체크
        if (!isAccessible(mwareFile, user)) {
        	// 권한이 없습니다.
            PrintWriter out = response.getWriter();
            out.println("<script>alert('권한이 없습니다.');</script>");
//        	request.setAttribute("MESSAGE", MessageUtil.getMessage(user.getLocale(), "MESSAGE", "MSG035"));
        	return;
        }
        
        String fileName = mwareFile.getFileName();
        //============================================================================
		try 
        {         
            String fileFolder = mwareFile.getDocType();
            /*
             * Windows
             */
//			String filePath =
//                MwareConfig.getFileDir() + fileFolder + "\\" + realName;
			/*
			 * Linux 
			 */
			String filePath =
	                MwareConfig.getFileDir() + fileFolder + "\\" + mwareFile.getPhysicalFileName();

			java.io.File tempFile = new java.io.File(filePath);
            
            logger.debug("================================");
            logger.debug("File Path [" + filePath + "]");
            logger.debug("File Name [" + fileName + "]");
            logger.debug("================================");	

			//String agentType = request.getHeader("Accept-Encoding");

			try 
            {
				if (!tempFile.exists() || !tempFile.canRead()) 
                {
					PrintWriter out = response.getWriter();
					//out.println("<script>alert('File Not Found');history.back();</script>");
					out.println("<script>alert('File Not Found');</script>");
					return;
				}
			} 
            catch (Exception e) 
            {
				PrintWriter out = response.getWriter();
				//out.println("<script>alert('File Not Found');history.back();</script>");
				out.println("<script>alert('File Not Found');</script>");
				return;
			}

            setHeader(response, fileName, tempFile);
            transport(new FileInputStream(tempFile), response.getOutputStream());
            
            return;
		} 
        catch (Exception e) 
        {
            PrintWriter out = null;
            try
            {
                out = response.getWriter();
                out.println(
                "<script>alert('File Not Found');history.back();</script>");
            }
            catch(Exception ex)
            {
                
            }
			return;
		}
	}

    /**
     * Method setHeader.
     * @param response
     * @param file
     */
    private void setHeader(HttpServletResponse response, String fileName, File file) 
    {
        String mime = getServletContext().getMimeType(file.toString());
        if (mime == null) 
        {
            mime = "application/octet-stream";
        }
        response.setContentType(mime + ";charset=ISO-8859-1");
      
        response.setHeader("Content-Disposition", 
              "attachment; filename=" + K2E(fileName) + ";");
        //response.setHeader("Content-Length", ""+file.length() );
        
        
        //???
        response.setContentLength((int) file.length());
        //System.out.println("!!!!!!!!!!!!!!!!!!!!!!"+file.length());
    }
 
    private void transport(InputStream in, OutputStream out)
    throws IOException 
    {
            
        BufferedInputStream bin = null;
        BufferedOutputStream bos = null;
        
        try 
        {
            bin = new BufferedInputStream( in );
            bos = new BufferedOutputStream( out );
        
            byte[] buf = new byte[2048]; //buffer size 2K.
            int read = 0;
//            while ((read = bin.read(buf)) != -1) 
//            {
//                bos.write(buf,0,read);
//            }

            while ((read = bin.read()) != -1) {
                bos.write(read);
            }
            
            bos.flush();
            bin.close();
            
        }
        finally 
        {
            bos.flush();
            bin.close();
        }        
    }

    public static final String KOR_CHARSET = "MS949"; //EUC-KR
   public static final String ENG_CHARSET = "ISO-8859-1";
   private String K2E(String korean) 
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

    
	/**
	 * @see javax.servlet.http.HttpServlet#doGet(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException 
    {
		doPost(req, resp);
	}

	/**
	 * @see javax.servlet.http.HttpServlet#doPost(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException 
    {
		try 
        {
			performTask(req, resp);
		} 
        catch (Exception e) 
        {   
			throw new ServletException(e.getMessage());
		}
	}
	
	private boolean isAccessible(MwareFile mwareFile, User user) {
        int userSecGrade = CommonUtil.parseInt(user.getSecurGrade());
        int fileGrade = CommonUtil.parseInt(mwareFile.getSecurGrade());
	    // 등급 체크
	    return ((userSecGrade != 0) && (userSecGrade <= fileGrade));
	}

}