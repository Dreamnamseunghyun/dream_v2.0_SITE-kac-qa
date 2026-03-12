package common.bean;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.web.context.ServletContextAware;

@Component
public class ServletContextProvider implements ServletContextAware {
    private static ServletContext ctx = null;
    
    public static ServletContext getServletContext() {
        return ctx;
    }
    @Override
    public void setServletContext(ServletContext ctx) {
    	Logger.getLogger(ServletContextProvider.class).info("ServletContext Initialized");
        this.ctx = ctx;
    }
}