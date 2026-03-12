/* This software is published under the terms of the OpenSymphony Software
 * License version 1.1, of which a copy has been included with this
 * distribution in the LICENSE.txt file. */
package common.filters.sitemesh;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;
import org.apache.struts.upload.MultipartRequestWrapper;

import com.opensymphony.module.sitemesh.Config;
import com.opensymphony.module.sitemesh.Decorator;
import com.opensymphony.module.sitemesh.Factory;
import com.opensymphony.module.sitemesh.Page;
import com.opensymphony.module.sitemesh.RequestConstants;
import com.opensymphony.module.sitemesh.filter.PageResponseWrapper;
import com.opensymphony.module.sitemesh.util.Container;

/**
 * Main SiteMesh filter for applying Decorators to entire Pages.
 * 
 * @author <a href="joe@truemesh.com">Joe Walnes</a>
 * @author <a href="scott@atlassian.com">Scott Farquhar</a>
 * @version $Revision: 1.1 $
 */
public class BasePageFilter
        implements Filter, RequestConstants
{
    /**
     * Logger for this class
     */
    private static final Logger logger       = Logger.getLogger(BasePageFilter.class);
    private FilterConfig        filterConfig = null;
    private Factory             factory      = null;

    /**
     * Main method of the Filter.
     * <p>
     * Checks if the Filter has been applied this request. If not, parses the
     * page and applies {@link com.opensymphony.module.sitemesh.Decorator} (if
     * found).
     */
    public void doFilter(ServletRequest rq, ServletResponse rs,
            FilterChain chain) throws IOException, ServletException
    {  
        rq.setCharacterEncoding("UTF-8");
        HttpServletRequest request = (HttpServletRequest)rq;
        try
        {
            //================================================================
            /*
             * Multi-Part 인경우 
             * Paramter를 request.getParamter로 읽으면 않읽히므로 
             * MultipartRequestWrapper로 paramter를 읽고 다시 원복한다.
             */
            boolean noFilter = false;
            String decoratorName = null;
            
            String contentType = request.getContentType();
            if ((contentType != null)
                    && contentType.startsWith("multipart/form-data") && "true".equals(request.getParameter("isUploadPage"))) 
            {
                request = new MultipartRequestWrapper(request);
                         
                try {
                    ServletFileUpload uploader = new ServletFileUpload(new DiskFileItemFactory());
                    List<FileItem> items = uploader.parseRequest(request);
//                    for (FileItem item : items) {
//                        System.out.println(item.getName());
//                    }
                    request.setAttribute("items", items);
                 /*   // Detecting mode and action
                    String mode = request.getParameter("mode");
                    String action = "";
                    if (mode == null) {
                        for (FileItem item : items) {
                            
                            if (item.getFieldName().equals("mode")) {
                                InputStream is = item.getInputStream();
                                BufferedReader br = new BufferedReader(new InputStreamReader(is));
                                StringBuilder sb = new StringBuilder();
                                String line;
                                while ((line = br.readLine()) != null) {
                                    sb.append(line);
                                }
                                mode = sb.toString();
                            }

                            if (item.getFieldName().equals("action")) {
                                InputStream is = item.getInputStream();
                                BufferedReader br = new BufferedReader(new InputStreamReader(is));
                                StringBuilder sb = new StringBuilder();
                                String line;
                                while ((line = br.readLine()) != null) {
                                    sb.append(line);
                                }
                                action = sb.toString();
                            }
                        }
                    }

                    // cancel uploading or upload file according action
                    if (action.equals("cancel"))
                        System.out.print("{state:'cancelled'}");
                    else {
                        String filename = "";
                        Integer filesize = 0;
                        for (FileItem item : items) {
                            if (!item.isFormField()) {
                                // Process form file field (input type="file").
                                String fieldname = item.getFieldName();
                                filename = FilenameUtils.getName(item.getName());
                                InputStream filecontent = item.getInputStream();

                                // Write to file
//                              File f=new File(filename);
//                              OutputStream fout=new FileOutputStream(f);
//                              byte buf[]=new byte[1024];
//                              int len;
//                              while((len=filecontent.read(buf))>0) {
//                                  fout.write(buf,0,len);
//                                  filesize+=len;
//                              }
//                              fout.close();
                            }
                            
                            System.out.println("item"+item.getSize());
                        }
                        System.out.print("{state: true, name:'" + filename.replace("'","\\'") + "', size: " + filesize + "}");
                    }*/
                } catch (FileUploadException e) {
                    throw new ServletException("Cannot parse multipart request.", e);
                }
            }
            
            /*Enumeration value = request.getParameterNames(); 

            while(value.hasMoreElements()) { 

                String name = (String)value.nextElement(); 

                System.out.println(name + ":" + request.getParameter(name) + "!!!!!!!" ); 

            }*/ 
            
            if (
                "true".equals(request.getParameter("isDownloadPage")) ||
                "true".equals(request.getParameter("isTreeAction"))   ||
                "true".equals(request.getParameter("isAjaxRequest")))
            {
                noFilter = true;
            }
            decoratorName = request.getParameter("isDecoratorName");

            request = (HttpServletRequest)rq;
            //==================================================================
            
            if (rq.getAttribute(FILTER_APPLIED) != null || factory.isPathExcluded(extractRequestPath(request)))
            {
                // ensure that filter is only applied once per request
                
                // Filter 가 적용 되었는지 여부를 표시한다.
                request.setAttribute(FILTER_APPLIED, Boolean.FALSE);
                chain.doFilter(rq, rs);
            }
            else
            {
                if (logger.isDebugEnabled())
                {
                    logger.debug("USE SITEMESH FILTER : " + request.getRequestURI());
                }
                /*
                 * sitemesh 처리 하지 않는 경우  
                 * grid에 값을 조회하는 경우 : isGridSearch 파라메터가 true
                 * File 을 다운로드 하는 경우 : isDownloadPage 파라메터가 true
                 * Tree 에서 처리하는 경우     : isTreeAction   파라메터가 true
                 * Ajax Request 하는 경우   : isAjaxRequest  파라메터가 true
                 */ 
                if (noFilter)
                {
                    // Filter 가 적용 되었는지 여부를 표시한다.
                    request.setAttribute(FILTER_APPLIED, Boolean.FALSE);
                    chain.doFilter(rq, rs);
                }
                else
                {
                    
                    // force creation of the session now because Tomcat 4 had
                    // problems with
                    // creating sessions after the response had been committed
                    if (Container.get() == Container.TOMCAT)
                    {
                        request.getSession(true);
                    }
                    HttpServletResponse response = (HttpServletResponse) rs;
                    // parse data into Page object (or continue as normal if
                    // Page
                    // not parseable)
                    request.setAttribute(FILTER_APPLIED, Boolean.TRUE);
                    Page page = parsePage(request, response, chain);
                    if (page == null)
                    {
                        request.setAttribute(FILTER_APPLIED, Boolean.FALSE);
                        return;
                    }

                    page.setRequest(request);
                    Decorator decorator = null;
                    
                    String decoName = page.getProperty("meta.decorator");
                    if (decoName != null && !"".equals(decoName))
                    {
                        /*
                         * 같은 페이지의 decorator 이름을 페이지에서 지정하지 않고,
                         * 파라메터로 지정해서 원하는 형태로 적용할수있게 한다. 
                         */
                        //세션에서 해상도 설정을 가져온다
                        HttpSession session = request.getSession();
//                        String pageType = session.getAttribute("pageType").toString();
                        
                        if (decoratorName != null && !"".equals(decoratorName))
                        {
                        	// isDecoratorName의 파라미터 값에 web.xml 넣었을 경우 정보노출 보안 적용 
                        	if(decoratorName.indexOf(".") == -1)
                        	{
                        		decoName = decoratorName;
                        	}
                        }
                        
                        decorator = factory.getDecoratorMapper().getNamedDecorator(
                                request, decoName);

                        if (decorator != null && decorator.getPage() != null)
                        {
                            request.setAttribute(RequestConstants.DECORATOR, decoName);
                            
                            applyDecorator(page, decorator, request, response);
                            page = null;
                            return;
                        }
                    }
                    
                    // if we got here, an exception occured or the decorator
                    // was
                    // null,
                    // what we don't want is an exception printed to the
                    // user,
                    // so
                    // we write the original page

                    // Filter 가 적용 안되었음을 표시한다.
                    request.setAttribute(FILTER_APPLIED, Boolean.FALSE);
                    writeOriginal(request, response, page);
                    page = null;
                }
            }
        }
        catch (IOException e)
        {
            logger.error(e.getMessage(), e);
            throw e;
        }
        catch (ServletException e)
        {
            logger.error(e.getMessage(), e);
            throw e;
        }
        catch (Exception e)
        {
            logger.error(e.getMessage(), e);
            throw new ServletException(e);
        }
    }

    private String extractRequestPath(HttpServletRequest request)
    {
        String servletPath = request.getServletPath();
        String pathInfo = request.getPathInfo();
        String query = request.getQueryString();
        return (servletPath == null ? "" : servletPath) + (pathInfo == null ? "" : pathInfo) + (query == null ? "" : ("?" + query));
    }

    /**
     * Set FilterConfig, and get instance of
     * {@link com.opensymphony.module.sitemesh.DecoratorMapper}.
     */
    public void init(FilterConfig filterConfig)
    {
        if (filterConfig != null)
        {
            this.filterConfig = filterConfig;
            factory = Factory.getInstance(new Config(filterConfig));
        }
        else
        {
            destroy();
        }
    }

    /**
     * @deprecated Not needed in final version of Servlet 2.3 API - replaced by
     *             init().
     */
    // NOTE: SiteMesh doesn't work with Orion 1.5.2 without this method
    public FilterConfig getFilterConfig()
    {
        return filterConfig;
    }

    /**
     * @deprecated Not needed in final version of Servlet 2.3 API - replaced by
     *             init().
     */
    // NOTE: SiteMesh doesn't work with Orion 1.5.2 without this method
    public void setFilterConfig(FilterConfig filterConfig)
    {
        init(filterConfig);
    }

    /** Shutdown filter. */
    public void destroy()
    {
        factory = null;
    }

    /**
     * Continue in filter-chain, writing all content to buffer and parsing into
     * returned {@link com.opensymphony.module.sitemesh.Page} object. If
     * {@link com.opensymphony.module.sitemesh.Page} is not parseable, null is
     * returned.
     */
    protected Page parsePage(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException, Exception
    {
        try
        {
            PageResponseWrapper pageResponse = new PageResponseWrapper(
                    response, factory);
            chain.doFilter(request, pageResponse);
            // check if another servlet or filter put a page object to the
            // request
            Page result = (Page) request.getAttribute(PAGE);
            if (result == null)
            {
                // parse the page
                result = pageResponse.getPage();
            }
            request.setAttribute(USING_STREAM, new Boolean(
                    pageResponse.isUsingStream()));
            return result;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            // weblogic throws an IllegalStateException when an error page is
            // served.
            // it's ok to ignore this, however for all other containers it
            // should be thrown
            // properly.
            if (Container.get() != Container.WEBLOGIC)
                throw e;
            return null;
        }
    }

    /**
     * Apply {@link com.opensymphony.module.sitemesh.Decorator} to
     * {@link com.opensymphony.module.sitemesh.Page} and write to the response.
     */
    protected void applyDecorator(Page page, Decorator decorator,
            HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, Exception
    {     
        try
        {
            request.setAttribute(PAGE, page);
            ServletContext context = filterConfig.getServletContext();
            // see if the URI path (webapp) is set
            if (decorator.getURIPath() != null)
            {
                // in a security conscious environment, the servlet container
                // may return null for a given URL
                if (context.getContext(decorator.getURIPath()) != null)
                {
                    context = context.getContext(decorator.getURIPath());
                }
            }
            // get the dispatcher for the decorator
            RequestDispatcher dispatcher = context.getRequestDispatcher(decorator.getPage());
            // create a wrapper around the response
            dispatcher.include(request, response);
            // set the headers specified as decorator init params
            while (decorator.getInitParameterNames().hasNext())
            {
                String initParam = (String) decorator.getInitParameterNames().next();
                if (initParam.startsWith("header."))
                {
                    response.setHeader(
                            initParam.substring(initParam.indexOf('.')),
                            decorator.getInitParameter(initParam));
                }
            }
            request.removeAttribute(PAGE);
        }
        catch (Exception e)
        {
            // added a print message here because otherwise Tomcat swallows
            // the error and you never see it = bad!
            if (Container.get() == Container.TOMCAT)
                e.printStackTrace();
            throw e;
        }
    }

    /** Write the original page data to the response. */
    private void writeOriginal(HttpServletRequest request,
            HttpServletResponse response, Page page) throws IOException,
            Exception
    {
        // response.setContentLength(page.getContentLength());
        if (request.getAttribute(USING_STREAM).equals(Boolean.TRUE))
        {
            //PrintWriter writer = new PrintWriter(response.getOutputStream());
            PrintWriter writer = 
                new PrintWriter(new OutputStreamWriter(response.getOutputStream(), "UTF-8"), true);
            
            page.writePage(writer);
            // flush writer to underlying outputStream
            writer.flush();
            response.getOutputStream().flush();
        }
        else
        {
            page.writePage(response.getWriter());
            response.getWriter().flush();
        }
    }
}